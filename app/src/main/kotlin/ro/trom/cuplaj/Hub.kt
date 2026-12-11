package ro.trom.cuplaj

import org.json.JSONArray
import org.json.JSONObject
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.NetworkInterface
import java.net.ServerSocket
import java.net.Socket
import java.net.SocketException
import java.security.MessageDigest
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicInteger
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Timer
import java.util.TimerTask

class Peer(val id: String) {
    @Volatile
    var conn: Conn? = null
    var name = ""
    var role = "spectator"
    var number = ""
    var group = ""
    var tok = ""
    var line = 0          // 0 = linie proprie; altfel id-ul liniei cuplate
    var slot = 0          // 0 / 1 = poziția pe linia cuplată (decide soneria distinctă)
    var src = 0           // indexul sursei audio
    var callId = 0
    var listening = false // ascultă o convorbire a vecinului
    var talking = false   // intervine în convorbire
    var silent = false    // ascultare discretă (regie)
    var offhook = false
    var muted = false
    var bat = -1
    var zone = 0           // zona de spectacol auzită (0 = nicio zonă)
    var zoneAt = 0L
    var nMsgs = 0
    var nCalls = 0
    var nZones = 0
    var fx = ""            // efect de voce atribuit de regie
    var noise = 0          // zgomot pe linie pus de regie (0–3)
    var coins = 0          // fise rămase (telefonul public cu fise)
    var coinSet = false
    var nListen = 0        // de câte ori a ascultat pe linia vecinului
    var nKnock = 0         // de câte ori a bătut în furcă
    var era = 0            // epoca raportată de telefon (0 = necunoscută)
    var nYield = 0         // de câte ori a cedat linia
    var listenAt = 0L
    var knockAt = 0L
    val recs = ArrayList<CallRec>() // convorbirile, pentru factura de la final
    fun rec(num: String, name: String, secs: Int, kind: String) {
        if (recs.size < 60) recs.add(CallRec(num, name, secs, kind))
    }
    var p2p = false        // clientul știe P2P direct
    var local = false      // telefonul Regiei însuși (conexiune loopback)
    var udp: java.net.InetSocketAddress? = null  // adresa UDP văzută de hub (după NAT)
    var smsgw = false      // telefonul Regiei trimite/primește SMS-uri reale
    var lan = ""            // ip:port local raportat de client
    @Volatile
    var seen = System.currentTimeMillis() // ultima activitate (pentru eliminarea celor deconectate când hubul e plin)
    private var winStart = 0L
    private var jsonCnt = 0
    private var audCnt = 0
    val online: Boolean get() = conn?.open == true

    /** Limitare de flux: kind 0 = JSON, 1 = audio. */
    fun allow(kind: Int, now: Long): Boolean {
        if (now - winStart >= 1000) {
            winStart = now
            jsonCnt = 0
            audCnt = 0
        }
        return if (kind == 0) ++jsonCnt <= 40 else ++audCnt <= 90
    }
}

/** O linie din factura telefonică: kind = out, in, missed, noans, listen. */
class CallRec(val num: String, val name: String, val secs: Int, val kind: String)

class Call(val id: Int, var a: Peer, var b: Peer) {
    var blind = false     // „greșeală de număr”: sună la amândoi, se leagă când au răspuns amândoi
    var ansA = false
    var ansB = false
    var connected = false
    val t0 = System.currentTimeMillis()
    var tConn = 0L
    val listeners = ArrayList<Peer>()
    var p2pKey: ByteArray? = null
    fun members(): List<Peer> = listOf(a, b)
}

/**
 * Hubul rulează pe telefonul Regiei. Este centrala: numere, apeluri, linii cuplate, mesaje, indicii, rutare audio.
 * Toată starea se modifică sub un singur lacăt.
 */
class Hub(
    hubName: String,
    private val pin: String,
    private val room: String = "",
    private val port: Int = PORT,
    restore: String? = null,
    private val trustLoopback: Boolean = true,
    netKey: String = ""
) {
    private val key: ByteArray? = Sec.deriveKey(netKey)

    /** Liniște maximă pe o conexiune (clienții trimit ping la 15 s), în ms. */
    @Volatile
    var idleTimeoutMs = 60000
    private val hubName = hubName.replace('|', ' ').take(40)
    private val lock = Any()
    private val peers = LinkedHashMap<String, Peer>()
    private val calls = HashMap<Int, Call>()
    private var callSeq = 0
    private var lineSeq = 0
    private var srcSeq = 0
    private var nReg = 0
    private var nAct = 0
    private var nSpec = 0
    private var allowListen = true
    private var clickOnJoin = true
    private var peerMsg = true
    private var gapOn = false  // apel peste timp: epoci diferite se aud printr-un zgomot de linie
    private var congest = 0   // % din apelurile spectatorilor care primesc „toate circuitele sunt ocupate”
    private var trace = 0     // 0 = ascultarea regiei nu lasă urme; 1–3 = clic tot mai clar
    private var showNo = 1    // numărul reprezentației (pentru mesajele în sticlă)
    private var coinsOn = false   // spectatorii plătesc o fisă pentru fiecare convorbire legată
    private var coinStart = 3
    private var opOn = false                       // centrala cu fișe: apelurile spectatorilor trec printr-un operator
    private class OpReq(val id: Int, val from: Peer, val to: String, val at: Long)
    private val opQ = ArrayList<OpReq>()
    private var opSeq = 0
    private val sockets = LinkedHashMap<String, String>() // priză (etichetă NFC/QR) → număr
    private val services = LinkedHashMap<String, Pair<String, String>>() // număr scurt → (nume, text rostit)
    private val cross = HashSet<String>()  // perechi „idA|idB” de telefoane cu firele încrucișate

    /** Câte secunde din fiecare 7 se aude convorbirea străină (public pentru teste). */
    @Volatile
    var crossDuty = 3
    private val bottles = ArrayList<Pair<Int, String>>()
    private val bottled = HashSet<String>()

    /** 0 = fără P2P, 1 = doar în aceeași rețea locală, 2 = oriunde (își arată adresele IP între ei). */
    @Volatile
    var p2pMode = 1
    private var udpSock: java.net.DatagramSocket? = null
    private val log = ArrayList<String>()
    private val rnd = java.security.SecureRandom()

    /** Timpul de sonerie fără răspuns, în ms (public pentru teste). */
    @Volatile
    var ringTimeoutMs = 40000L

    /** Apelat (sub lacăt) cu starea serializată, ca să poată fi salvată. */
    @Volatile
    var onPersist: ((String) -> Unit)? = null

    @Volatile
    var error: String? = null

    @Volatile
    private var server: ServerSocket? = null

    @Volatile
    private var running = false
    private var timer: Timer? = null

    init {
        if (!restore.isNullOrEmpty()) {
            try {
                restoreState(JSONObject(restore))
            } catch (_: Exception) {
            }
        }
    }

    fun start() {
        if (running) return
        running = true
        Thread { acceptLoop() }.apply { isDaemon = true; start() }
        Thread { beaconLoop() }.apply { isDaemon = true; start() }
        Thread { rendezvousLoop() }.apply { isDaemon = true; start() }
        val t = Timer(true)
        t.schedule(object : TimerTask() {
            override fun run() {
                synchronized(lock) { sweep() }
            }
        }, 1000L, 1000L)
        timer = t
    }

    fun stop() {
        running = false
        try {
            udpSock?.close()
        } catch (_: Exception) {
        }
        timer?.cancel()
        try {
            server?.close()
        } catch (_: Exception) {
        }
        synchronized(lock) { peers.values.forEach { it.conn?.close() } }
    }

    // ------------------------------------------------------------------ persistență

    private fun exportState(): String {
        val arr = JSONArray()
        for (q in peers.values) {
            arr.put(
                jo(
                    "id" to q.id, "name" to q.name, "role" to q.role, "number" to q.number, "group" to q.group,
                    "tok" to q.tok, "line" to q.line, "slot" to q.slot, "src" to q.src, "muted" to q.muted
                )
            )
        }
        return jo(
            "peers" to arr, "nReg" to nReg, "nAct" to nAct, "nSpec" to nSpec, "lineSeq" to lineSeq, "srcSeq" to srcSeq,
            "listen" to allowListen, "click" to clickOnJoin, "peerMsg" to peerMsg, "p2p" to p2pMode,
            "congest" to congest, "gapOn" to gapOn, "opOn" to opOn, "trace" to trace, "showNo" to showNo, "coinsOn" to coinsOn, "coinStart" to coinStart,
            "sockets" to JSONArray().also { a -> for ((i, n) in sockets) a.put(jo("id" to i, "num" to n)) },
            "services" to JSONArray().also { a -> for ((n, s) in services) a.put(jo("num" to n, "name" to s.first, "text" to s.second)) },
            "bottles" to JSONArray().also { a -> for (b in bottles) a.put(jo("s" to b.first, "x" to b.second)) }
        ).toString()
    }

    private fun restoreState(o: JSONObject) {
        nReg = o.optInt("nReg")
        nAct = o.optInt("nAct")
        nSpec = o.optInt("nSpec")
        lineSeq = o.optInt("lineSeq")
        srcSeq = o.optInt("srcSeq")
        allowListen = o.optBoolean("listen", true)
        p2pMode = o.optInt("p2p", 1)
        clickOnJoin = o.optBoolean("click", true)
        peerMsg = o.optBoolean("peerMsg", true)
        congest = o.optInt("congest").coerceIn(0, 100)
        gapOn = o.optBoolean("gapOn")
        trace = o.optInt("trace").coerceIn(0, 3)
        showNo = o.optInt("showNo", 1).coerceIn(1, 100000)
        coinsOn = o.optBoolean("coinsOn")
        coinStart = o.optInt("coinStart", 3).coerceIn(0, 20)
        opOn = o.optBoolean("opOn")
        setSockets(o.optJSONArray("sockets"))
        setServices(o.optJSONArray("services"))
        o.optJSONArray("bottles")?.let { a ->
            for (i in 0 until minOf(a.length(), 200)) a.optJSONObject(i)?.let { bottles.add(Pair(it.optInt("s"), clean(it.optString("x"), 200))) }
        }
        val arr = o.optJSONArray("peers") ?: return
        for (i in 0 until arr.length()) {
            val j = arr.getJSONObject(i)
            val p = Peer(j.getString("id"))
            p.name = j.optString("name")
            p.role = j.optString("role", "spectator")
            p.number = j.optString("number")
            p.group = j.optString("group")
            p.tok = j.optString("tok")
            p.line = j.optInt("line")
            p.slot = j.optInt("slot")
            p.src = j.optInt("src")
            p.muted = j.optBoolean("muted")
            peers[p.id] = p
        }
    }

    private fun persist() {
        val cb = onPersist ?: return
        try {
            cb(exportState())
        } catch (_: Exception) {
        }
    }

    // ------------------------------------------------------------------ jurnal

    private fun logEvent(s: String) {
        val line = SimpleDateFormat("HH:mm:ss").format(Date()) + "  " + s
        log.add(line)
        while (log.size > 300) log.removeAt(0)
        val j = jo("t" to "log", "line" to line)
        for (q in peers.values) if (q.role == "regie" && q.online) sendTo(q, j)
    }

    private fun label(p: Peer) = p.name + " (" + p.number + ")"

    // ------------------------------------------------------------------ rețea

    private fun acceptLoop() {
        try {
            val ss = ServerSocket()
            ss.reuseAddress = true
            ss.bind(InetSocketAddress(port))
            server = ss
            while (running) {
                try {
                    val s = ss.accept()
                    adopt(SocketChan(s))
                } catch (e: SocketException) {
                    if (!running) break
                    Thread.sleep(100)
                } catch (_: Exception) {
                    Thread.sleep(100)
                }
            }
        } catch (e: Exception) {
            error = e.message ?: "bind"
        }
    }

    private fun beaconLoop() {
        var ds: DatagramSocket? = null
        try {
            val d = DatagramSocket()
            ds = d
            d.broadcast = true
            val msg = "CUPLAJ1|$hubName|$port|" + (if (room.isEmpty()) "0" else "1") + "|" + (if (key == null) "0" else "1")
            val bytes = msg.toByteArray(Charsets.UTF_8)
            while (running) {
                try {
                    val targets = ArrayList<InetAddress>()
                    targets.add(InetAddress.getByName("255.255.255.255"))
                    val en = NetworkInterface.getNetworkInterfaces()
                    while (en != null && en.hasMoreElements()) {
                        val ni = en.nextElement()
                        if (!ni.isUp || ni.isLoopback) continue
                        for (ia in ni.interfaceAddresses) {
                            val b = ia.broadcast
                            if (b != null) targets.add(b)
                        }
                    }
                    for (t in targets) {
                        try {
                            d.send(DatagramPacket(bytes, bytes.size, t, BEACON_PORT))
                        } catch (_: Exception) {
                        }
                    }
                } catch (_: Exception) {
                }
                Thread.sleep(2000)
            }
        } catch (_: Exception) {
        } finally {
            ds?.close()
        }
    }

    private fun deny(c: Conn, code: String) {
        c.startWriter()
        c.sendJson(jo("t" to "denied", "why" to code))
        try {
            Thread.sleep(300)
        } catch (_: Exception) {
        }
        c.close()
    }

    private fun clean(s: String, n: Int): String = s.filter { it >= ' ' }.trim().take(n)

    // ------------------------------------------------------------------ apărare împotriva abuzului

    private class Fail {
        var n = 0
        var first = 0L
        var until = 0L
    }

    private val fails = ConcurrentHashMap<String, Fail>()
    private val conns = ConcurrentHashMap<String, AtomicInteger>()
    private val preauth = AtomicInteger()

    /** Doar pentru teste: aplică blocarea și originii loopback. */
    var lockLoopback = false

    private fun blocked(o: String): Boolean = (fails[o]?.until ?: 0L) > System.currentTimeMillis()

    /** Cinci–șase încercări eșuate într-un minut blochează originea un minut. */
    private fun failed(o: String) {
        val now = System.currentTimeMillis()
        if (fails.size > 2000) fails.clear()
        val f = fails.getOrPut(o) { Fail() }
        synchronized(f) {
            if (now - f.first > 60_000) {
                f.n = 0
                f.first = now
            }
            f.n++
            if (f.n >= 6) f.until = now + 60_000
        }
    }

    private fun sameSecret(a: String, b: String): Boolean =
        MessageDigest.isEqual(a.toByteArray(Charsets.UTF_8), b.toByteArray(Charsets.UTF_8))

    /** Preia un canal nou (TCP, Bluetooth…) și îl tratează într-un fir propriu, cu limite pe origine și pe conexiunile neautentificate. */
    fun adopt(ch: Chan) {
        val o = ch.origin
        val loop = ch.loopback
        if ((!loop || lockLoopback) && blocked(o)) {
            ch.close()
            return
        }
        val cnt = conns.getOrPut(o) { AtomicInteger() }
        if (preauth.get() >= 64 || (!loop && cnt.get() >= 60)) {
            ch.close()
            return
        }
        cnt.incrementAndGet()
        Thread {
            try {
                handle(ch)
            } finally {
                cnt.decrementAndGet()
            }
        }.apply { isDaemon = true; start() }
    }

    private fun handle(ch: Chan) {
        val c = Conn(ch, key, true)
        var me: Peer? = null
        val origin = ch.origin
        val loop = ch.loopback
        var counted = true
        preauth.incrementAndGet()
        try {
            ch.setIdleTimeout(10000)
            if (!c.serverHandshake()) {
                // fie hubul are cheie și clientul nu, fie invers: refuz în clar, ca utilizatorul să afle motivul
                if (!loop || lockLoopback) failed(origin)
                c.startWriter()
                c.sendJsonPlain(jo("t" to "denied", "why" to (if (key == null) "no_key" else "bad_key")))
                Thread.sleep(300)
                c.close()
                return
            }
            val f = c.readFrame()
            if (f.bad) {
                if (!loop || lockLoopback) failed(origin)
                c.startWriter()
                c.sendJsonPlain(jo("t" to "denied", "why" to "bad_key"))
                Thread.sleep(300)
                c.close()
                return
            }
            if (f.type != T_JSON) {
                c.close()
                return
            }
            val m = parseJson(f)
            if (m.optString("t") != "hello") {
                c.close()
                return
            }
            val id = clean(m.getString("id"), 64)
            if (id.isEmpty()) {
                c.close()
                return
            }
            var role = m.optString("role", "spectator")
            val local = trustLoopback && ch.loopback
            if (!local && room.isNotEmpty() && !sameSecret(m.optString("room"), room)) {
                if (!loop || lockLoopback) failed(origin)
                Thread.sleep(1000)
                deny(c, "bad_room")
                return
            }
            if (!local && (role == "actor" || role == "regie" || role == "gateway") && !sameSecret(m.optString("pin"), pin)) {
                if (!loop || lockLoopback) failed(origin)
                Thread.sleep(1000) // frânează ghicirea PIN‑ului, inclusiv de pe același telefon
                deny(c, "bad_pin")
                return
            }
            ch.setIdleTimeout(idleTimeoutMs)
            c.maxFrame = 32768
            if (counted) {
                counted = false
                preauth.decrementAndGet()
            }
            if (role != "regie" && role != "actor" && role != "gateway") role = "spectator"
            c.startWriter()
            var refused: String? = null
            synchronized(lock) {
                var q = peers[id]
                if (q == null && peers.size >= 400) {
                    // plin: face loc eliminând cel mai vechi spectator deconectat, altfel refuză
                    val old = peers.values.filter { !it.online && it.role == "spectator" && it.line == 0 }.minByOrNull { it.seen }
                    if (old != null) peers.remove(old.id)
                }
                if (q == null && peers.size >= 400) {
                    refused = "full"
                } else if (q != null && !local && q.tok.isNotEmpty() && q.tok != m.optString("tok")) {
                    refused = "dup"
                } else {
                    if (q == null) {
                        q = Peer(id)
                        peers[id] = q
                        srcSeq++
                        q.src = srcSeq % 250 + 1
                    }
                    q.conn?.close()
                    if (q.number.isEmpty() || q.role != role) {
                        q.role = role
                        q.number = newNumber(role)
                    }
                    if (q.tok.isEmpty()) q.tok = newToken()
                    q.name = clean(m.optString("name", "?"), 40).ifEmpty { "?" }
                    q.p2p = m.optBoolean("p2p")
                    q.smsgw = role == "regie" && m.optBoolean("smsgw")
                    q.local = local || (loop && (role == "regie" || role == "gateway"))
                    q.udp = null
                    q.lan = ""
                    q.conn = c
                    me = q
                    sendTo(q, welcome(q))
                    pushLine(q)
                    if (coinsOn && q.role == "spectator") pushCoins(q)
                    if (q.role == "regie") for (l in log) sendTo(q, jo("t" to "log", "line" to l))
                    logEvent("+ " + label(q))
                    broadcastPeers()
                    persist()
                }
            }
            val why = refused
            if (why != null) {
                c.sendJson(jo("t" to "denied", "why" to why))
                Thread.sleep(300)
                c.close()
                return
            }
            while (true) {
                val fr = c.readFrame()
                if (fr.bad) break
                val who = me ?: break
                val now = System.currentTimeMillis()
                if (fr.type == T_JSON) {
                    val jm = parseJson(fr)
                    synchronized(lock) { if (who.allow(0, now)) onJson(who, jm) }
                } else if ((fr.type == T_AUDIO || fr.type == T_AUDIO_U) && fr.data.size > 1) {
                    synchronized(lock) { if (who.allow(1, now)) onAudio(who, fr.data, fr.type) }
                }
            }
        } catch (_: Throwable) {
        } finally {
            if (counted) preauth.decrementAndGet()
            val q = me
            if (q != null) {
                q.seen = System.currentTimeMillis(); q.zone = 0
                synchronized(lock) {
                    if (q.conn === c) {
                        hangup(q)
                        q.conn = null
                        logEvent("− " + label(q))
                        broadcastPeers()
                    }
                }
            }
            c.close()
        }
    }

    // ------------------------------------------------------------------ utilitare

    private fun isStaff(p: Peer) = p.role == "regie" || p.role == "actor"

    private fun newToken(): String {
        val b = ByteArray(12)
        rnd.nextBytes(b)
        return b.joinToString("") { String.format("%02x", it) }
    }

    private fun newNumber(role: String): String {
        while (true) {
            val n = when (role) {
                "regie" -> "10" + (nReg++)
                "gateway" -> "90"
                "actor" -> "2" + String.format("%02d", ++nAct)
                else -> "21" + String.format("%04d", 1000 + (++nSpec))
            }
            if (peers.values.none { it.number == n }) return n
        }
    }

    private class Poll(val id: String, val q: String, val opts: List<String>, val rec: Set<String>) {
        val votes = ConcurrentHashMap<String, Int>()
    }

    @Volatile
    private var poll: Poll? = null
    private var pollSeq = 0

    private fun pollJson(pl: Poll, open: Boolean): JSONObject {
        val counts = IntArray(pl.opts.size)
        for (v in pl.votes.values) if (v in counts.indices) counts[v]++
        val ar = JSONArray()
        for (c in counts) ar.put(c)
        val os = JSONArray()
        for (o in pl.opts) os.put(o)
        return jo("t" to "pollres", "id" to pl.id, "q" to pl.q, "opts" to os, "counts" to ar, "n" to pl.votes.size, "of" to pl.rec.size, "open" to open)
    }

    private fun pushPoll(pl: Poll, open: Boolean) {
        val j = pollJson(pl, open)
        for (q in peers.values) if (isStaff(q) && q.online) sendTo(q, j)
    }

    // ---- reguli, zone, contor de public, efecte de voce (v1.7)
    @Volatile
    private var rules: List<Rule> = emptyList()
    private val fired = ConcurrentHashMap<String, Long>()

    private class Meter(val id: String, val kind: String, val rec: Set<String>) {
        val vals = ConcurrentHashMap<String, Int>()
    }

    @Volatile
    private var meter: Meter? = null
    private var meterSeq = 0

    // ---- v1.8: val, lanț, secret, casetofon, raport
    private val startedAt = System.currentTimeMillis()
    private var cueCount = 0
    private class Chain(val id: String, val orig: String, val order: List<String>) {
        var hop = 0
        val texts = ArrayList<String>()
    }
    @Volatile private var chain: Chain? = null
    private class Secret(val phrase: String, val rec: Set<String>) {
        var solved = false
        val tries = HashMap<String, Int>()
    }
    @Volatile private var secret: Secret? = null
    private val tapeFrames = ArrayList<ByteArray>()
    private var tapeBytes = 0
    @Volatile private var tapeSrc: String? = null
    @Volatile private var tapePlaying = false
    @Volatile private var waves = 0
    private var tapeUntil = 0L

    private fun norm(s: String) = java.text.Normalizer.normalize(s.lowercase(), java.text.Normalizer.Form.NFD).filter { it.isLetterOrDigit() && it.code < 128 }

    private fun chainStep(c: Chain, p: Peer?) {
        if (c.hop >= c.order.size) {
            val arr = JSONArray()
            for (t in c.texts) arr.put(t)
            val j = jo("t" to "chainres", "id" to c.id, "orig" to c.orig, "hops" to arr)
            for (q in peers.values) if (isStaff(q) && q.online) sendTo(q, j)
            logEvent("telefon fără fir: \"" + c.orig + "\" → \"" + (c.texts.lastOrNull() ?: c.orig) + "\"")
            chain = null
            return
        }
        val q = peers[c.order[c.hop]]
        val cur = if (c.texts.isEmpty()) c.orig else c.texts.last()
        if (q == null || !q.online) { c.texts.add(cur); c.hop++; chainStep(c, p); return }
        sendTo(q, jo("t" to "chainmsg", "id" to c.id, "text" to cur, "hop" to (c.hop + 1), "of" to c.order.size))
        val h = c.hop
        Thread {
            try { Thread.sleep(90_000) } catch (_: Exception) { return@Thread }
            synchronized(this) {
                if (chain === c && c.hop == h) { c.texts.add(cur); c.hop++; logEvent("telefon fără fir: " + label(q) + " nu a răspuns, sărit"); chainStep(c, null) }
            }
        }.apply { isDaemon = true; start() }
    }

    private fun reportMd(): String {
        val ps = peers.values.map { RPeer(it.name, it.role, it.number, it.online, it.bat, it.zone, it.nCalls, it.nMsgs, it.nZones) }
        return Report.markdown(hubName, startedAt, System.currentTimeMillis(), ps, run { var l: List<String> = emptyList(); for (i in 0 until 5) { try { l = ArrayList(log); break } catch (_: Exception) { Thread.sleep(5) } }; l }, linkedMapOf("cues sent" to cueCount, "calls placed" to ps.sumOf { it.calls }, "messages" to ps.sumOf { it.msgs }))
    }

    private fun waveSend(list: List<Peer>, m: JSONObject, stepMs: Int) {
        val order = list.sortedBy { it.number.toLongOrNull() ?: Long.MAX_VALUE }
        // cel mult 4 valuri în același timp; o undă durează cel mult 20 s (pasul se scurtează pentru săli mari)
        if (waves >= 4) { for (r in order) sendTo(r, m); return }
        val step = minOf(stepMs.toLong(), 20_000L / maxOf(1, order.size - 1))
        waves++
        Thread {
            try {
                for ((i, r) in order.withIndex()) {
                    if (i > 0) try { Thread.sleep(step) } catch (_: Exception) { return@Thread }
                    sendTo(r, m)
                }
            } finally { waves-- }
        }.apply { isDaemon = true; start() }
    }

    private fun fire(r: Rule, who: Peer?) {
        val key = r.id + ":" + (who?.id ?: "")
        val now = System.currentTimeMillis()
        val prev = fired[key]
        if (prev != null && (r.once || now - prev < 3000)) return
        fired[key] = now
        val to = if (r.to == "self") (if (who != null && who.online) listOf(who) else emptyList()) else targets(r.to, null).filter { it.role != "regie" || r.kind == "goto" }
        if (r.kind == "goto") {
            for (q in peers.values) if (q.role == "regie" && q.online) sendTo(q, jo("t" to "goto", "step" to r.text))
        } else {
            val cue = jo("t" to "cue", "kind" to r.kind, "text" to r.text, "from" to "rule")
            for (q in to) sendTo(q, cue)
        }
        logEvent("regulă " + r.id + " (" + r.on + ") → " + r.to + " " + r.kind + (if (who != null) " [" + label(who) + "]" else ""))
    }

    private fun fireRules(on: String, who: Peer?, arg: Int, mk: String = "", v: Int = 0) {
        for (r in rules) {
            if (r.on != on) continue
            val ok = when (on) {
                "solved", "knock", "listen" -> true
                "zone", "pollwin" -> r.arg == arg
                "meter" -> r.meterKind == mk && v >= r.arg
                else -> false
            }
            if (ok) fire(r, who)
        }
    }

    private fun meterJson(m: Meter, open: Boolean): JSONObject {
        val v = m.vals.values
        return jo("t" to "meterres", "id" to m.id, "kind" to m.kind, "avg" to (if (v.isEmpty()) 0 else v.sum() / v.size), "max" to (v.maxOrNull() ?: 0), "n" to v.size, "of" to m.rec.size, "open" to open)
    }

    private fun closeMeter(m: Meter) {
        if (meter !== m) return
        meter = null
        val j = meterJson(m, false)
        for (q in peers.values) if (isStaff(q) && q.online) sendTo(q, j)
        if (m.vals.isNotEmpty()) fireRules("meter", null, 0, m.kind, j.getInt("avg"))
        logEvent("contor " + m.kind + ": medie " + j.getInt("avg") + ", max " + j.getInt("max") + ", " + m.vals.size + "/" + m.rec.size)
    }

    private fun welcome(q: Peer) = jo(
        "t" to "welcome", "number" to q.number, "name" to q.name, "src" to q.src,
        "hub" to hubName, "role" to q.role, "tok" to q.tok, "group" to q.group, "fx" to q.fx
    )

    private fun sendTo(p: Peer, o: JSONObject) {
        p.conn?.sendJson(o)
    }

    private fun partnerOf(p: Peer): Peer? =
        if (p.line == 0) null else peers.values.firstOrNull { it !== p && it.line == p.line }

    private fun pushLine(p: Peer) {
        sendTo(p, jo("t" to "line", "line" to p.line, "slot" to p.slot, "partner" to (partnerOf(p)?.number ?: "")))
    }

    private fun targets(to: String, from: Peer?): List<Peer> {
        val on = peers.values.filter { it.online && it !== from }
        return when {
            to == "all" -> on
            to == "staff" -> on.filter { isStaff(it) }
            to == "spectators" -> on.filter { it.role == "spectator" }
            to == "actors" -> on.filter { it.role == "actor" }
            to.startsWith("num:") -> on.filter { it.number == to.substring(4) }
            to.startsWith("id:") -> on.filter { it.id == to.substring(3) }
            to.startsWith("grp:") -> on.filter { it.group.isNotEmpty() && it.group == to.substring(4) }
            else -> emptyList()
        }
    }

    private fun peersJson(): JSONObject {
        val arr = JSONArray()
        for (q in peers.values) {
            arr.put(
                jo(
                    "id" to q.id, "name" to q.name, "role" to q.role, "number" to q.number, "group" to q.group,
                    "line" to q.line, "slot" to q.slot, "online" to q.online, "muted" to q.muted, "bat" to q.bat,
                    "zone" to q.zone, "fx" to q.fx, "noise" to q.noise, "coins" to (if (coinsOn && q.role == "spectator") coinsOf(q) else -1), "nl" to q.nListen, "nk" to q.nKnock, "ny" to q.nYield,
                    "busy" to (q.callId != 0 || q.offhook),
                    "mon" to (q.callId != 0 && calls[q.callId]?.connected == true)
                )
            )
        }
        return jo("t" to "peers", "list" to arr, "listen" to allowListen, "click" to clickOnJoin, "peerMsg" to peerMsg, "p2p" to p2pMode,
            "congest" to congest, "gap" to gapOn, "trace" to trace, "showNo" to showNo, "bottles" to bottles.size,
            "coinsOn" to coinsOn, "coinStart" to coinStart, "services" to services.size, "cross" to cross.size, "op" to opOn, "opq" to opQ.size, "sockets" to sockets.size)
    }

    private fun broadcastPeers() {
        val j = peersJson()
        for (q in peers.values) if (isStaff(q) && q.online) sendTo(q, j)
    }

    // ------------------------------------------------------------------ mesaje JSON

    private fun onJson(p: Peer, m: JSONObject) {
        val reg = p.role == "regie"
        when (m.optString("t")) {
            "msg" -> {
                var to = m.optString("to", "all")
                if (!isStaff(p) && to == "all") to = "staff"
                val out = jo(
                    "t" to "msg", "from" to p.name, "num" to p.number, "role" to p.role,
                    "text" to m.optString("text").take(500), "to" to to
                )
                p.nMsgs++
                var list = targets(to, p)
                if (p.role == "spectator" && !peerMsg) list = list.filter { isStaff(it) }
                for (r in list) sendTo(r, out)
            }
            "cue" -> if (reg) {
                m.put("from", p.number)
                val list = targets(m.optString("to", "all"), p)
                cueCount++
                val wave = m.optInt("wave", 0).coerceIn(0, 3000)
                m.remove("wave")
                if (wave > 0 && list.size > 1) waveSend(list, m, wave) else for (r in list) sendTo(r, m)
                logEvent("cue " + m.optString("kind") + " → " + m.optString("to"))
                val cid = clean(m.optString("id"), 16)
                if (cid.isNotEmpty()) sendTo(p, jo("t" to "cueack", "id" to cid, "sent" to list.size, "online" to peers.values.count { it.online && it !== p }))
            }
            "media" -> if (reg) {
                val mid = m.optString("mid")
                if (Media.validId(mid) && m.optString("kind") in Media.KINDS && m.optString("b64").length <= Media.MAX_B64 && m.optInt("i", -1) >= 0) {
                    val out = jo("t" to "media", "mid" to mid, "kind" to m.optString("kind"), "i" to m.optInt("i"), "n" to m.optInt("n"), "b64" to m.optString("b64"))
                    if (m.optInt("i") == 0) { out.put("size", m.optLong("size")); out.put("sha", m.optString("sha")) }
                    for (r in targets(m.optString("to", "all"), p)) sendTo(r, out)
                    if (m.optInt("i") == 0) logEvent("media " + m.optString("kind") + " " + mid + " → " + m.optString("to"))
                }
            }
            "rules" -> if (reg) {
                rules = Rules.fromJson(m.optJSONArray("list"))
                fired.clear()
                sendTo(p, jo("t" to "rulesok", "n" to rules.size))
            }
            "zone" -> if (!reg) {
                val z = m.optInt("z", -1)
                val now = System.currentTimeMillis()
                if (z in 0..99 && z != p.zone && now - p.zoneAt > 2000) {
                    p.zone = z
                    p.zoneAt = now
                    p.nZones++
                    logEvent(label(p) + " → zona " + z)
                    broadcastPeers()
                    if (z > 0) { earn(p, 1); fireRules("zone", p, z) }
                }
            }
            "setfx" -> if (reg) {
                val q = peers[m.optString("id")]
                val k = m.optString("k")
                if (q != null && (k.isEmpty() || k in VoiceFx.KINDS)) {
                    q.fx = k
                    sendTo(q, jo("t" to "fx", "k" to k))
                    broadcastPeers()
                }
            }
            "meter" -> if (reg) {
                val kind = m.optString("kind")
                val secs = m.optInt("secs", 5).coerceIn(1, 30)
                if (kind == "noise" || kind == "motion") {
                    val rec = targets(m.optString("to", "all"), p).filter { it.role != "regie" }
                    val mt = Meter("m" + (++meterSeq), kind, rec.map { it.id }.toSet())
                    meter = mt
                    val req = jo("t" to "meterreq", "id" to mt.id, "kind" to kind, "secs" to secs)
                    for (r in rec) sendTo(r, req)
                    Thread {
                        try { Thread.sleep(secs * 1000L + 3000) } catch (_: Exception) {}
                        closeMeter(mt)
                    }.apply { isDaemon = true; start() }
                    sendTo(p, meterJson(mt, true))
                }
            }
            "meterval" -> {
                val mt = meter
                val v = m.optInt("v", -1)
                if (mt != null && !reg && m.optString("id") == mt.id && p.id in mt.rec && v in 0..100) {
                    mt.vals[p.id] = v
                    val j = meterJson(mt, true)
                    for (q in peers.values) if (isStaff(q) && q.online) sendTo(q, j)
                }
            }
            "report" -> if (reg) sendTo(p, jo("t" to "reportres", "md" to reportMd()))
            "chain" -> if (reg) {
                val text = clean(m.optString("text"), 200)
                val na = m.optJSONArray("nums")
                val order = ArrayList<String>()
                if (na != null) for (i in 0 until minOf(na.length(), 20)) {
                    val q = peers.values.firstOrNull { it.number == na.optString(i) && it.role != "regie" }
                    if (q != null && q.id !in order) order.add(q.id)
                }
                if (text.isNotEmpty() && order.size >= 2) {
                    val c = Chain("c" + System.currentTimeMillis() % 100000, text, order)
                    synchronized(this) { chain = c; chainStep(c, null) }
                    logEvent("telefon fără fir pornit: " + order.size + " persoane")
                }
            }
            "chainfwd" -> {
                val c = chain
                synchronized(this) {
                    if (c != null && chain === c && c.hop < c.order.size && c.order[c.hop] == p.id && m.optString("id") == c.id) {
                        c.texts.add(clean(m.optString("text"), 200))
                        c.hop++
                        chainStep(c, p)
                    }
                }
            }
            "secret" -> if (reg) {
                val phrase = clean(m.optString("phrase"), 120)
                val words = phrase.split(Regex("\\s+")).filter { it.isNotEmpty() }
                val rec = targets(m.optString("to", "spectators"), p).filter { it.role != "regie" }
                if (words.size >= 2 && rec.isNotEmpty() && norm(phrase).length >= 4) {
                    secret = Secret(phrase, rec.map { it.id }.toSet())
                    val sh = rec.sortedBy { it.number.toLongOrNull() ?: Long.MAX_VALUE }
                    for ((i, r) in sh.withIndex()) {
                        val k = i % words.size
                        sendTo(r, jo("t" to "cue", "kind" to "text", "text" to "Fragment " + (k + 1) + "/" + words.size + ": " + words[k] + "  (găsiți restul și spuneți fraza întreagă)", "from" to "secret"))
                    }
                    logEvent("secret fragmentat: " + words.size + " cuvinte la " + rec.size + " telefoane")
                }
            }
            "guess" -> {
                val s = secret
                if (s != null && !s.solved && !reg && p.id in s.rec) {
                    val n = (s.tries[p.id] ?: 0) + 1
                    s.tries[p.id] = n
                    if (n <= 20 && norm(m.optString("text")) == norm(s.phrase) && norm(s.phrase).isNotEmpty()) {
                        s.solved = true
                        sendTo(p, jo("t" to "guessres", "ok" to true))
                        for (q in peers.values) if (isStaff(q) && q.online) sendTo(q, jo("t" to "secretres", "by" to label(p), "phrase" to s.phrase))
                        logEvent("secret rezolvat de " + label(p))
                        fireRules("solved", p, 0)
                    } else sendTo(p, jo("t" to "guessres", "ok" to false))
                }
            }
            "tape" -> if (reg) {
                val act = m.optString("a")
                when (act) {
                    "rec" -> {
                        val q = peers[m.optString("id")]
                        if (q != null && q.role != "regie") {
                            synchronized(tapeFrames) { tapeFrames.clear(); tapeBytes = 0 }
                            tapeSrc = q.id
                            tapeUntil = System.currentTimeMillis() + m.optInt("secs", 60).coerceIn(1, 90) * 1000L
                            logEvent("casetofon: înregistrez " + label(q))
                        }
                    }
                    "stop" -> { tapeSrc = null; logEvent("casetofon: oprit (" + tapeFrames.size + " cadre)") }
                    "play" -> {
                        val rec = targets(m.optString("to", "all"), p).filter { it.role != "regie" }
                        val frames = synchronized(tapeFrames) { ArrayList(tapeFrames) }
                        if (frames.isNotEmpty() && rec.isNotEmpty() && !tapePlaying) {
                            tapePlaying = true
                            Thread {
                                try {
                                    for (f in frames) {
                                        val b = f.copyOfRange(1, f.size)
                                        if (b.isEmpty()) continue
                                        b[0] = Tape_SRC.toByte()
                                        val ty = if (f[0].toInt() == T_AUDIO_U) T_AUDIO_U else T_AUDIO
                                        for (r in rec) r.conn?.send(Frame(ty, b))
                                        try { Thread.sleep(20) } catch (_: Exception) { return@Thread }
                                    }
                                } finally { tapePlaying = false }
                            }.apply { isDaemon = true; start() }
                            logEvent("casetofon: redau " + frames.size + " cadre → " + rec.size)
                        }
                    }
                }
            }
            "sync" -> sendTo(p, jo("t" to "sync", "c" to m.optLong("c"), "s" to System.currentTimeMillis()))
            "poll" -> if (reg) {
                val oa = m.optJSONArray("opts")
                val opts = ArrayList<String>()
                if (oa != null) for (i in 0 until minOf(oa.length(), 6)) clean(oa.optString(i), 40).let { if (it.isNotEmpty()) opts.add(it) }
                val q = clean(m.optString("q"), 120)
                if (opts.size >= 2 && q.isNotEmpty()) {
                    val rec = targets(m.optString("to", "all"), p).filter { !isStaff(it) || it.role == "actor" }
                    val id = clean(m.optString("id"), 16).ifEmpty { "p" + (++pollSeq) }
                    val pl = Poll(id, q, opts, rec.map { it.id }.toSet())
                    poll = pl
                    val os = JSONArray()
                    for (o in opts) os.put(o)
                    val out = jo("t" to "poll", "id" to id, "q" to q, "opts" to os)
                    for (r in rec) sendTo(r, out)
                    pushPoll(pl, true)
                    logEvent("sondaj \"" + q + "\" → " + rec.size)
                }
            }
            "vote" -> {
                val pl = poll
                val o = m.optInt("o", -1)
                if (pl != null && !reg && m.optString("id") == pl.id && p.id in pl.rec && o in pl.opts.indices) {
                    if (pl.votes[p.id] == null) earn(p, 1)
                    pl.votes[p.id] = o
                    pushPoll(pl, true)
                }
            }
            "pollend" -> if (reg) {
                val pl = poll
                if (pl != null) {
                    pushPoll(pl, false)
                    logEvent("sondaj încheiat: " + pl.votes.size + "/" + pl.rec.size)
                    val cnt = IntArray(pl.opts.size)
                    for (v in pl.votes.values) if (v in cnt.indices) cnt[v]++
                    val mx = cnt.maxOrNull() ?: 0
                    if (mx > 0 && cnt.count { it == mx } == 1) fireRules("pollwin", null, cnt.indexOf(mx))
                    poll = null
                }
            }
            "offhook" -> { offhook(p); broadcastPeers() }
            "onhook", "hangup" -> { hangup(p); broadcastPeers() }
            "dial" -> { dial(p, m.optString("number").filter { it.isDigit() }); broadcastPeers() }
            "answer" -> { answer(p); broadcastPeers() }
            "intervene" -> if (p.listening) p.talking = m.optBoolean("on")
            "monitor" -> if (reg) { monitor(p, m.optString("number")); broadcastPeers() }
            "couple" -> if (reg) couple(m.optString("a"), m.optString("b"))
            "uncouple" -> if (reg) uncouple(m.optString("id"))
            "autocouple" -> if (reg) autoCouple()
            "setnum" -> if (reg) setNum(m.optString("id"), m.optString("number").filter { it.isDigit() })
            "setgroup" -> if (reg) {
                val q = peers[m.optString("id")]
                if (q != null) {
                    q.group = clean(m.optString("group"), 24)
                    persist()
                    broadcastPeers()
                }
            }
            "mute" -> if (reg) {
                val q = peers[m.optString("id")]
                if (q != null) {
                    q.muted = m.optBoolean("on")
                    calls[q.callId]?.let { stopP2p(it) }
                    persist()
                    broadcastPeers()
                }
            }
            "forget" -> if (reg) forget(m.optString("id"))
            "ping" -> sendTo(p, jo("t" to "pong"))
            "udp" -> p.lan = clean(m.optString("lan"), 64).let { if (privateCand(it)) it else "" }
            "sms" -> if (isStaff(p)) smsOut(p, m)
            "smsin" -> if (p.smsgw) {
                val from = m.optString("from").filter { it.isDigit() || it == '+' }.take(20)
                val text = clean(m.optString("text"), 500)
                if (from.isNotEmpty() && text.isNotEmpty()) {
                    val out = jo("t" to "msg", "from" to "SMS", "num" to from, "role" to "sms", "text" to text, "to" to "staff")
                    for (q in peers.values) if (isStaff(q) && q.online) sendTo(q, out)
                    logEvent("SMS ← $from")
                }
            }
            "stat" -> {
                p.bat = m.optInt("bat", -1)
                broadcastPeers()
            }
            "getlog" -> if (reg) for (l in log) sendTo(p, jo("t" to "log", "line" to l))
            "opt" -> if (reg) {
                allowListen = m.optBoolean("listen", true)
                val pm = m.optInt("p2p", p2pMode).coerceIn(0, 2)
                if (pm == 0 && p2pMode != 0) for (c in calls.values) stopP2p(c)
                p2pMode = pm
                clickOnJoin = m.optBoolean("click", true)
                peerMsg = m.optBoolean("peerMsg", true)
                persist()
                broadcastPeers()
            }
            "peers" -> if (isStaff(p)) sendTo(p, peersJson())
            "lineopt" -> if (reg) {
                if (m.has("gap")) gapOn = m.optBoolean("gap")
                if (m.has("op")) { opOn = m.optBoolean("op"); if (!opOn) { for (r in opQ) sendTo(r.from, jo("t" to "busy")); opQ.clear() } }
                congest = m.optInt("congest", congest).coerceIn(0, 100)
                trace = m.optInt("trace", trace).coerceIn(0, 3)
                if (m.has("coins")) {
                    coinStart = m.optInt("coinStart", coinStart).coerceIn(0, 20)
                    val on = m.optBoolean("coins")
                    if (on != coinsOn) {
                        coinsOn = on
                        for (q in peers.values) if (q.role == "spectator") { q.coinSet = false; if (q.online) pushCoins(q) }
                    }
                }
                logEvent("linie: circuite ocupate $congest %, urmă de ascultare $trace")
                persist()
                broadcastPeers()
            }
            "noise" -> if (reg) {
                val lv = m.optInt("level").coerceIn(0, 3)
                for (q in targets(clean(m.optString("to"), 60), null)) {
                    q.noise = lv
                    sendTo(q, jo("t" to "lineq", "level" to lv))
                }
                broadcastPeers()
            }
            "cut" -> if (reg) {
                val q = peers.values.firstOrNull { it.number == m.optString("number") }
                val c = if (q != null) calls[q.callId] else null
                if (c != null) { endCall(c, null, "dropped"); broadcastPeers() }
            }
            "wrong" -> if (reg) {
                val ok = wrongNumber(m.optString("mode"), m.optString("a"), m.optString("b"))
                sendTo(p, jo("t" to "wrongres", "ok" to ok))
                broadcastPeers()
            }
            "coin" -> if (reg && coinsOn) {
                val add = m.optInt("add").coerceIn(-5, 5)
                for (q in targets(clean(m.optString("to"), 60), null)) if (q.role == "spectator") earn(q, add)
                broadcastPeers()
            }
            "services" -> if (reg) {
                setServices(m.optJSONArray("list"))
                persist()
                sendTo(p, jo("t" to "servicesok", "n" to services.size))
                broadcastPeers()
            }
            "sockets" -> if (reg) {
                setSockets(m.optJSONArray("list"))
                persist()
                sendTo(p, jo("t" to "socketsok", "n" to sockets.size))
                broadcastPeers()
            }
            "socket" -> {
                val num = sockets[m.optString("id").filter { it.isLetterOrDigit() || it == '-' || it == '_' }.take(24)]
                if (num == null) sendTo(p, jo("t" to "unknown")) else { dial(p, num); broadcastPeers() }
            }
            "patch" -> if (isStaff(p)) {
                val r = opQ.firstOrNull { it.id == m.optInt("id") }
                if (r != null) {
                    opQ.remove(r)
                    if (m.optBoolean("ok", true) && r.from.online && r.from.callId == 0) dial(r.from, r.to, true)
                    else sendTo(r.from, jo("t" to "busy"))
                    for (s in peers.values) if (isStaff(s)) sendTo(s, jo("t" to "opdone", "id" to r.id))
                    broadcastPeers()
                }
            }
            "cross" -> if (reg) {
                if (m.optBoolean("clear")) cross.clear()
                else {
                    val a = peers.values.firstOrNull { it.number == m.optString("a") }
                    val b = peers.values.firstOrNull { it.number == m.optString("b") }
                    if (a != null && b != null && a !== b) {
                        val k = crossKey(a, b)
                        if (!m.optBoolean("on", true)) cross.remove(k)
                        else if (cross.size < 20) {
                            cross.add(k)
                            for (x in listOf(a, b)) calls[x.callId]?.let { stopP2p(it) }
                            logEvent("fire încrucișate: " + label(a) + " ≈ " + label(b))
                        }
                    }
                }
                sendTo(p, jo("t" to "crossres", "n" to cross.size))
                broadcastPeers()
            }
            "myera" -> p.era = m.optInt("era").takeIf { it in 1900..2200 } ?: 0
            "orch" -> if (reg) {
                val fr = Orch.parse(m.optString("notes"))
                val step = m.optInt("step", 400).coerceIn(150, 2000)
                val on = targets(clean(m.optString("to"), 60), null).filter { it.role == "spectator" || it.role == "actor" }.sortedBy { it.number }
                for ((i, q) in on.withIndex()) {
                    val arr = org.json.JSONArray()
                    for (e in Orch.part(fr, i, on.size, step)) arr.put(org.json.JSONArray().put(e[0]).put(e[1]).put(e[2]))
                    sendTo(q, jo("t" to "orch", "seq" to arr))
                }
                sendTo(p, jo("t" to "orchres", "n" to on.size, "notes" to fr.size))
                logEvent("orchestra de sonerii: ${fr.size} note pe ${on.size} telefoane")
            }
            "knock" -> knock(p)
            "yield" -> {
                val c = calls[p.callId]
                val pa = partnerOf(p)
                if (c != null && c.connected && !p.listening && pa != null) {
                    p.nYield++
                    hangup(p)
                    sendTo(pa, jo("t" to "freed"))
                    logEvent("cedează linia " + label(p) + " → " + label(pa))
                    broadcastPeers()
                }
            }
            "bill" -> if (reg) {
                var n = 0
                for (q in peers.values) if (q.online && q.role != "regie") { sendTo(q, billJson(q)); n++ }
                sendTo(p, jo("t" to "billres", "n" to n))
                logEvent("facturi trimise: $n")
            }
            "bottle" -> {
                val x = clean(m.optString("text"), 200)
                val ok = x.isNotEmpty() && p.role == "spectator" && bottles.size < 200 && bottled.add(p.id)
                if (ok) { bottles.add(Pair(showNo, x)); persist(); logEvent("mesaj în sticlă de la " + label(p)) }
                sendTo(p, jo("t" to "bottleres", "ok" to ok))
            }
            "bottles" -> if (reg) {
                when (m.optString("op")) {
                    "ask" -> for (q in peers.values) if (q.online && q.role == "spectator" && q.id !in bottled) sendTo(q, jo("t" to "bottleask"))
                    "seal" -> { showNo++; bottled.clear(); persist() }
                    "clear" -> { bottles.clear(); bottled.clear(); persist() }
                    "release" -> {
                        val old = bottles.filter { it.first < showNo }.shuffled(rnd)
                        val to = peers.values.filter { it.online && it.role == "spectator" }
                        if (old.isNotEmpty()) for ((i, q) in to.withIndex()) {
                            val b = old[i % old.size]
                            sendTo(q, jo("t" to "bottle", "text" to b.second, "show" to b.first))
                        }
                        logEvent("mesaje în sticlă livrate: " + (if (old.isEmpty()) 0 else to.size))
                    }
                }
                sendTo(p, jo("t" to "bottlesres", "n" to bottles.size, "old" to bottles.count { it.first < showNo }, "show" to showNo))
            }
        }
    }

    // ------------------------------------------------------------------ telefonie

    private fun coinsOf(q: Peer): Int {
        if (!q.coinSet) { q.coinSet = true; q.coins = coinStart }
        return q.coins
    }

    private fun pushCoins(q: Peer) = sendTo(q, jo("t" to "coins", "n" to (if (coinsOn) coinsOf(q) else -1)))

    private fun earn(q: Peer, n: Int) {
        if (!coinsOn || q.role != "spectator" || n == 0) return
        q.coins = (coinsOf(q) + n).coerceIn(0, 20)
        pushCoins(q)
    }

    private fun crossKey(a: Peer, b: Peer) = if (a.id < b.id) a.id + "|" + b.id else b.id + "|" + a.id

    private fun crossed(q: Peer) = cross.any { it.startsWith(q.id + "|") || it.endsWith("|" + q.id) }

    /** Numere scurte la care răspunde un robot: „958; Ora exactă; Ora exactă este {time}”. */
    private fun setSockets(a: JSONArray?) {
        sockets.clear()
        if (a == null) return
        for (i in 0 until minOf(a.length(), 60)) {
            val o = a.optJSONObject(i) ?: continue
            val id = o.optString("id").filter { it.isLetterOrDigit() || it == '-' || it == '_' }.take(24)
            val num = o.optString("num").filter { it.isDigit() }.take(16)
            if (id.isNotEmpty() && num.isNotEmpty()) sockets[id] = num
        }
    }

    private fun setServices(a: JSONArray?) {
        services.clear()
        if (a == null) return
        for (i in 0 until minOf(a.length(), 12)) {
            val o = a.optJSONObject(i) ?: continue
            val num = o.optString("num").filter { it.isDigit() }
            val text = clean(o.optString("text"), 300)
            if (num.length !in 2..5 || num.startsWith("0") || text.isEmpty() || peers.values.any { it.number == num }) continue
            services[num] = Pair(clean(o.optString("name"), 40), text)
        }
    }

    private fun idle(q: Peer): Boolean {
        val pa = partnerOf(q)
        return q.online && q.callId == 0 && !q.offhook && (pa == null || (pa.callId == 0 && !pa.offhook))
    }

    /** „Greșeală de număr”: leagă doi spectatori liberi; sună la amândoi și se conectează când au răspuns amândoi. */
    private fun wrongNumber(mode: String, na: String, nb: String): Boolean {
        var a: Peer? = null
        var b: Peer? = null
        if (na.isNotEmpty() && nb.isNotEmpty()) {
            a = peers.values.firstOrNull { it.number == na }
            b = peers.values.firstOrNull { it.number == nb }
        } else {
            val free = peers.values.filter { it.role == "spectator" && idle(it) }.shuffled(rnd)
            loop@ for (x in free) for (y in free) {
                if (x === y || partnerOf(x) === y) continue
                val ok = when (mode) {
                    "zone" -> x.zone != 0 && x.zone == y.zone
                    "far" -> x.zone != y.zone
                    else -> true
                }
                if (ok) { a = x; b = y; break@loop }
            }
        }
        if (a == null || b == null || a === b || !idle(a) || !idle(b) || partnerOf(a) === b) return false
        callSeq++
        val c = Call(callSeq, a, b)
        c.blind = true
        calls[c.id] = c
        a.callId = c.id
        b.callId = c.id
        sendTo(a, jo("t" to "ring", "num" to b.number, "name" to "", "pat" to a.slot, "who" to a.number, "blind" to true))
        sendTo(b, jo("t" to "ring", "num" to a.number, "name" to "", "pat" to b.slot, "who" to b.number, "blind" to true))
        logEvent("greșeală de număr: " + label(a) + " ↔ " + label(b))
        return true
    }

    /** Vecinul de pe linia cuplată bate în furcă: cei din convorbire aud și văd că li se cere linia. */
    private fun knock(p: Peer) {
        val pa = partnerOf(p) ?: return
        val c = calls[pa.callId] ?: return
        val now = System.currentTimeMillis()
        if (!c.connected || pa.listening || (p.callId != 0 && !p.listening) || now - p.knockAt < 3000) return
        p.knockAt = now
        p.nKnock++
        for (x in c.members()) sendTo(x, jo("t" to "knock", "num" to p.number))
        sendTo(p, jo("t" to "knocked"))
        logEvent("bate în furcă " + label(p))
        fireRules("knock", p, 0)
        broadcastPeers()
    }

    private fun billJson(q: Peer): JSONObject {
        val arr = JSONArray()
        var total = 0
        for (r in q.recs) {
            arr.put(jo("n" to r.num, "name" to r.name, "s" to r.secs, "k" to r.kind))
            if (r.kind == "out" || r.kind == "in") total += r.secs
        }
        return jo("t" to "bill", "items" to arr, "total" to total, "nl" to q.nListen, "nk" to q.nKnock, "ny" to q.nYield, "number" to q.number, "show" to showNo)
    }

    private fun reset(x: Peer) {
        x.callId = 0
        x.listening = false
        x.talking = false
        x.silent = false
        x.offhook = false
    }

    private fun joinListen(p: Peer, c: Call, silent: Boolean) {
        p.callId = c.id
        p.listening = true
        p.talking = false
        p.silent = silent
        p.offhook = true
        stopP2p(c)
        c.listeners.add(p)
        sendTo(p, jo("t" to "listening"))
        logEvent((if (silent) "monitor " else "ascultă ") + label(p) + " @ " + label(c.a) + "↔" + label(c.b))
        if (clickOnJoin && !silent) for (x in c.members()) sendTo(x, jo("t" to "click"))
        if (silent && trace > 0) for (x in c.members()) sendTo(x, jo("t" to "click", "vol" to trace))
        if (!silent) {
            p.nListen++
            p.listenAt = System.currentTimeMillis()
            fireRules("listen", p, 0)
        }
    }

    /** Ridicarea receptorului: ton de apel, ocupat, sau — pe linie cuplată — ascultarea convorbirii vecinului. */
    private fun offhook(p: Peer) {
        if (p.callId != 0 || p.offhook) return
        val pa = partnerOf(p)
        val c = if (pa != null) calls[pa.callId] else null
        if (pa != null && c != null && c.connected && allowListen && !pa.listening) {
            joinListen(p, c, false)
        } else if (pa != null && (pa.callId != 0 || pa.offhook)) {
            sendTo(p, jo("t" to "busy"))
        } else {
            p.offhook = true
            sendTo(p, jo("t" to "dialtone"))
        }
    }

    private fun dial(p: Peer, number: String, viaOp: Boolean = false) {
        p.nCalls++
        if (number.isEmpty() || number.length > 16 || p.callId != 0) return
        if (!p.offhook) {
            offhook(p)
            if (!p.offhook || p.callId != 0) return
        }
        val svc = services[number]
        if (svc != null) {
            val time = java.text.SimpleDateFormat("HH:mm", java.util.Locale.ROOT).format(java.util.Date())
            sendTo(p, jo("t" to "service", "num" to number, "name" to svc.first, "text" to expandTokens(svc.second, p.name, p.number).replace("{time}", time)))
            p.rec(number, svc.first, 0, "out")
            logEvent("serviciu " + number + " ← " + label(p))
            return
        }
        if (opOn && !viaOp && p.role == "spectator" && !number.startsWith("0")) {
            // centrala cu fișe: cererea așteaptă un operator care „înfige fișa”
            val to = peers.values.firstOrNull { it.number == number }
            if (to == null || !to.online || to === p) { sendTo(p, jo("t" to "unknown")); return }
            if (opQ.any { it.from === p }) return
            if (opQ.size >= 30 || peers.values.none { isStaff(it) && it.online }) { sendTo(p, jo("t" to "busy")); return }
            val r = OpReq(++opSeq, p, number, System.currentTimeMillis())
            opQ.add(r)
            sendTo(p, jo("t" to "ringback"))
            for (s in peers.values) if (isStaff(s) && s.online) sendTo(s, jo("t" to "opreq", "id" to r.id, "from" to p.number, "fromName" to p.name, "to" to number, "toName" to to.name))
            logEvent("centrală: " + label(p) + " cere " + number)
            return
        }
        // prefixul 0 = ieșire prin poarta SIP/VoIP (doar echipa; pe o linie reală costă bani)
        var dest = ""
        var t = peers.values.firstOrNull { it.number == number }
        if (number.length > 1 && number.startsWith("0")) {
            t = if (isStaff(p)) peers.values.firstOrNull { it.role == "gateway" && it.online } else null
            dest = number.substring(1)
        }
        if (t == null || !t.online || t === p) {
            sendTo(p, jo("t" to "unknown"))
            return
        }
        val tp = partnerOf(t)
        if (t.callId != 0 || t.offhook || (tp != null && (tp.callId != 0 || tp.offhook))) {
            sendTo(p, jo("t" to "busy"))
            return
        }
        if (coinsOn && p.role == "spectator" && coinsOf(p) <= 0) {
            sendTo(p, jo("t" to "nocoin"))
            logEvent("fără fise: " + label(p))
            return
        }
        if (congest > 0 && !isStaff(p) && rnd.nextInt(100) < congest) {
            sendTo(p, jo("t" to "congest"))
            logEvent("circuite ocupate pentru " + label(p))
            return
        }
        callSeq++
        val c = Call(callSeq, p, t)
        calls[c.id] = c
        p.callId = c.id
        t.callId = c.id
        sendTo(p, jo("t" to "ringback"))
        sendTo(t, jo("t" to "ring", "num" to p.number, "name" to p.name, "pat" to t.slot, "who" to t.number, "dest" to dest))
        // pe linia cuplată sună și telefonul vecinului, cu aceeași cadență (a numărului chemat)
        if (tp != null && tp.online) {
            sendTo(tp, jo("t" to "ring", "num" to p.number, "name" to "", "pat" to t.slot, "who" to t.number, "party" to true))
        }
        logEvent("apel " + label(p) + " → " + label(t))
    }

    // ------------------------------------------------------------------ SMS prin rețeaua mobilă (telefonul Regiei)

    private var smsWinStart = 0L
    private var smsCount = 0

    private fun smsOut(p: Peer, m: JSONObject) {
        val to = m.optString("to").filter { it.isDigit() || it == '+' }
        val text = clean(m.optString("text"), 320)
        val gw = peers.values.firstOrNull { it.smsgw && it.online }
        val why = when {
            to.length !in 5..16 || text.isEmpty() -> "bad_number"
            gw == null -> "no_gateway"
            else -> {
                val now = System.currentTimeMillis()
                if (now - smsWinStart > 60000) { smsWinStart = now; smsCount = 0 }
                if (++smsCount > 20) "limit" else ""
            }
        }
        if (why.isNotEmpty()) {
            sendTo(p, jo("t" to "smsres", "ok" to false, "why" to why))
            return
        }
        sendTo(gw!!, jo("t" to "smsout", "to" to to, "text" to text))
        sendTo(p, jo("t" to "smsres", "ok" to true))
        logEvent("SMS → $to (" + label(p) + ")")
    }

    // ------------------------------------------------------------------ P2P direct (semnalizare)

    private fun hex(b: ByteArray) = b.joinToString("") { "%02x".format(it) }

    private fun sameNet(a: java.net.InetSocketAddress, b: java.net.InetSocketAddress): Boolean {
        val x = a.address
        val y = b.address
        return x == y || (x.isSiteLocalAddress && y.isSiteLocalAddress)
    }

    /** Punctul de întâlnire UDP: clientul trimite „CUPLAJP|id|tok”, hubul îi notează adresa văzută (după NAT). */
    private fun rendezvousLoop() {
        var d: DatagramSocket? = null
        try {
            d = DatagramSocket(null)
            d.reuseAddress = true
            d.bind(InetSocketAddress(port + P2P_PORT_OFFSET))
            udpSock = d
            val buf = ByteArray(256)
            while (running) {
                val pk = DatagramPacket(buf, buf.size)
                d.receive(pk)
                val t = String(pk.data, 0, pk.length, Charsets.UTF_8).split("|")
                if (t.size == 3 && t[0] == "CUPLAJP") {
                    var ok = false
                    synchronized(lock) {
                        val q = peers[t[1]]
                        if (q != null && q.online && q.tok.isNotEmpty() && q.tok == t[2]) {
                            q.udp = InetSocketAddress(pk.address, pk.port)
                            ok = true
                        }
                    }
                    if (ok) {
                        val r = "CUPLAJP-OK".toByteArray()
                        d.send(DatagramPacket(r, r.size, pk.socketAddress))
                    }
                }
            }
        } catch (_: Exception) {
        } finally {
            d?.close()
        }
    }

    private fun tryP2p(c: Call) {
        if (p2pMode == 0 || c.listeners.isNotEmpty() || c.p2pKey != null) return
        if (cross.isNotEmpty() && (crossed(c.a) || crossed(c.b))) return
        val a = c.a
        val b = c.b
        if (!a.p2p || !b.p2p || a.local || b.local || a.muted || b.muted) return
        val ua = a.udp ?: return
        val ub = b.udp ?: return
        if (p2pMode == 1 && !sameNet(ua, ub)) return
        val key = ByteArray(16).also { rnd.nextBytes(it) }
        c.p2pKey = key
        fun cands(p: Peer, u: InetSocketAddress): JSONArray {
            val arr = JSONArray()
            if (p.lan.isNotEmpty()) arr.put(p.lan)
            arr.put((u.address.hostAddress ?: "") + ":" + u.port)
            return arr
        }
        sendTo(a, jo("t" to "p2p", "key" to hex(key), "cand" to cands(b, ub), "init" to true))
        sendTo(b, jo("t" to "p2p", "key" to hex(key), "cand" to cands(a, ua), "init" to false))
        logEvent("P2P " + label(a) + " ↔ " + label(b))
    }

    private fun stopP2p(c: Call) {
        if (c.p2pKey == null) return
        c.p2pKey = null
        sendTo(c.a, jo("t" to "p2pstop"))
        sendTo(c.b, jo("t" to "p2pstop"))
        logEvent("P2P oprit " + label(c.a) + " ↔ " + label(c.b))
    }

    private fun connect(c: Call, forNum: String) {
        c.connected = true
        c.tConn = System.currentTimeMillis()
        c.a.offhook = true
        c.b.offhook = true
        sendTo(c.a, jo("t" to "connected", "peer" to c.b.number, "name" to c.b.name))
        sendTo(c.b, jo("t" to "connected", "peer" to c.a.number, "name" to c.a.name, "forNum" to forNum))
        val pb = partnerOf(c.b)
        if (pb != null && pb.callId == 0) sendTo(pb, jo("t" to "stopring"))
        tryP2p(c)
        if (gapOn && c.a.era > 0 && c.b.era > 0 && Era.kind(c.a.era) != Era.kind(c.b.era)) {
            val yrs = kotlin.math.abs(c.a.era - c.b.era)
            for ((x, y) in listOf(c.a to c.b, c.b to c.a)) {
                sendTo(x, jo("t" to "lineq", "level" to 2))
                sendTo(x, jo("t" to "gap", "years" to yrs, "era" to y.era))
            }
        }
        if (coinsOn && !c.blind) earn(c.a, -1)
        logEvent("conectat " + label(c.a) + " ↔ " + label(c.b) + if (forNum.isNotEmpty()) " (răspuns greșit, era pentru $forNum)" else "")
    }

    private fun answer(p: Peer) {
        val c = calls[p.callId]
        if (c != null) {
            if (c.blind && !c.connected) {
                if (p === c.a) c.ansA = true else if (p === c.b) c.ansB = true
                if (c.ansA && c.ansB) connect(c, "") else { p.offhook = true; sendTo(p, jo("t" to "ringback")) }
            } else if (c.b === p && !c.connected) connect(c, "")
            return
        }
        if (p.offhook) return
        // vecinul de pe linia cuplată a ridicat receptorul când suna pentru celălalt abonat
        val pa = partnerOf(p) ?: return
        val c2 = calls[pa.callId] ?: return
        if (c2.b === pa && !c2.connected) {
            val old = c2.b
            c2.b = p
            old.callId = 0
            p.callId = c2.id
            sendTo(old, jo("t" to "stopring"))
            connect(c2, old.number)
        }
    }

    private fun endCall(c: Call, by: Peer?, why: String) {
        calls.remove(c.id)
        val all = ArrayList<Peer>()
        all.add(c.a)
        all.add(c.b)
        all.addAll(c.listeners)
        val pb = partnerOf(c.b)
        for (x in all) {
            reset(x)
            sendTo(x, jo("t" to "ended", "why" to why, "by" to (by?.number ?: "")))
            if (gapOn) sendTo(x, jo("t" to "lineq", "level" to x.noise))
        }
        if (!c.connected && pb != null) sendTo(pb, jo("t" to "stopring"))
        val dur = if (c.connected) (System.currentTimeMillis() - c.tConn) / 1000 else 0
        if (c.connected) {
            c.a.rec(c.b.number, c.b.name, dur.toInt(), if (c.blind) "in" else "out")
            c.b.rec(c.a.number, c.a.name, dur.toInt(), "in")
            for (l in c.listeners) if (!l.silent) l.rec(c.a.number, c.a.name, ((System.currentTimeMillis() - l.listenAt) / 1000).toInt(), "listen")
        } else if (!c.blind) {
            c.a.rec(c.b.number, c.b.name, 0, "noans")
            c.b.rec(c.a.number, c.a.name, 0, "missed")
        }
        logEvent("încheiat " + label(c.a) + " ↔ " + label(c.b) + " [" + why + (if (c.connected) ", ${dur}s" else "") + "]")
    }

    /** Abonatul a închis (sau a căzut) cât aștepta operatorul: cererea dispare și de la echipă. */
    private fun dropOp(p: Peer) {
        val gone = opQ.filter { it.from === p }
        if (gone.isEmpty()) return
        opQ.removeAll(gone.toSet())
        for (r in gone) for (s in peers.values) if (isStaff(s) && s.online) sendTo(s, jo("t" to "opdone", "id" to r.id))
    }

    private fun hangup(p: Peer) {
        val c = calls[p.callId]
        if (c == null) {
            dropOp(p)
            reset(p)
            return
        }
        if (p.listening) {
            c.listeners.remove(p)
            val wasSilent = p.silent
            if (!wasSilent) p.rec(c.a.number, c.a.name, ((System.currentTimeMillis() - p.listenAt) / 1000).toInt(), "listen")
            reset(p)
            sendTo(p, jo("t" to "ended", "why" to "left"))
            if (clickOnJoin && !wasSilent) for (x in c.members()) sendTo(x, jo("t" to "click"))
            return
        }
        val rejected = !c.connected && p === c.b
        endCall(c, p, if (rejected) "rejected" else "hangup")
    }

    private fun sweep() {
        val now = System.currentTimeMillis()
        for (c in calls.values.toList()) {
            if (!c.connected && now - c.t0 > ringTimeoutMs) endCall(c, null, "noanswer")
        }
        // centrala: cererea la care nu răspunde nimeni într-un minut se închide cu „ocupat”
        for (r in opQ.filter { now - it.at > 60000 }) {
            opQ.remove(r)
            if (r.from.online && r.from.callId == 0) { sendTo(r.from, jo("t" to "busy")); r.from.offhook = false }
            for (s in peers.values) if (isStaff(s) && s.online) sendTo(s, jo("t" to "opdone", "id" to r.id))
        }
        // fantomele plecate nu rămân în lista abonaților
        val gone = peers.values.filter { it.id.startsWith("ghost-") && !it.online && now - it.seen > 15000 }
        if (gone.isNotEmpty()) { for (q in gone) peers.remove(q.id); broadcastPeers() }
    }

    private fun monitor(p: Peer, number: String) {
        if (p.callId != 0) return
        val t = peers.values.firstOrNull { it.number == number } ?: return
        val c = calls[t.callId] ?: return
        if (!c.connected) return
        joinListen(p, c, true)
    }

    // ------------------------------------------------------------------ cuplaj (linii comune)

    private fun couple(a: String, b: String) {
        val pa = peers[a] ?: return
        val pb = peers[b] ?: return
        if (pa === pb) return
        detach(pa, false)
        detach(pb, false)
        lineSeq++
        pa.line = lineSeq
        pa.slot = 0
        pb.line = lineSeq
        pb.slot = 1
        pushLine(pa)
        pushLine(pb)
        logEvent("cuplaj " + label(pa) + " ⇄ " + label(pb))
        persist()
        broadcastPeers()
    }

    private fun detach(p: Peer, push: Boolean = true) {
        val pa = partnerOf(p)
        p.line = 0
        p.slot = 0
        if (pa != null) {
            pa.line = 0
            pa.slot = 0
            pushLine(pa)
        }
        if (push) pushLine(p)
    }

    private fun uncouple(id: String) {
        val p = peers[id] ?: return
        detach(p)
        persist()
        broadcastPeers()
    }

    private fun autoCouple() {
        val sp = peers.values.filter { it.role == "spectator" }
        for (x in peers.values) {
            x.line = 0
            x.slot = 0
        }
        var i = 0
        while (i + 1 < sp.size) {
            lineSeq++
            sp[i].line = lineSeq
            sp[i].slot = 0
            sp[i + 1].line = lineSeq
            sp[i + 1].slot = 1
            i += 2
        }
        for (x in peers.values) pushLine(x)
        logEvent("auto-perechi: " + (sp.size / 2))
        persist()
        broadcastPeers()
    }

    private fun setNum(id: String, number: String) {
        val p = peers[id] ?: return
        if (number.isEmpty() || number.length > 12) return
        if (peers.values.any { it !== p && it.number == number }) return
        p.number = number
        sendTo(p, welcome(p))
        persist()
        broadcastPeers()
    }

    private fun forget(id: String) {
        val p = peers[id] ?: return
        if (p.role == "regie" && p.online) return
        hangup(p)
        val pa = partnerOf(p)
        if (pa != null) {
            pa.line = 0
            pa.slot = 0
            pushLine(pa)
        }
        peers.remove(id)
        p.conn?.close()
        logEvent("eliminat " + label(p))
        persist()
        broadcastPeers()
    }

    // ------------------------------------------------------------------ audio

    private fun onAudio(p: Peer, data: ByteArray, type: Int) {
        if (p.muted) return
        if (tapeSrc == p.id) {
            if (System.currentTimeMillis() > tapeUntil || tapeBytes > 6_000_000) tapeSrc = null
            else synchronized(tapeFrames) { tapeFrames.add(byteArrayOf(type.toByte()) + data); tapeBytes += data.size + 1 }
        }
        val mode = data[0].toInt()
        val out = ByteArray(data.size)
        System.arraycopy(data, 1, out, 1, data.size - 1)
        out[0] = (if (mode == 1) Media_PA_SRC else p.src).toByte()
        val f = Frame(type, out)
        val dest: List<Peer> = when (mode) {
            0 -> {
                val c = calls[p.callId]
                if (c == null || !c.connected || (p.listening && !p.talking)) emptyList()
                else (c.members() + c.listeners).filter { it !== p }
            }
            1 -> if (isStaff(p)) peers.values.filter { it !== p } else emptyList()
            2 -> peers.values.filter { it !== p && isStaff(it) }
            else -> emptyList()
        }
        for (d in dest) d.conn?.send(f)
        // fire încrucișate: convorbirea se aude slab, cu intermitențe, în altă convorbire
        if (mode == 0 && cross.isNotEmpty() && dest.isNotEmpty() && (System.currentTimeMillis() / 1000) % 7 < crossDuty) {
            val c = calls[p.callId] ?: return
            var xf: Frame? = null
            for (m in c.members()) for (k in cross) {
                val i = k.indexOf('|')
                val other = when (m.id) { k.substring(0, i) -> k.substring(i + 1); k.substring(i + 1) -> k.substring(0, i); else -> continue }
                val q = peers[other] ?: continue
                val qc = calls[q.callId] ?: continue
                if (qc === c || !qc.connected || q.listening) continue
                val fr = xf ?: Frame(type, out.copyOf().also { it[0] = Cross_SRC.toByte() }).also { xf = it }
                q.conn?.send(fr)
            }
        }
    }
}

/** Sursa audio rezervată anunțurilor PA (au prioritate: restul sunetelor se atenuează). */
const val Media_PA_SRC = 254

/** Sursa audio a casetofonului-fantomă. */
const val Tape_SRC = 253

/** Sursa audio a convorbirii străine auzite prin fire încrucișate (redată mult mai încet). */
const val Cross_SRC = 252
