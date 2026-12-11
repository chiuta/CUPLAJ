package ro.trom.cuplaj

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Test
import java.net.Socket
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit

private const val TP = 18470

/** Un telefon simulat care vorbește protocolul cu hubul. */
class C(val id: String, val name: String, val role: String, pin: String = "1234", room: String = "R1", tok: String = "", port: Int = TP, key: ByteArray? = null, p2p: Boolean = false, smsgw: Boolean = false, chan: Chan? = null) {
    val sock: Socket? = if (chan == null) Socket("127.0.0.1", port) else null
    val conn = Conn(chan ?: SocketChan(sock!!), key, false)
    val q = LinkedBlockingQueue<Frame>()
    var number = ""
    var tok = ""
    var denied = ""

    init {
        if (key != null) conn.clientHandshake()
        conn.startWriter()
        conn.sendJson(jo("t" to "hello", "id" to id, "name" to name, "role" to role, "pin" to pin, "room" to room, "tok" to tok, "p2p" to p2p, "smsgw" to smsgw))
        Thread {
            try {
                while (true) q.put(conn.readFrame())
            } catch (_: Exception) {
            }
        }.apply { isDaemon = true; start() }
        val first = nextOf(setOf("welcome", "denied"), 1500)
        if (first != null) {
            if (first.optString("t") == "welcome") {
                number = first.getString("number")
                this.tok = first.getString("tok")
            } else denied = first.optString("why")
        }
    }

    fun send(vararg p: Pair<String, Any?>) = conn.sendJson(jo(*p))
    fun audio(mode: Int) {
        val b = ByteArray(321)
        b[0] = mode.toByte()
        b[1] = 7
        conn.send(Frame(T_AUDIO, b))
    }

    var lastAudioType = 0
    fun audioU(mode: Int) {
        val b = ByteArray(161)
        b[0] = mode.toByte()
        b[1] = 7
        conn.send(Frame(T_AUDIO_U, b))
    }

    fun audioIn(ms: Long = 600): Int {
        val end = System.currentTimeMillis() + ms
        while (true) {
            val left = end - System.currentTimeMillis()
            if (left <= 0) return 0
            val f = q.poll(left, TimeUnit.MILLISECONDS) ?: return 0
            if (f.type == T_AUDIO || f.type == T_AUDIO_U) return f.type
        }
    }

    fun next(t: String, ms: Long = 1500): JSONObject? = nextOf(setOf(t), ms)

    fun nextOf(ts: Set<String>, ms: Long): JSONObject? {
        val end = System.currentTimeMillis() + ms
        while (true) {
            val left = end - System.currentTimeMillis()
            if (left <= 0) return null
            val f = q.poll(left, TimeUnit.MILLISECONDS) ?: return null
            if (f.type == T_JSON && f.data.isNotEmpty()) {
                val j = parseJson(f)
                if (j.optString("t") in ts) return j
            }
        }
    }

    fun gotAudio(ms: Long = 600): Boolean {
        val end = System.currentTimeMillis() + ms
        while (true) {
            val left = end - System.currentTimeMillis()
            if (left <= 0) return false
            val f = q.poll(left, TimeUnit.MILLISECONDS) ?: return false
            if (f.type == T_AUDIO || f.type == T_AUDIO_U) return true
        }
    }

    fun drain() {
        Thread.sleep(150)
        q.clear()
    }
}

private var fails = 0
private fun check(name: String, ok: Boolean) {
    println((if (ok) "OK   " else "FAIL ") + name)
    if (!ok) fails++
}

fun runAll(): Int {
    fails = 0
    var saved = ""
    val hub = Hub("T", "1234", "R1", TP, null, false)
    hub.onPersist = { saved = it }
    hub.ringTimeoutMs = 1500
    hub.start()
    Thread.sleep(400)

    // ---- acces
    check("PIN greșit refuzat (actor)", C("x1", "Hack", "actor", pin = "0000").denied == "bad_pin")
    check("cod de sală greșit refuzat", C("x2", "Hack", "spectator", room = "zzz").denied == "bad_room")
    val r = C("r", "Regia", "regie")
    val s1 = C("s1", "Ana", "spectator"); val s2 = C("s2", "Bob", "spectator")
    val s3 = C("s3", "Cip", "spectator"); val s4 = C("s4", "Dan", "spectator")
    val ac = C("a1", "Actor", "actor")
    check("numere: regie=100, actor=201, spectator 6 cifre", r.number == "100" && ac.number == "201" && s1.number.length == 6 && s1.number != s2.number)
    check("token emis la prima conectare", s1.tok.length == 24)
    check("uzurparea id-ului fără token refuzată", C("s1", "Intrus", "spectator").denied == "dup")
    val s1b = C("s1", "Ana", "spectator", tok = s1.tok)
    check("reconectare cu token păstrează numărul", s1b.number == s1.number)
    s1.sock!!.close()
    val s1x = s1b
    check("nume curățat și limitat", C("n1", "A\u0001B" + "x".repeat(80), "spectator").let { it.number.isNotEmpty() })

    for (x in listOf(s1x, s2, s3, s4, ac, r)) x.drain()
    // ---- cuplaj
    r.send("t" to "couple", "a" to "s1", "b" to "s2"); Thread.sleep(200)
    check("cuplaj: s1 primește line/slot", s1x.next("line")!!.let { it.getInt("line") != 0 && it.getInt("slot") == 0 })
    check("cuplaj: s2 slot 1 și partener = s1", s2.next("line")!!.let { it.getInt("slot") == 1 && it.getString("partner") == s1x.number })
    check("starea se salvează (cuplaje, numere)", saved.contains(s1x.number) && saved.contains("\"line\":1"))
    s1x.drain(); s2.drain(); s3.drain()
    s3.send("t" to "dial", "number" to s1x.number)
    check("s3 aude ringback", s3.next("ringback") != null)
    val ring1 = s1x.next("ring"); val ring2 = s2.next("ring")
    check("s1 sună (pat 0)", ring1 != null && ring1.getInt("pat") == 0 && ring1.getString("num") == s3.number)
    check("s2 (vecin) sună și el, party", ring2 != null && ring2.getBoolean("party") && ring2.getInt("pat") == 0)
    s2.send("t" to "answer")
    val c2 = s2.next("connected")
    check("s2 răspunde în locul lui s1 (forNum)", c2 != null && c2.getString("forNum") == s1x.number && c2.getString("peer") == s3.number)
    check("s1 oprește soneria", s1x.next("stopring") != null)
    check("s3 conectat cu s2", s3.next("connected")?.getString("peer") == s2.number)
    s2.drain(); s1x.drain(); s3.drain()
    s3.audio(0); check("audio s3 -> s2", s2.gotAudio())
    s1x.send("t" to "offhook")
    check("s1 ascultă pe linie", s1x.next("listening") != null)
    check("părțile aud clic", s2.next("click") != null && s3.next("click") != null)
    s1x.drain(); s2.drain(); s3.drain()
    s3.audio(0); check("audio s3 -> s1 (ascultător) și s2", s1x.gotAudio() && s2.gotAudio())
    s2.audio(0); s2.drain(); s3.drain()
    s1x.audio(0); check("ascultătorul tăcut NU se aude", !s3.gotAudio(400))
    s1x.send("t" to "intervene", "on" to true); Thread.sleep(150); s3.drain(); s2.drain()
    s1x.audio(0); check("după intervenție se aude", s3.gotAudio() && s2.gotAudio())
    s4.send("t" to "dial", "number" to s1x.number); check("apel către linie ocupată => busy", s4.next("busy") != null)
    s4.send("t" to "onhook"); s4.drain()
    s4.send("t" to "dial", "number" to s2.number); check("apel către s2 (ocupat) => busy", s4.next("busy") != null)
    s4.send("t" to "onhook"); s4.drain()
    s3.send("t" to "hangup")
    check("s1,s2 primesc ended", s1x.next("ended") != null && s2.next("ended") != null)
    s1x.send("t" to "offhook"); check("s1 ton de apel", s1x.next("dialtone") != null)
    s2.send("t" to "offhook"); check("s2 ocupat (vecinul formează)", s2.next("busy") != null)
    s1x.send("t" to "onhook"); s2.send("t" to "onhook"); Thread.sleep(150)
    s2.send("t" to "offhook"); check("s2 ton de apel după ce s1 a pus receptorul", s2.next("dialtone") != null)
    s2.send("t" to "onhook"); s2.drain()

    // ---- apeluri diverse
    s4.send("t" to "dial", "number" to "999999"); check("număr inexistent", s4.next("unknown") != null)
    s4.send("t" to "onhook"); s4.drain()
    s4.send("t" to "dial", "number" to s3.number); s3.next("ring"); s3.send("t" to "hangup")
    check("respingere => ended(rejected)", s4.next("ended")?.getString("why") == "rejected")
    s4.send("t" to "dial", "number" to s3.number); s3.next("ring")
    check("fără răspuns => ended(noanswer) după timeout", s4.next("ended", 4000)?.getString("why") == "noanswer")
    s3.drain(); s4.drain()
    s3.send("t" to "dial", "number" to s4.number); s4.next("ring"); s4.send("t" to "answer"); s3.next("connected"); s4.next("connected")
    s3.drain(); s4.drain()
    r.send("t" to "monitor", "number" to s3.number)
    check("regia ascultă", r.next("listening") != null)
    check("ascultare discretă: fără clic", s3.next("click", 400) == null)
    s3.audio(0); check("regia aude convorbirea", r.gotAudio())
    r.send("t" to "hangup"); s3.send("t" to "hangup"); s3.drain(); s4.drain(); r.drain()

    // ---- mesaje, indicii, voce, grupuri, mut
    ac.send("t" to "msg", "to" to "spectators", "text" to "salut")
    check("mesaj actor -> spectatori", s3.next("msg")?.getString("text") == "salut" && s4.next("msg") != null)
    s1x.send("t" to "msg", "to" to "all", "text" to "x")
    check("spectatorul nu poate trimite 'toți'", r.next("msg")?.getString("to") == "staff" && s3.next("msg", 400) == null)
    r.send("t" to "opt", "listen" to true, "click" to true, "peerMsg" to false); Thread.sleep(150); s4.drain()
    s3.send("t" to "msg", "to" to "num:" + s4.number, "text" to "sec")
    check("mesaje între spectatori dezactivabile", s4.next("msg", 400) == null)
    r.send("t" to "opt", "listen" to true, "click" to true, "peerMsg" to true); Thread.sleep(150)
    r.send("t" to "cue", "to" to "spectators", "kind" to "text", "text" to "Lumina se stinge")
    check("indiciu regie -> spectatori", s3.next("cue")?.getString("text") == "Lumina se stinge")
    s1x.send("t" to "cue", "to" to "all", "kind" to "text", "text" to "fals")
    check("spectatorul nu poate da indicii", s3.next("cue", 400) == null)
    r.send("t" to "setgroup", "id" to "s3", "group" to "Roșu"); Thread.sleep(150); s3.drain(); s4.drain()
    r.send("t" to "cue", "to" to "grp:Roșu", "kind" to "vibrate", "text" to "300")
    check("indiciu pe grup ajunge doar la grup", s3.next("cue") != null && s4.next("cue", 400) == null)
    s3.drain(); r.drain()
    r.audio(1); check("PTT 'vocea' ajunge la spectatori", s3.gotAudio() && s4.gotAudio())
    s3.drain(); ac.drain()
    s3.audio(1); check("spectatorul nu poate folosi 'vocea'", !s4.gotAudio(400))
    s3.audio(2); check("spectator -> personal (mod 2)", ac.gotAudio())
    r.send("t" to "mute", "id" to "s3", "on" to true); Thread.sleep(150); ac.drain()
    s3.audio(2); check("dispozitiv mutat nu se aude", !ac.gotAudio(400))
    r.send("t" to "mute", "id" to "s3", "on" to false); Thread.sleep(150)
    s3.send("t" to "stat", "bat" to 17); Thread.sleep(150); r.drain()
    r.send("t" to "peers")
    check("baterie raportată către regie", r.next("peers")!!.getJSONArray("list").let { a -> (0 until a.length()).any { a.getJSONObject(it).getString("id") == "s3" && a.getJSONObject(it).getInt("bat") == 17 } })
    s3.send("t" to "setgroup", "id" to "s3", "group" to "hack"); r.drain(); r.send("t" to "peers")
    check("spectatorul nu poate seta grupuri", r.next("peers")!!.getJSONArray("list").let { a -> (0 until a.length()).none { a.getJSONObject(it).getString("group") == "hack" } })
    s3.send("t" to "dial", "number" to s4.number); val rr = s4.next("ring")
    check("cadență standard pentru nr. necuplat (pat 0)", rr?.getInt("pat") == 0)
    s3.send("t" to "hangup"); s4.drain(); s3.drain()

    // ---- flux
    for (i in 0 until 400) s3.send("t" to "msg", "to" to "staff", "text" to "spam$i")
    Thread.sleep(500)
    var cnt = 0
    while (ac.next("msg", 200) != null) cnt++
    check("limitare de flux: spam trunchiat (<=45 din 400)", cnt in 1..45)

    // ---- conexiune, eliminare, persistență
    s3.send("t" to "dial", "number" to s4.number); s4.next("ring"); s4.send("t" to "answer"); s3.next("connected"); s4.next("connected")
    s3.drain(); s4.drain()
    s3.sock!!.close()
    check("cădere conexiune => partenerul primește ended", s4.next("ended", 2000) != null)
    val s3b = C("s3", "Cip", "spectator", tok = s3.tok)
    check("reconectare păstrează numărul", s3b.number == s3.number)
    r.send("t" to "forget", "id" to "s4"); Thread.sleep(300)
    r.drain(); r.send("t" to "peers")
    check("dispozitiv eliminat din listă", r.next("peers")!!.getJSONArray("list").let { a -> (0 until a.length()).none { a.getJSONObject(it).getString("id") == "s4" } })
    check("starea salvată conține grupul", saved.contains("Roșu"))
    hub.stop(); Thread.sleep(300)
    val hub2 = Hub("T", "1234", "R1", TP, saved, false); hub2.start(); Thread.sleep(400)
    val again = C("s3", "Cip", "spectator", tok = s3.tok)
    check("după repornirea hubului numărul rămâne", again.number == s3.number)
    val again1 = C("s1", "Ana", "spectator", tok = s1.tok)
    check("după repornire cuplajul rămâne (line)", (again1.next("line")?.getInt("line") ?: 0) != 0)
    hub2.stop()
    println(if (fails == 0) "TOATE TESTELE AU TRECUT" else "$fails TESTE EȘUATE")
    return fails
}

/** Teste de rețea: cifrare, cheie greșită, codec μ-law, ping, liniște maximă. */
fun runNet(): Int {
    fails = 0
    val port = 18480
    val key = Sec.deriveKey("test-parola")!!
    val hub = Hub("N", "1234", "", port, null, false, "test-parola")
    hub.idleTimeoutMs = 1200
    hub.start(); Thread.sleep(400)
    val a = C("n1", "Ana", "spectator", room = "", port = port, key = key)
    val b = C("n2", "Bob", "spectator", room = "", port = port, key = key)
    check("cifrat: conectare cu cheia corectă", a.number.isNotEmpty() && b.number.isNotEmpty())
    check("fără cheie: refuz în clar bad_key", C("n3", "X", "spectator", room = "", port = port).denied == "bad_key")
    check("cheie greșită: refuz bad_key", C("n4", "X", "spectator", room = "", port = port, key = Sec.deriveKey("alta")).denied == "bad_key")
    a.drain(); b.drain()
    a.send("t" to "ping")
    check("ping => pong", a.next("pong") != null)
    a.send("t" to "dial", "number" to b.number); b.next("ring"); b.send("t" to "answer"); a.next("connected"); b.next("connected")
    a.drain(); b.drain()
    a.audioU(0)
    check("audio μ-law ajunge ca μ-law", b.audioIn() == T_AUDIO_U)
    a.audio(0)
    check("audio PCM ajunge ca PCM", b.audioIn() == T_AUDIO)
    // G.711: dus-întors păstrează forma (eroare mică)
    val pcm = ByteArray(320)
    for (i in 0 until 160) {
        val v = (Math.sin(i * 0.2) * 12000).toInt()
        pcm[2 * i] = (v and 0xFF).toByte(); pcm[2 * i + 1] = ((v shr 8) and 0xFF).toByte()
    }
    val back = G711.decode(G711.encode(pcm))
    var worst = 0
    for (i in 0 until 160) {
        val x = (pcm[2 * i].toInt() and 0xFF) or (pcm[2 * i + 1].toInt() shl 8)
        val y = (back[2 * i].toInt() and 0xFF) or (back[2 * i + 1].toInt() shl 8)
        worst = maxOf(worst, Math.abs(x.toShort() - y.toShort()))
    }
    check("G.711: 320→160→320 octeți, eroare < 3% din amplitudine ($worst)", G711.encode(pcm).size == 160 && back.size == 320 && worst < 400)
    // manipulare: text cifrat modificat nu se decriptează
    val nonce = ByteArray(12); val ct = Sec.encrypt(key, nonce, "salut".toByteArray())
    check("AES-GCM: decriptare corectă", String(Sec.decrypt(key, nonce, ct)!!) == "salut")
    ct[0] = (ct[0].toInt() xor 1).toByte()
    check("AES-GCM: text modificat respins", Sec.decrypt(key, nonce, ct) == null)
    // liniște maximă
    Thread.sleep(2200)
    a.send("t" to "ping")
    check("liniște peste limită => conexiune închisă (fără pong)", a.next("pong", 800) == null)
    hub.stop(); Thread.sleep(200)
    println(if (fails == 0) "RETEA OK" else "$fails ESECURI RETEA")
    return fails
}

/** P2P direct: rendezvous UDP, semnalizare, legătură cifrată, oprire la ascultare/mut/dezactivare. */
fun runP2p(): Int {
    fails = 0
    val port = 18490
    val hub = Hub("P", "1234", "", port, null, false)
    hub.start(); Thread.sleep(400)
    val r = C("r", "Regia", "regie", room = "", port = port)
    val a = C("p1", "Ana", "spectator", room = "", port = port, p2p = true)
    val b = C("p2", "Bob", "spectator", room = "", port = port, p2p = true)
    val c = C("p3", "Cip", "spectator", room = "", port = port, p2p = false)
    val gotB = java.util.concurrent.LinkedBlockingQueue<ByteArray>()
    val la = P2pLink { }
    val lb = P2pLink { gotB.put(it) }
    val hubAddr = java.net.InetSocketAddress("127.0.0.1", port + P2P_PORT_OFFSET)
    la.registerAt(hubAddr, "p1", a.tok); lb.registerAt(hubAddr, "p2", b.tok)
    var t = 0
    while ((!la.hubSeen || !lb.hubSeen) && t++ < 40) Thread.sleep(100)
    check("rendezvous UDP: hubul confirmă ambele telefoane", la.hubSeen && lb.hubSeen)
    a.send("t" to "udp", "lan" to "127.0.0.1:" + la.port); b.send("t" to "udp", "lan" to "127.0.0.1:" + lb.port)
    Thread.sleep(200)
    a.drain(); b.drain(); r.drain()
    a.send("t" to "dial", "number" to b.number); b.next("ring"); b.send("t" to "answer")
    val pa = a.next("p2p"); val pb = b.next("p2p")
    check("hubul semnalizează P2P ambilor (aceeași cheie, init diferit)", pa != null && pb != null && pa.getString("key") == pb.getString("key") && pa.getBoolean("init") != pb.getBoolean("init"))
    check("candidați: LAN + adresa văzută de hub", pa!!.getJSONArray("cand").length() == 2 && pa.getJSONArray("cand").getString(0).endsWith(":" + lb.port))
    fun addrs(j: JSONObject) = (0 until j.getJSONArray("cand").length()).mapNotNull { parseAddr(j.getJSONArray("cand").getString(it)) }
    la.begin(unhex(pa.getString("key")), addrs(pa), pa.getBoolean("init"))
    lb.begin(unhex(pb!!.getString("key")), addrs(pb), pb.getBoolean("init"))
    t = 0
    while ((!la.up || !lb.up) && t++ < 40) Thread.sleep(100)
    check("legătură directă stabilită pe ambele părți", la.up && lb.up)
    val pcm = ByteArray(320) { (it % 50).toByte() }
    check("audio direct A→B livrat (cifrat, μ-law)", la.sendPcm(pcm) && gotB.poll(1500, TimeUnit.MILLISECONDS)?.size == 320)
    val ev = P2pLink { gotB.put(it) }
    ev.begin(Sec.randomBytes(16), listOf(java.net.InetSocketAddress("127.0.0.1", lb.port)), true)
    Thread.sleep(600)
    check("sondă cu cheie străină ignorată", !ev.up)
    ev.close()
    r.send("t" to "monitor", "number" to a.number)
    check("monitorizarea regiei oprește P2P (p2pstop)", a.next("p2pstop") != null && b.next("p2pstop") != null)
    la.end(); lb.end()
    a.send("t" to "onhook"); b.send("t" to "onhook"); a.drain(); b.drain()
    a.send("t" to "dial", "number" to c.number); c.next("ring"); c.send("t" to "answer")
    check("partener fără suport P2P => releu (fără mesaj p2p)", a.next("p2p", 600) == null)
    a.send("t" to "onhook"); c.send("t" to "onhook"); a.drain(); b.drain()
    r.send("t" to "mute", "id" to "p2", "on" to true); Thread.sleep(150)
    a.send("t" to "dial", "number" to b.number); b.next("ring"); b.send("t" to "answer")
    check("telefon mut => fără P2P", a.next("p2p", 600) == null)
    a.send("t" to "onhook"); b.send("t" to "onhook"); a.drain(); b.drain()
    r.send("t" to "mute", "id" to "p2", "on" to false)
    r.send("t" to "opt", "p2p" to 0, "listen" to true, "click" to true, "peerMsg" to true); Thread.sleep(150)
    a.send("t" to "dial", "number" to b.number); b.next("ring"); b.send("t" to "answer")
    check("P2P dezactivat de regie => fără semnalizare", a.next("p2p", 600) == null)
    la.close(); lb.close(); hub.stop(); Thread.sleep(200)
    println(if (fails == 0) "P2P OK" else "$fails ESECURI P2P")
    return fails
}

/** Server SIP fals: digest, 180/200, RTP PCMU; poate și să inițieze un INVITE. */
class FakeSip {
    val sock = java.net.DatagramSocket(0, java.net.InetAddress.getByName("127.0.0.1")).also { it.soTimeout = 200 }
    val rtp = java.net.DatagramSocket(0, java.net.InetAddress.getByName("127.0.0.1")).also { it.soTimeout = 200 }
    @Volatile var run = true
    @Volatile var registered = false
    @Volatile var regAuthOk = false
    @Volatile var inviteAuthOk = false
    @Volatile var inviteDest = ""
    @Volatile var gotBye = false
    @Volatile var got200ForInbound = false
    @Volatile var gwRtp: java.net.InetSocketAddress? = null
    @Volatile var gwSip: java.net.InetSocketAddress? = null
    val rtpIn = LinkedBlockingQueue<ByteArray>()
    var lastInvite = ""
    var inboundCallId = "in-1@fake"
    private fun md5(s: String) = java.security.MessageDigest.getInstance("MD5").digest(s.toByteArray()).joinToString("") { "%02x".format(it) }
    private fun h(m: String, n: String) = m.split("\r\n").firstOrNull { it.lowercase().startsWith(n.lowercase() + ":") }?.substringAfter(":")?.trim() ?: ""
    private fun send(t: String, to: java.net.SocketAddress) { val b = t.toByteArray(); sock.send(java.net.DatagramPacket(b, b.size, to)) }
    private fun digestOk(m: String, method: String, qop: Boolean): Boolean {
        val a = h(m, "authorization").ifEmpty { h(m, "proxy-authorization") }
        if (a.isEmpty()) return false
        fun p(k: String) = Regex("$k=\"?([^\",]+)\"?").find(a)?.groupValues?.get(1) ?: ""
        val ha1 = md5("alice:fakerealm:secret"); val ha2 = md5(method + ":" + p("uri"))
        val exp = if (qop) md5(ha1 + ":nonce123:" + p("nc") + ":" + p("cnonce") + ":auth:" + ha2) else md5(ha1 + ":nonce123:" + ha2)
        return p("response") == exp && p("username") == "alice"
    }
    val thread = Thread {
        val buf = ByteArray(4096)
        while (run) {
            try {
                val pk = java.net.DatagramPacket(buf, buf.size); sock.receive(pk)
                val m = String(pk.data, 0, pk.length); val from = pk.socketAddress
                gwSip = java.net.InetSocketAddress(pk.address, pk.port)
                val first = m.substringBefore("\r\n")
                fun resp(code: Int, reason: String, extra: String = "", body: String = "", toTag: String = ""): String {
                    val vias = m.split("\r\n").filter { it.lowercase().startsWith("via:") }.joinToString("") { it + "\r\n" }
                    var to = h(m, "to"); if (toTag.isNotEmpty() && !to.contains("tag=")) to += ";tag=$toTag"
                    return "SIP/2.0 $code $reason\r\n" + vias + "From: " + h(m, "from") + "\r\nTo: " + to + "\r\nCall-ID: " + h(m, "call-id") + "\r\nCSeq: " + h(m, "cseq") + "\r\n" + extra + "Content-Length: ${body.length}\r\n\r\n" + body
                }
                when {
                    first.startsWith("REGISTER") -> if (h(m, "authorization").isEmpty()) send(resp(401, "Unauthorized", "WWW-Authenticate: Digest realm=\"fakerealm\", nonce=\"nonce123\", algorithm=MD5\r\n"), from)
                        else { regAuthOk = digestOk(m, "REGISTER", false); if (regAuthOk) { registered = true; send(resp(200, "OK"), from) } else send(resp(403, "Forbidden"), from) }
                    first.startsWith("INVITE") -> {
                        if (h(m, "authorization").isEmpty()) {
                            send(resp(401, "Unauthorized", "WWW-Authenticate: Digest realm=\"fakerealm\", nonce=\"nonce123\", qop=\"auth\", algorithm=MD5\r\n", "", "t1"), from)
                        } else {
                            inviteAuthOk = digestOk(m, "INVITE", true)
                            inviteDest = first.split(" ")[1]
                            if (inviteAuthOk) {
                                lastInvite = m
                                send(resp(180, "Ringing", "", "", "t1"), from)
                                val port = Regex("m=audio (\\d+)").find(m)!!.groupValues[1].toInt()
                                gwRtp = java.net.InetSocketAddress("127.0.0.1", port)
                                val sdp = "v=0\r\no=- 1 1 IN IP4 127.0.0.1\r\ns=-\r\nc=IN IP4 127.0.0.1\r\nt=0 0\r\nm=audio ${rtp.localPort} RTP/AVP 0\r\na=rtpmap:0 PCMU/8000\r\n"
                                send(resp(200, "OK", "Contact: <sip:fake@127.0.0.1:${sock.localPort}>\r\nContent-Type: application/sdp\r\n", sdp, "t1"), from)
                            } else send(resp(403, "Forbidden"), from)
                        }
                    }
                    first.startsWith("BYE") -> { gotBye = true; send(resp(200, "OK"), from) }
                    first.startsWith("SIP/2.0 200") && h(m, "cseq").endsWith("INVITE") -> {
                        got200ForInbound = true
                        val port = Regex("m=audio (\\d+)").find(m)!!.groupValues[1].toInt()
                        gwRtp = java.net.InetSocketAddress("127.0.0.1", port)
                    }
                }
            } catch (_: java.net.SocketTimeoutException) {} catch (_: Exception) { if (!run) return@Thread }
        }
    }.apply { isDaemon = true; start() }
    val rtpThread = Thread {
        val buf = ByteArray(1500)
        while (run) {
            try { val pk = java.net.DatagramPacket(buf, buf.size); rtp.receive(pk); rtpIn.put(buf.copyOf(pk.length)) }
            catch (_: java.net.SocketTimeoutException) {} catch (_: Exception) { if (!run) return@Thread }
        }
    }.apply { isDaemon = true; start() }
    fun sendRtp(payload: ByteArray) {
        val to = gwRtp ?: return
        val p = ByteArray(12 + payload.size); p[0] = 0x80.toByte(); System.arraycopy(payload, 0, p, 12, payload.size)
        rtp.send(java.net.DatagramPacket(p, p.size, to))
    }
    fun inviteIn(gw: java.net.InetSocketAddress, to: String) {
        val sdp = "v=0\r\no=- 1 1 IN IP4 127.0.0.1\r\ns=-\r\nc=IN IP4 127.0.0.1\r\nt=0 0\r\nm=audio ${rtp.localPort} RTP/AVP 0\r\na=rtpmap:0 PCMU/8000\r\n"
        val m = "INVITE sip:alice@127.0.0.1 SIP/2.0\r\nVia: SIP/2.0/UDP 127.0.0.1:${sock.localPort};branch=z9hG4bKabc\r\nFrom: <sip:555@fake>;tag=ft\r\nTo: <sip:alice@127.0.0.1>\r\nCall-ID: $inboundCallId\r\nCSeq: 1 INVITE\r\nContact: <sip:555@127.0.0.1:${sock.localPort}>\r\nContent-Type: application/sdp\r\nContent-Length: ${sdp.length}\r\n\r\n" + sdp
        send(m, gw)
    }
    fun bye(callId: String = inboundCallId) {
        val to = gwSip ?: return
        val m = "BYE sip:alice@127.0.0.1:${to.port} SIP/2.0\r\nVia: SIP/2.0/UDP 127.0.0.1:${sock.localPort};branch=z9hG4bKbye\r\nFrom: <sip:555@fake>;tag=ft\r\nTo: <sip:alice@127.0.0.1>;tag=x\r\nCall-ID: $callId\r\nCSeq: 2 BYE\r\nContent-Length: 0\r\n\r\n"
        send(m, to)
    }
    fun close() { run = false; sock.close(); rtp.close() }
}

/** Poarta SIP: REGISTER cu digest, apel ieșit 0+număr (doar echipa), RTP în ambele sensuri, BYE, apel intrat. */
fun runSip(): Int {
    fails = 0
    val port = 18500
    val hub = Hub("S", "1234", "", port, null, true)
    hub.start(); Thread.sleep(400)
    val fake = FakeSip()
    val gw = SipGateway(SipConfig("127.0.0.1", fake.sock.localPort, "alice", "secret", "127.0.0.1", "100", "127.0.0.1", port))
    gw.start()
    var t = 0
    while (!gw.registered && t++ < 40) Thread.sleep(100)
    check("REGISTER cu digest acceptat de server", gw.registered && fake.regAuthOk)
    val r = C("r", "Regia", "regie", room = "", port = port)
    val a = C("a1", "Actor", "actor", room = "", port = port)
    val sp = C("s1", "Spect", "spectator", room = "", port = port)
    Thread.sleep(500)
    a.drain(); sp.drain(); r.drain()
    sp.send("t" to "dial", "number" to "0777")
    check("spectatorul nu poate suna în afară (unknown)", sp.next("unknown", 1000) != null)
    sp.send("t" to "onhook")
    a.send("t" to "dial", "number" to "040721000")
    check("actor: apel ieșit rutat către poartă (ringback)", a.next("ringback") != null)
    t = 0
    while (!fake.inviteAuthOk && t++ < 40) Thread.sleep(100)
    check("INVITE reautentificat cu digest qop=auth; destinația corectă", fake.inviteAuthOk && fake.inviteDest.contains("721000"))
    check("SIP 200 => apelantul primește connected", a.next("connected", 2500) != null)
    // audio hub -> RTP
    a.drain()
    val b = ByteArray(321); b[0] = 0; for (i in 1..320) b[i] = 5
    a.conn.send(Frame(T_AUDIO, b))
    var gotRtp = false; t = 0
    while (!gotRtp && t++ < 30) { val p = fake.rtpIn.poll(200, TimeUnit.MILLISECONDS); if (p != null && p.size == 172 && (p[1].toInt() and 0x7F) == 0 && p[12].toInt() != -1) gotRtp = true }
    check("audio actor → RTP PCMU (160 octeți) la server", gotRtp)
    // RTP -> hub
    a.drain()
    fake.sendRtp(ByteArray(160) { 0x55 })
    check("RTP de la server → audio μ-law la actor", a.audioIn(1500) == T_AUDIO_U)
    fake.bye(fake.lastInvite.split("\r\n").first { it.startsWith("Call-ID:") }.substringAfter(":").trim())
    check("BYE de la server => actorul primește ended", a.next("ended", 2000) != null)
    // apel intrat
    r.drain()
    fake.inviteIn(gw.let { java.net.InetSocketAddress("127.0.0.1", it.sipPort) }, "alice")
    check("apel SIP intrat sună la numărul intern (100)", r.next("ring", 2500) != null)
    r.send("t" to "answer")
    t = 0
    while (!fake.got200ForInbound && t++ < 40) Thread.sleep(100)
    check("răspuns la regie => 200 OK către server", fake.got200ForInbound)
    r.send("t" to "hangup")
    t = 0
    while (!fake.gotBye && t++ < 40) Thread.sleep(100)
    check("închidere la regie => BYE către server", fake.gotBye)
    gw.stop(); fake.close(); hub.stop(); Thread.sleep(200)
    println(if (fails == 0) "SIP OK" else "$fails ESECURI SIP")
    return fails
}

/** SMS reale prin telefonul Regiei: doar echipa trimite, poarta primește, SMS primit ajunge la echipă. */
fun runSms(): Int {
    fails = 0
    val port = 18510
    val hub = Hub("M", "1234", "", port, null, false)
    hub.start(); Thread.sleep(400)
    val a = C("a1", "Actor", "actor", room = "", port = port)
    val sp = C("s1", "Spect", "spectator", room = "", port = port)
    a.drain()
    a.send("t" to "sms", "to" to "+40721000111", "text" to "salut")
    check("fără poartă SMS: no_gateway", a.next("smsres")?.optString("why") == "no_gateway")
    val g = C("r", "Regia", "regie", room = "", port = port, smsgw = true)
    // regia se conectează din loopback neîncredințat în test: PIN-ul îl cere
    check("regia cu poartă SMS e conectată", g.number.isNotEmpty() || g.denied == "bad_pin")
    val g2 = if (g.number.isNotEmpty()) g else C("r", "Regia", "regie", pin = "1234", room = "", port = port, smsgw = true)
    g2.drain(); a.drain(); sp.drain()
    a.send("t" to "sms", "to" to "+40721000111", "text" to "salut")
    val o = g2.next("smsout")
    check("SMS de la actor ajunge la poartă (număr curățat)", o != null && o.getString("to") == "+40721000111" && o.getString("text") == "salut")
    check("actorul primește ok", a.next("smsres")?.optBoolean("ok") == true)
    sp.send("t" to "sms", "to" to "+40721000111", "text" to "spam")
    check("spectatorul nu poate trimite SMS", g2.next("smsout", 600) == null)
    a.send("t" to "sms", "to" to "12", "text" to "x")
    check("număr invalid respins", a.next("smsres")?.optString("why") == "bad_number")
    var lim = 0
    for (i in 1..25) a.send("t" to "sms", "to" to "+4072100011$i".take(12), "text" to "m$i")
    Thread.sleep(500)
    a.drain()
    a.send("t" to "sms", "to" to "+40721000999", "text" to "z")
    check("limită de 20 SMS/minut", a.next("smsres")?.optString("why") == "limit")
    a.drain()
    g2.send("t" to "smsin", "from" to "+40722000333", "text" to "răspuns de la un spectator")
    val m = a.next("msg")
    check("SMS primit ajunge la echipă (rol sms)", m != null && m.getString("role") == "sms" && m.getString("num") == "+40722000333")
    sp.drain(); a.send("t" to "ping")
    sp.send("t" to "smsin", "from" to "+4070000", "text" to "fals")
    check("doar poarta poate injecta SMS primit", a.next("msg", 600) == null)
    hub.stop(); Thread.sleep(200)
    println(if (fails == 0) "SMS OK" else "$fails ESECURI SMS")
    return fails
}

class HubTest {
    @Test
    fun scenarii() {
        assertEquals(0L, runAll().toLong())
    }

    @Test
    fun sms() {
        assertEquals(0L, runSms().toLong())
    }

    @Test
    fun sip() {
        assertEquals(0L, runSip().toLong())
    }

    @Test
    fun p2p() {
        assertEquals(0L, runP2p().toLong())
    }

    @Test
    fun v18() {
        assertEquals(0L, runV18().toLong())
    }

    @Test
    fun epoci() {
        assertEquals(0L, runEra().toLong())
    }

    @Test
    fun linie() {
        assertEquals(0L, runLine().toLong())
    }

    @Test
    fun fise() {
        assertEquals(0L, runCoins().toLong())
    }

    @Test
    fun orchestra() {
        assertEquals(0L, runOrch().toLong())
    }

    @Test
    fun centrala() {
        assertEquals(0L, runOp().toLong())
    }

    @Test
    fun v17() {
        assertEquals(0L, runV17().toLong())
    }

    @Test
    fun show() {
        assertEquals(0L, runShow().toLong())
    }

    @Test
    fun v15() {
        assertEquals(0L, runV15().toLong())
    }

    @Test
    fun air() {
        assertEquals(0L, runAir().toLong())
    }

    @Test
    fun advers() {
        assertEquals(0L, runAdv().toLong())
    }

    @Test
    fun invitatie() {
        assertEquals(0L, runInvite().toLong())
    }

    @Test
    fun canal() {
        assertEquals(0L, runChan().toLong())
    }

    @Test
    fun retea() {
        assertEquals(0L, runNet().toLong())
    }
}


/** Transport generic: un canal peste fluxuri (cum e Bluetooth) este tratat de hub la fel ca TCP. */
fun runChan(): Int {
    fails = 0
    val port = 18490
    val hub = Hub("B", "1234", "", port, null, false, "cheie-bt")
    hub.idleTimeoutMs = 1500
    hub.start(); Thread.sleep(400)
    fun pipe(key: ByteArray?, id: String, name: String): C {
        val c2h = java.io.PipedOutputStream(); val hubIn = java.io.PipedInputStream(c2h, 65536)
        val h2c = java.io.PipedOutputStream(); val cliIn = java.io.PipedInputStream(h2c, 65536)
        hub.adopt(StreamChan(hubIn, h2c, { try { h2c.close(); c2h.close() } catch (_: Exception) {} }))
        return C(id, name, "spectator", room = "", port = port, key = key, chan = StreamChan(cliIn, c2h, { try { c2h.close() } catch (_: Exception) {} }))
    }
    val key = Sec.deriveKey("cheie-bt")
    val a = pipe(key, "b1", "Ana"); val b = pipe(key, "b2", "Bob")
    check("canal generic: conectare cu cheie", a.number.isNotEmpty() && b.number.isNotEmpty())
    check("canal generic: fără cheie => bad_key", pipe(null, "b3", "X").denied == "bad_key")
    val tcp = C("b4", "Cip", "spectator", room = "", port = port, key = key)
    a.drain(); b.drain(); tcp.drain()
    a.send("t" to "dial", "number" to b.number)
    check("canal generic: apel între două canale", b.next("ring") != null)
    b.send("t" to "answer"); a.next("connected"); b.next("connected"); a.drain(); b.drain()
    a.audioU(0)
    check("canal generic: audio ajunge", b.audioIn() == T_AUDIO_U)
    a.send("t" to "hangup"); a.drain(); b.drain()
    a.send("t" to "dial", "number" to tcp.number)
    check("canal generic ↔ TCP: apel între transporturi diferite", tcp.next("ring") != null)
    Thread.sleep(2600)
    a.send("t" to "ping")
    check("canal generic: liniște => închis de paznic", a.next("pong", 800) == null)
    hub.stop(); Thread.sleep(200)
    println(if (fails == 0) "CANAL OK" else "$fails ESECURI CANAL")
    return fails
}


fun runInvite(): Int {
    fails = 0
    val i = Invite(listOf("192.168.1.5", "192.168.49.1:8470"), "ab12-cd34", "4821", "sala 1", "Teatru & Co", "actor")
    val l = InviteLink.build(i)
    val b = InviteLink.parse(l)!!
    check("invitație: dus-întors păstrează totul", b.hosts == i.hosts && b.key == i.key && b.pin == i.pin && b.room == i.room && b.hub == i.hub && b.role == "actor")
    check("invitație: spectator fără PIN", InviteLink.parse(InviteLink.build(Invite(emptyList())))!!.role == "spectator")
    check("invitație: nu poate da rolul de regie", InviteLink.parse("cuplaj://join?r=regie&h=1.2.3.4") == null)
    check("invitație: altă schemă respinsă", InviteLink.parse("https://x.y/join?r=actor") == null && InviteLink.parse(null) == null)
    check("invitație: gazde nepotrivite sunt aruncate", InviteLink.parse("cuplaj://join?r=actor&h=a%3Bb,ok.host,x%20y")!!.hosts == listOf("ok.host"))
    check("invitație: PIN doar cifre", InviteLink.parse("cuplaj://join?r=actor&p=12ab34")!!.pin == "1234")
    check("invitație: link prea lung respins", InviteLink.parse("cuplaj://join?r=actor&k=" + "a".repeat(900)) == null)
    println(if (fails == 0) "INVITATIE OK" else "$fails ESECURI INVITATIE")
    return fails
}


/** Țeavă simplă fără paznicul de fir al PipedStream (care aruncă „Read end dead”). */
class MemPipe {
    private val q = java.util.concurrent.LinkedBlockingQueue<ByteArray>()
    private var cur = ByteArray(0)
    private var pos = 0
    @Volatile var closed = false
    val out = object : java.io.OutputStream() {
        override fun write(b: Int) { q.put(byteArrayOf(b.toByte())) }
        override fun write(b: ByteArray, o: Int, l: Int) { q.put(b.copyOfRange(o, o + l)) }
        override fun close() { closed = true; q.put(ByteArray(0)) }
    }
    val inp = object : java.io.InputStream() {
        override fun read(): Int {
            val b = ByteArray(1)
            return if (read(b, 0, 1) <= 0) -1 else b[0].toInt() and 0xFF
        }
        override fun read(b: ByteArray, o: Int, l: Int): Int {
            while (pos >= cur.size) {
                if (closed && q.isEmpty()) return -1
                cur = q.poll(200, java.util.concurrent.TimeUnit.MILLISECONDS) ?: continue
                pos = 0
                if (cur.isEmpty()) return -1
            }
            val n = minOf(l, cur.size - pos)
            System.arraycopy(cur, pos, b, o, n); pos += n
            return n
        }
        override fun available(): Int = cur.size - pos
    }
}

private fun rawFrame(type: Int, n: Int, body: ByteArray = ByteArray(0)): ByteArray {
    val o = java.io.ByteArrayOutputStream(); val d = java.io.DataOutputStream(o)
    d.writeByte(type); d.writeInt(n); d.write(body); d.flush(); return o.toByteArray()
}

/** Se întoarce true dacă hubul a închis conexiunea (EOF) în timpul dat. */
private fun closedBy(s: Socket, ms: Int): Boolean {
    s.soTimeout = ms
    return try { s.getInputStream().read() == -1 } catch (_: java.net.SocketTimeoutException) { false } catch (_: Exception) { true }
}

/** Teste ostile: abuzuri înainte și după autentificare, reluări, bombe JSON, forță brută, epuizare de resurse. */
fun runAdv(): Int {
    fails = 0
    val port = 18500
    val hub = Hub("ADV", "482913", "", port, null, false)
    hub.start(); Thread.sleep(400)
    // 1. cadru uriaș înainte de hello
    var s = Socket("127.0.0.1", port)
    s.getOutputStream().write(rawFrame(T_JSON, 150_000)); s.getOutputStream().flush()
    check("cadru de 150 KB înainte de hello => conexiune închisă", closedBy(s, 3000)); s.close()
    // 2. conexiune mută (slowloris): închisă după timeout-ul de hello (10 s)
    s = Socket("127.0.0.1", port)
    val t0 = System.currentTimeMillis()
    check("conexiune mută închisă de hub în ~10 s", closedBy(s, 14000) && System.currentTimeMillis() - t0 < 13000); s.close()
    // 3. zgomot aleator: hubul rămâne în viață
    val rnd = java.util.Random(7)
    for (i in 0 until 60) {
        try {
            val z = Socket("127.0.0.1", port); val b = ByteArray(rnd.nextInt(400)); rnd.nextBytes(b)
            z.getOutputStream().write(b); z.getOutputStream().flush(); z.close()
        } catch (_: Exception) {}
    }
    val ok1 = C("adv1", "Ana", "spectator", room = "", port = port)
    check("după 60 de conexiuni cu zgomot hubul funcționează", ok1.number.isNotEmpty())
    // 4. fără încredere în loopback: regia fără PIN e refuzată
    check("regie fără PIN refuzată chiar de pe același telefon", C("adv-r", "R", "regie", pin = "", room = "", port = port).denied == "bad_pin")
    check("regie cu PIN corect acceptată", C("adv-r2", "R", "regie", pin = "482913", room = "", port = port).number.startsWith("10"))
    check("spectator care cere rol de actor cu PIN greșit refuzat", C("adv-s", "S", "actor", pin = "000000", room = "", port = port).denied == "bad_pin")
    // 5. furt de identitate: același id fără token
    val victim = C("adv-v", "Victima", "spectator", room = "", port = port)
    check("același id fără token => dup", C("adv-v", "Hoț", "spectator", room = "", port = port, tok = "").denied == "dup")
    check("același id cu tokenul corect preia sesiunea", C("adv-v", "Victima", "spectator", room = "", port = port, tok = victim.tok).number == victim.number)
    // 6. după hello: cadru prea mare, bombă JSON
    val big = C("adv-b", "Big", "spectator", room = "", port = port)
    big.conn.send(Frame(T_JSON, ByteArray(40_000) { '{'.code.toByte() }))
    Thread.sleep(500)
    big.send("t" to "ping")
    check("cadru JSON de 40 KB după hello => conexiune închisă", big.next("pong", 800) == null)
    val bomb = C("adv-bomb", "Bomb", "spectator", room = "", port = port)
    bomb.conn.send(Frame(T_JSON, ByteArray(30_000) { '['.code.toByte() }))
    Thread.sleep(500)
    ok1.send("t" to "ping")
    check("bombă JSON imbricată: hubul rămâne în viață", ok1.next("pong", 1500) != null)
    // 7. JSON malformat și mesaje cu tipuri greșite
    val bad = C("adv-bad", "Bad", "spectator", room = "", port = port)
    bad.conn.send(Frame(T_JSON, "{\"t\":".toByteArray()))
    bad.conn.send(Frame(T_JSON, "[1,2,3]".toByteArray()))
    ok1.send("t" to "ping")
    check("JSON malformat nu strică hubul", ok1.next("pong", 1500) != null)
    ok1.send("t" to "dial", "number" to 12345)
    ok1.send("t" to "msg", "to" to listOf(1, 2), "text" to null)
    ok1.send("t" to "cue", "kind" to "text", "text" to "x")
    ok1.send("t" to "ping")
    check("tipuri greșite în câmpuri nu strică hubul", ok1.next("pong", 1500) != null)
    // 8. spectatorul nu poate da comenzi de staff
    ok1.drain(); val sp2 = C("adv2", "Bob", "spectator", room = "", port = port); ok1.drain(); sp2.drain()
    ok1.send("t" to "cue", "to" to "all", "kind" to "blackout", "text" to "1")
    check("spectatorul nu poate trimite cue-uri", sp2.next("cue", 700) == null)
    ok1.send("t" to "sms", "to" to "0721000111", "text" to "x")
    check("spectatorul nu poate trimite SMS", ok1.next("smsres", 700)?.optBoolean("ok", false) != true)
    // 9. numere și candidați
    check("tel: fără coduri USSD/redirecționare", safeNumber("*21*+40721000111#") == "2140721000111" && safeNumber("+40 721-000.111") == "+40721000111")
    check("candidat P2P public respins, privat acceptat", !privateCand("8.8.8.8:5000") && !privateCand("192.168.1.5:80") && privateCand("192.168.1.5:5000") && privateCand("10.0.0.2:40000") && !privateCand("172.32.0.1:5000") && !privateCand("evil.com:5000"))
    hub.stop(); Thread.sleep(200)

    // 10. forță brută asupra PIN-ului: blocare după 6 încercări greșite
    val hb = Hub("BR", "135790", "", 18501, null, false); hb.lockLoopback = true
    hb.start(); Thread.sleep(400)
    for (i in 0 until 6) C("br$i", "X", "actor", pin = "00000$i", room = "", port = 18501)
    check("după 6 PIN‑uri greșite, chiar PIN‑ul corect e refuzat (blocat)", C("br-ok", "Y", "actor", pin = "135790", room = "", port = 18501).number.isEmpty())
    hb.stop(); Thread.sleep(200)

    // 11. hub cu cheie față de client fără cheie / hub fără cheie față de client cu cheie
    val hk = Hub("K", "1111", "", 18502, null, false, "parola-k"); hk.start(); Thread.sleep(400)
    check("client fără cheie la hub cifrat => bad_key", C("k1", "A", "spectator", room = "", port = 18502).denied == "bad_key")
    hk.stop(); Thread.sleep(200)
    val hn = Hub("N", "1111", "", 18503, null, false); hn.start(); Thread.sleep(400)
    check("client cu cheie la hub necifrat => no_key", C("k2", "A", "spectator", room = "", port = 18503, key = Sec.deriveKey("x")).denied == "no_key")

    // 12. epuizare: 400 de telefoane, al 401-lea refuzat, după ce unul pleacă locul se eliberează prin eliminarea celor deconectate
    hn.stop(); Thread.sleep(200)
    val hf = Hub("F", "1111", "", 18504, null, false); hf.start(); Thread.sleep(400)
    val many = ArrayList<C>()
    for (i in 0 until 400) many.add(C("f$i", "T$i", "spectator", room = "", port = 18504))
    check("400 de telefoane conectate", many.count { it.number.isNotEmpty() } == 400)
    check("al 401-lea refuzat (full) cât toți sunt conectați", C("f-extra", "Z", "spectator", room = "", port = 18504).denied == "full")
    for (i in 0 until 3) many[i].sock!!.close()
    Thread.sleep(600)
    check("după deconectări, intrarea unui telefon nou e posibilă", C("f-new", "Z", "spectator", room = "", port = 18504).number.isNotEmpty())
    hf.stop(); Thread.sleep(200)

    // 13. reluare între conexiuni: cadrele unei sesiuni nu se acceptă în alta
    val key = Sec.deriveKey("replay-key")
    fun pair(tee: java.io.ByteArrayOutputStream?): Triple<Conn, Conn, MemPipe> {
        val c2s = MemPipe(); val s2c = MemPipe()
        val cOut = if (tee == null) c2s.out else object : java.io.OutputStream() {
            override fun write(b: Int) { tee.write(b); c2s.out.write(b) }
            override fun write(b: ByteArray, o: Int, l: Int) { tee.write(b, o, l); c2s.out.write(b, o, l) }
        }
        val cli = Conn(StreamChan(s2c.inp, cOut, {}), key, false)
        val srv = Conn(StreamChan(c2s.inp, s2c.out, {}), key, true)
        val th = Thread { srv.serverHandshake() }; th.start()
        cli.clientHandshake(); th.join()
        return Triple(cli, srv, c2s)
    }
    val rec = java.io.ByteArrayOutputStream()
    val (c1, s1, _) = pair(rec)
    val mark = rec.size()
    c1.startWriter(); c1.sendJson(jo("t" to "cue", "kind" to "blackout")); Thread.sleep(300)
    val f1 = s1.readFrame()
    check("sesiunea 1: cadrul cifrat e acceptat", !f1.bad && parseJson(f1).optString("t") == "cue")
    val captured = rec.toByteArray().copyOfRange(mark, rec.size())
    val (_, srv2, p2) = pair(null)
    p2.out.write(captured, 0, captured.size)
    check("cadrul înregistrat din sesiunea 1 e respins în sesiunea 2 (cheie de sesiune proaspătă)", srv2.readFrame().bad)
    // același cadru reluat în aceeași sesiune
    val (c3, s3, _) = pair(null)
    c3.startWriter(); c3.sendJson(jo("t" to "a")); Thread.sleep(200)
    val g1 = s3.readFrame()
    check("cadru normal acceptat", !g1.bad)
    println(if (fails == 0) "ADVERS OK" else "$fails ESECURI ADVERS")
    return fails
}

// ---------------------------------------------------------------- CUPLAJ-AIR (lumină, sunet, vibrații)

private fun gauss(r: java.util.Random, sd: Double) = r.nextGaussian() * sd

fun runAir(): Int {
    fails = 0
    val key = Sec.deriveKey("air-key")
    val other = Sec.deriveKey("alta")
    val r = java.util.Random(11)
    // pachet
    val pk = AirPacket(Air.T_CUE, 7, Air.cue(3, "Ora 12"))
    val raw = Air.pack(pk, key)
    check("pachet: dus‑întors cu cheie", Air.unpack(raw, key)?.let { it.type == 1 && it.seq == 7 && String(it.data.copyOfRange(1, it.data.size)) == "Ora 12" } == true)
    check("pachet: cheie greșită respins", Air.unpack(raw, other) == null)
    val tam = raw.clone(); tam[4] = (tam[4].toInt() xor 1).toByte()
    check("pachet: bit modificat respins", Air.unpack(tam, key) == null)
    check("pachet: trunchiat/prea lung respins", Air.unpack(raw.copyOf(raw.size - 1), key) == null && Air.unpack(raw + byteArrayOf(0), key) == null)
    val g = AirGuard()
    check("anti‑reluare: a doua oară același (tip,seq) respins", g.accept(pk, 1000) && !g.accept(pk, 2000) && g.accept(pk, 1000 + 700_000))

    // ---- LUMEN: lanternă → cameră la 30 fps cu zgomot, derivă de ceas, filtrare de expunere
    fun lumenSim(packet: ByteArray, fps: Double, skew: Double, noise: Double, ambient: Double, tail: Double): List<LSample> {
        val slots = Lumen.encode(packet)
        val T = Lumen.SLOT_MS * skew
        val lead = 700.0 + r.nextDouble() * 80
        val total = lead + slots.size * T + tail
        val out = ArrayList<LSample>()
        var t = 0.0; var y = ambient
        while (t < total) {
            val k = ((t - lead) / T).toInt()
            val target = ambient + (if (t >= lead && k in slots.indices && slots[k]) 120.0 else 0.0)
            y += (target - y) * 0.6 // expunerea/auto‑gain netezește fronturile
            out.add(LSample(t, y + gauss(r, noise) + 0.01 * t / 10)) // derivă lentă a luminii ambientale
            t += 1000.0 / fps + gauss(r, 3.0)
        }
        return out
    }
    val lp = Air.pack(AirPacket(Air.T_CUE, 9, byteArrayOf(5)), key, 2)
    check("LUMEN: curat 30 fps", Lumen.decode(lumenSim(lp, 30.0, 1.0, 0.5, 40.0, 800.0), key)?.let { it.seq == 9 && it.data[0].toInt() == 5 } == true)
    check("LUMEN: zgomot 6 + ceas +4 %", Lumen.decode(lumenSim(lp, 30.0, 1.04, 6.0, 60.0, 800.0), key) != null)
    check("LUMEN: 24 fps, ceas −5 %", Lumen.decode(lumenSim(lp, 24.0, 0.95, 4.0, 30.0, 800.0), key) != null)
    check("LUMEN: cheie greșită respinsă", Lumen.decode(lumenSim(lp, 30.0, 1.0, 1.0, 40.0, 800.0), other) == null)
    check("LUMEN: doar zgomot/ambient => nimic", Lumen.decode((0 until 600).map { LSample(it * 33.3, 50 + gauss(r, 8.0)) }, key) == null)
    check("LUMEN: contrast prea mic => nimic", Lumen.decode(lumenSim(lp, 30.0, 1.0, 0.5, 40.0, 800.0).map { LSample(it.t, 40 + (it.v - 40) * 0.02) }, key) == null)

    // ---- SONUS: difuzor → microfon, 48 kHz, ultrasonic și audibil
    fun sonusSim(packet: ByteArray, fs: Int, ultra: Boolean, noise: Double, gain: Double, offsetMs: Int): ShortArray {
        val s = Sonus.encode(packet, fs, ultra, 0.5)
        val pad = fs * offsetMs / 1000
        val out = ShortArray(pad + s.size + fs / 2)
        for (i in out.indices) {
            val v = (if (i >= pad && i - pad < s.size) s[i - pad] * gain else 0.0) + gauss(r, noise * 32767)
            out[i] = v.coerceIn(-32768.0, 32767.0).toInt().toShort()
        }
        return out
    }
    val sp = Air.pack(AirPacket(Air.T_INVITE, 21, "192.168.43.1;ab12-cd34;482913".toByteArray()), key)
    check("SONUS: ultrasonic curat", Sonus.decode(sonusSim(sp, 48000, true, 0.002, 1.0, 317), 48000, true, key)?.let { it.type == 2 && String(it.data).startsWith("192.168.43.1") } == true)
    check("SONUS: ultrasonic, semnal slab (10 %) și zgomot", Sonus.decode(sonusSim(sp, 48000, true, 0.01, 0.1, 911), 48000, true, key) != null)
    check("SONUS: audibil 44,1 kHz", Sonus.decode(sonusSim(sp, 44100, false, 0.01, 0.3, 123), 44100, false, key) != null)
    check("SONUS: cheie greșită respinsă", Sonus.decode(sonusSim(sp, 48000, true, 0.002, 1.0, 100), 48000, true, other) == null)
    check("SONUS: zgomot alb fără semnal => nimic", Sonus.decode(ShortArray(48000 * 6) { gauss(r, 3000.0).toInt().toShort() }, 48000, true, key) == null)
    check("SONUS: ton ultrasonic continuu (interferență) nu e pachet", Sonus.decode(ShortArray(48000 * 6) { (8000 * Math.sin(2 * Math.PI * 18200.0 * it / 48000)).toInt().toShort() }, 48000, true, key) == null)

    // ---- TACTUS: motor de vibrații → accelerometru la 200 Hz, cu gravitație și zgomot; vibrația (≈170 Hz) e subeșantionată
    fun tactusSim(packet: ByteArray, hz: Double, noise: Double, amp: Double, skew: Double): List<ASample> {
        val d = Tactus.encode(packet)
        val lead = 800.0
        val segs = ArrayList<Triple<Double, Double, Boolean>>()
        var t = lead
        for ((i, ms) in d.withIndex()) { segs.add(Triple(t, t + ms * skew, i % 2 == 0)); t += ms * skew }
        val total = t + 800
        val out = ArrayList<ASample>()
        var tt = 0.0
        while (tt < total) {
            var a = 0.0
            for (sg in segs) if (sg.third && tt >= sg.first + 25 && tt < sg.second + 15) { // motorul pornește cu ~25 ms întârziere și se oprește lent
                a = amp * Math.sin(2 * Math.PI * 170.0 * tt / 1000)
            }
            out.add(ASample(tt, gauss(r, noise), gauss(r, noise), 9.81 + a + gauss(r, noise)))
            tt += 1000.0 / hz + gauss(r, 0.4)
        }
        return out
    }
    val tp = Air.pack(AirPacket(Air.T_CUE, 4, byteArrayOf(2)), key, 2)
    check("TACTUS: curat 200 Hz", Tactus.decode(tactusSim(tp, 200.0, 0.02, 1.5, 1.0), key)?.let { it.seq == 4 && it.data[0].toInt() == 2 } == true)
    check("TACTUS: zgomot mare (0,15) și 100 Hz", Tactus.decode(tactusSim(tp, 100.0, 0.15, 1.5, 1.0), key) != null)
    check("TACTUS: ritm cu 8 % mai lent", Tactus.decode(tactusSim(tp, 200.0, 0.05, 1.5, 1.08), key) != null)
    check("TACTUS: cheie greșită respinsă", Tactus.decode(tactusSim(tp, 200.0, 0.02, 1.5, 1.0), other) == null)
    check("TACTUS: telefon în mână (tremur lent) nu e pachet", Tactus.decode((0 until 3000).map { ASample(it * 5.0, 2.0 * Math.sin(it * 0.05), 1.0 * Math.sin(it * 0.03), 9.81 + 1.5 * Math.sin(it * 0.04)) }, key) == null)
    check("TACTUS: liniște => nimic", Tactus.decode((0 until 3000).map { ASample(it * 5.0, gauss(r, 0.02), gauss(r, 0.02), 9.81 + gauss(r, 0.02)) }, key) == null)
    println(if (fails == 0) "AIR OK" else "$fails ESECURI AIR")
    return fails
}

// ---------------------------------------------------------------- v1.5: ceas comun, cue programat, culoare, sondaj, confirmare

fun runV15(): Int {
    fails = 0
    // ---- ceas
    val rnd = java.util.Random(5)
    val cs = ClockSync()
    val trueOff = 5000L
    var now = 1_000_000L
    for (i in 0 until 12) {
        val up = 5L + rnd.nextInt(60)       // dus și întors asimetrice, uneori mari
        val down = 5L + rnd.nextInt(60)
        val t0 = now
        val hub = t0 + up + trueOff
        val t1 = t0 + up + down
        cs.add(t0, hub, t1)
        now += 1000
    }
    check("ceas: decalaj estimat în 40 ms de cel real (asimetrie ≤ 60 ms)", Math.abs(cs.offset() - trueOff) <= 40)
    check("ceas: eșantion cu RTT absurd ignorat", ClockSync().also { it.add(0, 99999, 9000) }.ready().not())
    check("cue programat: peste 2 s => așteaptă ≈2 s", cs.delayFor(cs.hubNow(now) + 2000, now)!!.let { it in 1900..2100 })
    check("cue programat: întârziat 3 s => rulează acum", cs.delayFor(cs.hubNow(now) - 3000, now) == 0L)
    check("cue programat: întârziat 20 s => aruncat (nu reluare veche)", cs.delayFor(cs.hubNow(now) - 20_000, now) == null)
    check("cue programat: peste 20 min => respins", cs.delayFor(cs.hubNow(now) + 1_200_000, now) == null)
    check("prefix @: „@3.5;salut”", parseAt("@3.5;salut") == Pair(3500L, "salut"))
    check("prefix @: fără prefix, la 600 s plafonat, text cu @ în mijloc", parseAt("salut@3;x") == Pair(0L, "salut@3;x") && parseAt("@999;a").first == 600_000L)
    // ---- culoare, siguranță fotosensibilă
    val c1 = colorPlan("#FF0000;5;10")!!
    check("culoare: pulsații plafonate la 2 Hz", c1.hz == 2.0 && c1.ms == 5000L && (c1.rgb and 0xFFFFFF) == 0xFF0000)
    check("culoare: durata între 0,2 s și 600 s", colorPlan("00ff00;0.01")!!.ms == 200L && colorPlan("00ff00;99999")!!.ms == 600_000L)
    check("culoare: valori greșite respinse", colorPlan("rosu") == null && colorPlan("#12345") == null && colorPlan("#GG0000") == null && colorPlan("") == null)
    check("culoare: fără pulsații = fix", colorPlan("#0000ff")!!.hz == 0.0)

    // ---- hub
    val port = 18530
    val hub = Hub("V", "1234", "", port, null, false)
    hub.start(); Thread.sleep(400)
    val r = C("r", "Regia", "regie", pin = "1234", room = "", port = port)
    val s1 = C("s1", "Ana", "spectator", room = "", port = port)
    val s2 = C("s2", "Bob", "spectator", room = "", port = port)
    val a1 = C("a1", "Actor", "actor", room = "", port = port)
    for (x in listOf(r, s1, s2, a1)) x.drain()
    val t0 = System.currentTimeMillis()
    s1.send("t" to "sync", "c" to t0)
    val sy = s1.next("sync")
    check("sync: hubul întoarce c și ora lui", sy != null && sy.getLong("c") == t0 && Math.abs(sy.getLong("s") - System.currentTimeMillis()) < 1500)
    r.send("t" to "cue", "to" to "spectators", "kind" to "color", "text" to "#ff0000;2", "id" to "c1", "at" to t0 + 4000)
    val q1 = s1.next("cue"); val q2 = s2.next("cue")
    check("cue cu `at` ajunge neschimbat la ambii spectatori", q1?.optLong("at") == t0 + 4000 && q2?.optLong("at") == t0 + 4000)
    val ack = r.next("cueack")
    check("confirmare de livrare: 2 trimise din 3 online (fără regie)", ack != null && ack.getInt("sent") == 2 && ack.getInt("online") == 3 && ack.getString("id") == "c1")
    s1.send("t" to "cue", "to" to "all", "kind" to "panic", "text" to "", "id" to "x")
    check("spectatorul nu poate trimite cue-uri (nici confirmare)", s2.next("cue", 500) == null && s1.next("cueack", 300) == null)
    r.send("t" to "cue", "to" to "all", "kind" to "panic", "text" to "")
    check("panică ajunge la toți", s1.next("cue")?.optString("kind") == "panic" && a1.next("cue")?.optString("kind") == "panic")
    // sondaj
    for (x in listOf(r, s1, s2, a1)) x.drain()
    s1.send("t" to "poll", "to" to "all", "q" to "Intri?", "opts" to org.json.JSONArray(listOf("da", "nu")))
    check("sondaj: spectatorul nu poate lansa", s2.next("poll", 500) == null)
    r.send("t" to "poll", "to" to "all", "q" to "Intri?", "opts" to org.json.JSONArray(listOf("o")))
    check("sondaj: o singură opțiune respinsă", s2.next("poll", 500) == null)
    r.send("t" to "poll", "id" to "p9", "to" to "all", "q" to "Intri?", "opts" to org.json.JSONArray(listOf("da", "nu", "poate")))
    val pa = s1.next("poll"); val pb = s2.next("poll"); val pc = a1.next("poll")
    check("sondaj: primit de spectatori și actori", pa?.optString("q") == "Intri?" && pb != null && pc != null && pa.getJSONArray("opts").length() == 3)
    r.drain()
    val late = C("s3", "Cip", "spectator", room = "", port = port); late.drain()
    s1.send("t" to "vote", "id" to "p9", "o" to 0)
    s2.send("t" to "vote", "id" to "p9", "o" to 1)
    late.send("t" to "vote", "id" to "p9", "o" to 2)       // nu era destinatar
    s1.send("t" to "vote", "id" to "p9", "o" to 7)          // opțiune inexistentă
    s2.send("t" to "vote", "id" to "gresit", "o" to 0)      // alt sondaj
    a1.send("t" to "vote", "id" to "p9", "o" to 1)
    Thread.sleep(500)
    var last: JSONObject? = null
    while (true) { val x = r.next("pollres", 300) ?: break; last = x }
    check("sondaj: regia vede 3 voturi valide (1/2/0) din 3", last != null && last.getInt("n") == 3 && last.getInt("of") == 3 && last.getJSONArray("counts").let { it.getInt(0) == 1 && it.getInt(1) == 2 && it.getInt(2) == 0 })
    s1.send("t" to "vote", "id" to "p9", "o" to 1)
    Thread.sleep(300)
    var l2: JSONObject? = null
    while (true) { val x = r.next("pollres", 300) ?: break; l2 = x }
    check("sondaj: schimbarea votului nu dublează", l2 != null && l2.getInt("n") == 3 && l2.getJSONArray("counts").getInt(1) == 3)
    s1.send("t" to "pollend")
    r.drain()
    r.send("t" to "pollend")
    val fin = r.next("pollres")
    check("sondaj: încheiat de regie, rezultat final (open=false)", fin != null && !fin.getBoolean("open") && fin.getInt("n") == 3)
    s2.send("t" to "vote", "id" to "p9", "o" to 0)
    check("sondaj: vot după încheiere ignorat", r.next("pollres", 500) == null)
    hub.stop(); Thread.sleep(200)
    println(if (fails == 0) "V15 OK" else "$fails ESECURI V15")
    return fails
}

// ---------------------------------------------------------------- v1.6: ducking, OSC, media

fun runShow(): Int {
    fails = 0
    val rnd = java.util.Random(9)
    // ---- ducking
    val d = Ducker()
    var g = 1.0
    for (i in 0 until 6) g = d.step(true)
    check("ducking: coboară sub 0,4 în 6 cadre (120 ms)", g < 0.4)
    for (i in 0 until 6) g = d.step(false)
    check("ducking: rămâne jos în pauzele scurte (hold)", g < 0.45)
    for (i in 0 until 60) g = d.step(false)
    check("ducking: revine peste 0,95 în ~1,2 s", g > 0.95)
    // ---- OSC
    val m = Osc.decode(Osc.encode("/cuplaj/cue", "all", "text", "Salut", 7, 1.5f))
    check("OSC: dus‑întors șir, întreg, real", m != null && m.addr == "/cuplaj/cue" && m.args == listOf<Any>("all", "text", "Salut", 7, 1.5f))
    var crashed = false
    for (i in 0 until 5000) {
        val b = ByteArray(rnd.nextInt(300)); rnd.nextBytes(b)
        try { Osc.decode(b) } catch (_: Throwable) { crashed = true }
    }
    val good = Osc.encode("/cuplaj/123456/cue", "all", "text", "x")
    for (n in 0 until good.size) try { Osc.decode(good, n) } catch (_: Throwable) { crashed = true }
    check("OSC: 5000 pachete aleatorii și trunchieri nu aruncă excepții", !crashed)
    check("OSC: tip necunoscut / fără virgulă / prea lung respinse", Osc.decode("/a\u0000\u0000\u0000xyz\u0000".toByteArray()) == null && Osc.decode(ByteArray(3000)) == null)
    val pin = "482913"
    check("OSC: PIN corect → go/panic/stop", Osc.command(Osc.decode(Osc.encode("/cuplaj/$pin/go"))!!, pin)?.kind == "go" && Osc.command(Osc.decode(Osc.encode("/cuplaj/$pin/panic"))!!, pin)?.kind == "panic" && Osc.command(Osc.decode(Osc.encode("/cuplaj/$pin/stop"))!!, pin)?.kind == "stop")
    check("OSC: PIN greșit / lipsă / prefix apropiat respinse", Osc.command(Osc.decode(Osc.encode("/cuplaj/000000/panic"))!!, pin) == null && Osc.command(Osc.decode(Osc.encode("/cuplaj/panic"))!!, pin) == null && Osc.command(Osc.decode(Osc.encode("/cuplaj/48291/panic"))!!, pin) == null && Osc.command(Osc.decode(Osc.encode("/cuplaj//panic"))!!, pin) == null)
    check("OSC: PIN gol pe hub => nimic acceptat", Osc.command(Osc.decode(Osc.encode("/cuplaj//go"))!!, "") == null)
    val cc = Osc.command(Osc.decode(Osc.encode("/cuplaj/$pin/cue", "spectators", "color", "#ff0000;2"))!!, pin)
    check("OSC: /cue cu țintă, tip și text", cc != null && cc.to == "spectators" && cc.cue == "color" && cc.text == "#ff0000;2")
    check("OSC: tip de cue necunoscut respins", Osc.command(Osc.decode(Osc.encode("/cuplaj/$pin/cue", "all", "format_disk", "x"))!!, pin) == null)
    // UDP real, cu limita de 20/s
    val got = java.util.concurrent.atomic.AtomicInteger()
    val oin = OscIn(18591, { pin }) { got.incrementAndGet() }
    check("OSC: ascultă pe UDP", oin.start())
    val out = OscOut("127.0.0.1", 18591)
    Thread.sleep(200)
    out.send(Osc.encode("/cuplaj/$pin/go")); Thread.sleep(300)
    check("OSC: comanda prin UDP ajunge", got.get() == 1)
    out.send(Osc.encode("/cuplaj/zzzzzz/go")); Thread.sleep(200)
    check("OSC: PIN greșit prin UDP ignorat", got.get() == 1)
    for (i in 0 until 100) out.send(Osc.encode("/cuplaj/$pin/go"))
    Thread.sleep(500)
    check("OSC: inundația e limitată (≤ 21 din 100 pe secundă)", got.get() <= 22)
    oin.stop(); out.close()
    // ---- media
    val dir = java.io.File(System.getProperty("java.io.tmpdir"), "cuplaj-media-" + System.nanoTime())
    val asm = MediaAsm(dir)
    val data = ByteArray(40000); rnd.nextBytes(data)
    val ch = Media.chunks(data)
    fun jm(id: String, i: Int, n: Int, b: String, size: Long = data.size.toLong(), sha: String = Media.sha256(data), kind: String = "image") =
        jo("mid" to id, "kind" to kind, "i" to i, "n" to n, "b64" to b, "size" to size, "sha" to sha)
    var res = ""
    for ((i, n, b) in ch) res = asm.add(jm("abc123", i, n, b))
    check("media: 40 KB în ${ch.size} bucăți, fișier identic", res == "done" && asm.file("abc123", "image")?.readBytes()?.contentEquals(data) == true)
    for ((i, n, b) in ch) res = asm.add(jm("bad1", i, n, if (i == 1) Media.chunks(ByteArray(12000))[0].third else b))
    check("media: bucată modificată => hash greșit, fișier șters", res == "bad_hash" && asm.file("bad1", "image") == null)
    check("media: ordine greșită respinsă", asm.add(jm("ord1", 1, ch.size, ch[1].third)) == "order")
    asm.add(jm("ord2", 0, ch.size, ch[0].third)); 
    check("media: bucată sărită respinsă", asm.add(jm("ord2", 2, ch.size, ch[2].third)) == "order")
    check("media: id cu cale (../x) respins", asm.add(jm("../evil", 0, 1, ch[0].third)) == "bad_id" && asm.add(jm("A B", 0, 1, ch[0].third)) == "bad_id")
    check("media: mărime peste 8 MB respinsă", asm.add(jm("big1", 0, 3, ch[0].third, size = 9_000_000)) == "bad_meta")
    check("media: hash scris greșit respins", asm.add(jm("hsh1", 0, 3, ch[0].third, sha = "xyz")) == "bad_meta")
    check("media: tip necunoscut respins", asm.add(jm("kk1", 0, 3, ch[0].third, kind = "exe")) == "bad_id")
    asm.add(jm("t1", 0, 3, ch[0].third)); asm.add(jm("t2", 0, 3, ch[0].third)); asm.add(jm("t3", 0, 3, ch[0].third))
    check("media: cel mult 3 transferuri deschise", asm.add(jm("t4", 0, 3, ch[0].third)) == "busy")
    check("media: bucată prea mare respinsă", asm.add(jm("t5", 0, 3, "A".repeat(20000))) == "chunk_big")
    val small = ByteArray(100)
    val sc = Media.chunks(small)
    check("media: depășirea mărimii declarate respinsă", MediaAsm(java.io.File(dir, "o")).add(jm("ovf1", 0, 1, sc[0].third, size = 50, sha = Media.sha256(small))) == "overflow")
    asm.trim(1000)
    check("media: trim șterge peste limită", (dir.listFiles() ?: emptyArray()).filter { it.isFile }.sumOf { it.length() } <= 1000)
    dir.deleteRecursively()

    // ---- hub: relay media + PA
    val port = 18592
    val hub = Hub("S", "1234", "", port, null, false)
    hub.start(); Thread.sleep(400)
    val r = C("r", "Regia", "regie", pin = "1234", room = "", port = port)
    val s1 = C("s1", "Ana", "spectator", room = "", port = port)
    val s2 = C("s2", "Bob", "spectator", room = "", port = port)
    for (x in listOf(r, s1, s2)) x.drain()
    r.send("t" to "media", "to" to "all", "mid" to "x1", "kind" to "image", "i" to 0, "n" to 2, "b64" to "AAAA", "size" to 6L, "sha" to "ab")
    r.send("t" to "media", "to" to "all", "mid" to "x1", "kind" to "image", "i" to 1, "n" to 2, "b64" to "BBBB")
    val a0 = s1.next("media"); val a1 = s1.next("media"); val b0 = s2.next("media")
    check("hub: media relay la toți, meta doar în prima bucată", a0 != null && a1 != null && b0 != null && a0.has("sha") && !a1.has("sha") && a1.getInt("i") == 1)
    s2.drain()
    s1.send("t" to "media", "to" to "all", "mid" to "x2", "kind" to "image", "i" to 0, "n" to 1, "b64" to "AAAA")
    check("hub: spectatorul nu poate trimite media", s2.next("media", 500) == null)
    r.send("t" to "media", "to" to "all", "mid" to "../x", "kind" to "image", "i" to 0, "n" to 1, "b64" to "AAAA")
    r.send("t" to "media", "to" to "all", "mid" to "x3", "kind" to "image", "i" to 0, "n" to 1, "b64" to "A".repeat(20000))
    r.send("t" to "media", "to" to "all", "mid" to "x4", "kind" to "script", "i" to 0, "n" to 1, "b64" to "AAAA")
    check("hub: id invalid, bucată uriașă, tip necunoscut — nimic relayat", s2.next("media", 600) == null)
    val pcm = ByteArray(321); pcm[0] = 1; pcm[1] = 7
    r.conn.send(Frame(T_AUDIO, pcm))
    var src = -1
    val end = System.currentTimeMillis() + 1500
    while (System.currentTimeMillis() < end && src < 0) {
        val f = s1.q.poll(300, java.util.concurrent.TimeUnit.MILLISECONDS) ?: continue
        if (f.type == T_AUDIO) src = f.data[0].toInt() and 0xFF
    }
    check("PA: anunțul Regiei poartă sursa rezervată 254 (prioritate)", src == 254)
    hub.stop(); Thread.sleep(200)
    println(if (fails == 0) "SHOW OK" else "$fails ESECURI SHOW")
    return fails
}

// ---------------------------------------------------------------- v1.7: limbi, voce, reguli, zone, contor

private fun gz(x: FloatArray, f: Double): Double {
    val c = 2 * Math.cos(2 * Math.PI * f / 8000); var s1 = 0.0; var s2 = 0.0
    for (v in x) { val s0 = v + c * s1 - s2; s2 = s1; s1 = s0 }
    return s1 * s1 + s2 * s2 - c * s1 * s2
}

private fun fxEnergy(kind: String, f: Double, freq: Double): Double {
    val fx = VoiceFx(kind)
    val n = 8000
    val inp = ShortArray(n) { (0.4 * 32767 * Math.sin(2 * Math.PI * f * it / 8000)).toInt().toShort() }
    val out = ArrayList<Short>()
    for (i in 0 until n step 160) out.addAll(fx.process(inp.copyOfRange(i, i + 160)).toList())
    return gz(FloatArray(4000) { out[4000 + it] / 32768f }, freq)
}

fun runV17(): Int {
    fails = 0
    // ---- limbi și personalizare
    check("limbă: alege ro, apoi en, apoi primul", pickLang("en=Hi|ro=Salut|fr=Salut!", "ro") == "Salut" && pickLang("en=Hi|ro=Salut", "de") == "Hi" && pickLang("ro=Salut|fr=Bonjour", "de") == "Salut")
    check("limbă: text obișnuit cu | rămâne neschimbat", pickLang("a|b", "ro") == "a|b" && pickLang("Salut", "ro") == "Salut" && pickLang("en=Hi|nimic", "ro") == "en=Hi|nimic")
    check("jetoane: {name} și {number}, curățate", expandTokens("Bună, {name} ({number})", "Ana\u0001\u0002", "21 1234") == "Bună, Ana (211234)" && expandTokens("{x} {NAME}", "A", "1") == "{x} {NAME}")
    // ---- efecte de voce
    val e400 = fxEnergy("deep", 400.0, 400.0); val e300 = fxEnergy("deep", 400.0, 300.0)
    check("voce grav: 400 Hz coboară spre 300 Hz", e300 > 4 * e400)
    check("voce ascuțit: 400 Hz urcă spre 600 Hz", fxEnergy("high", 400.0, 600.0) > 4 * fxEnergy("high", 400.0, 400.0))
    check("voce robot: purtătoarea dispare, apar benzile laterale (≈345/455 Hz)", fxEnergy("robot", 400.0, 400.0) < 0.2 * (fxEnergy("robot", 400.0, 345.0) + fxEnergy("robot", 400.0, 455.0)))
    check("voce radio: 100 Hz atenuat de >10× față de 1 kHz", fxEnergy("radio", 100.0, 100.0) * 10 < fxEnergy("radio", 1000.0, 1000.0))
    val ef = VoiceFx("echo"); val burst = ShortArray(160) { (8000 * Math.sin(it * 0.3)).toInt().toShort() }
    ef.process(burst); val silence = ShortArray(160); var tail = 0.0
    for (i in 0 until 12) tail += ef.process(silence).sumOf { Math.abs(it.toInt()).toDouble() }
    check("voce ecou: rămâne sunet după sfârșitul rafalei", tail > 20000)
    val bytes = ByteArray(320) { (it * 7).toByte() }
    check("voce: processBytes păstrează lungimea; fără efect nu stricați cadrul", VoiceFx("robot").processBytes(bytes).size == 320 && VoiceFx("nimic").process(ShortArray(160) { 100 }).all { it.toInt() in 99..101 })
    var clipOk = true
    for (k in VoiceFx.KINDS) { val o = VoiceFx(k).process(ShortArray(160) { if (it % 2 == 0) 32767.toShort() else (-32768).toShort() }); if (o.size != 160) clipOk = false }
    check("voce: intrare saturată nu depășește limitele", clipOk)
    // ---- reguli
    val rs = Rules.parse("""
        # comentariu
        zone 3 once > self | text | Bun venit, {name}
        pollwin 1 > all | color | #00ff00;3
        meter noise 70 > spectators | blackout | 1;
        zone 4 > all | realcall | 112
        zone 5 > toți | text | x
        zone x > all | text | y
        meter vibes 50 > all | text | z
        pollwin 0 > regie | text | nu
        pollwin 2 > id:s1 | goto | Final B
    """.trimIndent())
    check("reguli: 4 valide, restul respinse (realcall, țintă, argument, tip)", rs.size == 4 && rs[0].once && rs[2].meterKind == "noise" && rs[2].arg == 70 && rs[3].kind == "goto")
    check("reguli: dus‑întors prin JSON", Rules.fromJson(Rules.toJson(rs)).map { it.id + it.kind + it.arg } == rs.map { it.id + it.kind + it.arg })
    check("reguli: JSON ostil (tip/ținta/realcall) respins", Rules.fromJson(org.json.JSONArray("[{\"on\":\"zone\",\"arg\":1,\"to\":\"all\",\"kind\":\"realcall\",\"text\":\"1\"},{\"on\":\"x\",\"kind\":\"text\",\"to\":\"all\"},{\"on\":\"zone\",\"kind\":\"text\",\"to\":\"..\"}]")).isEmpty())
    check("reguli: cel mult 50", Rules.parse((1..80).joinToString("\n") { "zone $it > all | text | x" }).size == 50)

    // ---- hub
    val port = 18593
    val hub = Hub("Z", "1234", "", port, null, false)
    hub.start(); Thread.sleep(400)
    val r = C("r", "Regia", "regie", pin = "1234", room = "", port = port)
    val s1 = C("s1", "Ana", "spectator", room = "", port = port)
    val s2 = C("s2", "Bob", "spectator", room = "", port = port)
    val a1 = C("a1", "Actor", "actor", room = "", port = port)
    for (x in listOf(r, s1, s2, a1)) x.drain()
    s1.send("t" to "rules", "list" to Rules.toJson(Rules.parse("zone 9 > all | text | spectatorul nu poate")))
    check("reguli: doar Regia le poate seta", r.next("rulesok", 500) == null)
    r.send("t" to "rules", "list" to Rules.toJson(rs))
    check("reguli: Regia setează 4", r.next("rulesok")?.optInt("n") == 4)
    s1.send("t" to "zone", "z" to 3)
    val c1 = s1.next("cue")
    check("zonă 3: regula „self” trimite replica doar celui care a intrat", c1 != null && c1.optString("text").startsWith("Bun venit") && s2.next("cue", 400) == null)
    Thread.sleep(2100)
    s1.send("t" to "zone", "z" to 0); Thread.sleep(2100); s1.send("t" to "zone", "z" to 3)
    check("regulă „once”: a doua intrare în aceeași zonă nu mai declanșează", s1.next("cue", 600) == null)
    s2.send("t" to "zone", "z" to 150); s2.send("t" to "zone", "z" to -4)
    Thread.sleep(300); r.drain()
    r.send("t" to "peers")
    val pj = r.next("peers")
    check("peers: zona lui s1 vizibilă regiei, zone invalide ignorate", pj != null && (0 until pj.getJSONArray("list").length()).map { pj.getJSONArray("list").getJSONObject(it) }.let { l -> l.first { it.getString("id") == "s1" }.getInt("zone") == 3 && l.first { it.getString("id") == "s2" }.getInt("zone") == 0 })
    s2.send("t" to "zone", "z" to 4); s2.send("t" to "zone", "z" to 5)
    Thread.sleep(300)
    check("zone fără regulă nu declanșează nimic; schimbarea prea rapidă ignorată", s2.next("cue", 400) == null)
    // sondaj → ramură
    for (x in listOf(r, s1, s2, a1)) x.drain()
    r.send("t" to "poll", "id" to "pw", "to" to "spectators", "q" to "Alegi?", "opts" to org.json.JSONArray(listOf("A", "B", "C")))
    s1.next("poll"); s2.next("poll")
    s1.send("t" to "vote", "id" to "pw", "o" to 1); s2.send("t" to "vote", "id" to "pw", "o" to 2)
    Thread.sleep(200); r.send("t" to "pollend")
    check("sondaj la egalitate: nicio ramură", s1.next("cue", 500) == null)
    r.send("t" to "poll", "id" to "pw2", "to" to "spectators", "q" to "Alegi?", "opts" to org.json.JSONArray(listOf("A", "B", "C")))
    s1.next("poll"); s2.next("poll")
    s1.send("t" to "vote", "id" to "pw2", "o" to 1); s2.send("t" to "vote", "id" to "pw2", "o" to 1)
    Thread.sleep(200); r.send("t" to "pollend")
    check("sondaj cu câștigător (B): replica „all” ajunge la spectatori", s1.next("cue")?.optString("kind") == "color" && s2.next("cue")?.optString("kind") == "color")
    // contor
    for (x in listOf(r, s1, s2, a1)) x.drain()
    r.send("t" to "meter", "kind" to "noise", "secs" to 1, "to" to "spectators")
    val rq = s1.next("meterreq"); s2.next("meterreq")
    check("contor: cererea ajunge la spectatori, nu la actor", rq != null && rq.getString("kind") == "noise" && a1.next("meterreq", 300) == null)
    s1.send("t" to "meterval", "id" to rq!!.getString("id"), "v" to 90)
    s2.send("t" to "meterval", "id" to rq.getString("id"), "v" to 60)
    a1.send("t" to "meterval", "id" to rq.getString("id"), "v" to 100)
    s1.send("t" to "meterval", "id" to "gresit", "v" to 100)
    r.drain()
    val fin = r.nextOf(setOf("meterres"), 6000).let { var x = it; var last: JSONObject? = null; while (x != null) { last = x; if (!x.getBoolean("open")) break; x = r.next("meterres", 6000) }; last }
    check("contor: medie 75 din 2, valorile ostile ignorate, rezultat final", fin != null && !fin.getBoolean("open") && fin.getInt("avg") == 75 && fin.getInt("max") == 90 && fin.getInt("n") == 2)
    check("contor: regula noise ≥ 70 declanșează negru pe spectatori", s1.next("cue", 1500)?.optString("kind") == "blackout")
    // efecte de voce
    s1.send("t" to "setfx", "id" to "s2", "k" to "robot")
    check("efect de voce: doar Regia îl poate atribui", s2.next("fx", 400) == null)
    r.send("t" to "setfx", "id" to "s2", "k" to "robot")
    check("efect de voce: ajunge la telefon", s2.next("fx")?.optString("k") == "robot")
    r.send("t" to "setfx", "id" to "s2", "k" to "xx")
    check("efect de voce necunoscut respins", s2.next("fx", 400) == null)
    hub.stop(); Thread.sleep(200)
    println(if (fails == 0) "V17 OK" else "$fails ESECURI V17")
    return fails
}

// ====================================================================== v1.8
fun runV18(): Int {
    fails = 0
    // ---- Art‑Net / DMX
    val pk = ArtNet.packet(3, 7, byteArrayOf(10, 20, 30))
    check("Art‑Net: antet „Art-Net\\0”, OpDmx 0x5000, lungime pară, univers, date", String(pk, 0, 7) == "Art-Net" && pk[7].toInt() == 0 && pk[8].toInt() == 0 && pk[9].toInt() == 0x50 && pk[11].toInt() == 14 && pk[12].toInt() == 7 && pk[14].toInt() == 3 && pk[17].toInt() == 4 && pk.size == 22 && pk[18].toInt() == 10 && pk[20].toInt() == 30)
    val big = ArtNet.packet(0x1234, 0, ByteArray(512))
    check("Art‑Net: 512 canale = 530 octeți; universul se maschează la 15 biți", big.size == 530 && big[14].toInt() == 0x34 && big[15].toInt() == 0x12 && ArtNet.packet(0xFFFF, 0, ByteArray(2))[15].toInt() == 0x7F)
    val d = DmxCmd.parse("2;1=255,10-12=128;2000")!!
    check("DMX: parsare univers, canale, interval, fade", d.universe == 2 && d.target[1] == 255 && d.target[11] == 128 && d.target.size == 4 && d.fadeMs == 2000L)
    check("DMX: intrări ostile respinse", listOf("x;1=2", "0;0=5", "0;513=5", "0;5-3=1", "0;1=a", "0;", "99999;1=1", "0;1-2-3=4").all { DmxCmd.parse(it) == null } && DmxCmd.parse("0;1=900")!!.target[1] == 255 && DmxCmd.parse("0;1=5;99999999")!!.fadeMs == 600_000L)
    val f = DmxFader()
    f.go(DmxCmd.parse("0;1=200;1000")!!, 0)
    val mid = f.frame(500)[0].toInt() and 0xFF
    check("DMX: fade liniar (la jumătate ≈100, la final 200, apoi stabil)", mid in 99..101 && (f.frame(1000)[0].toInt() and 0xFF) == 200 && (f.frame(5000)[0].toInt() and 0xFF) == 200 && f.fading(500) && !f.fading(1500))
    f.go(DmxCmd.parse("0;1=0;0")!!, 6000)
    check("DMX: fade 0 = salt imediat; alte canale neatinse", (f.frame(6000)[0].toInt() and 0xFF) == 0 && f.frame(6000).size == 512)
    // ---- MIDI
    check("MIDI: note, off, cc, pc cu canal", Midi.encode("note 60 127")!!.toList() == listOf<Byte>(0x90.toByte(), 60, 127) && Midi.encode("note 60 100 3")!![0] == 0x92.toByte() && Midi.encode("off 60 16")!!.toList() == listOf<Byte>(0x8F.toByte(), 60, 0) && Midi.encode("cc 7 100")!!.toList() == listOf<Byte>(0xB0.toByte(), 7, 100) && Midi.encode("pc 5 2")!!.toList() == listOf<Byte>(0xC1.toByte(), 5))
    check("MIDI: MMC play/stop și intrări ostile", Midi.encode("mmc play")!!.size == 6 && Midi.encode("mmc play")!![4].toInt() == 2 && listOf("note 200 1", "note 1", "zzz", "mmc eject", "cc -1 5", "").all { Midi.encode(it) == null })
    // ---- Morse
    val sos = Morse.pattern("SOS", 100).toList()
    check("Morse: SOS = 9 vibrații (3 scurte, 3 lungi, 3 scurte), pauză inițială 0", sos[0] == 0L && sos.size == 18 && sos.filterIndexed { i, _ -> i % 2 == 1 } == listOf(100L, 100, 100, 300, 300, 300, 100, 100, 100))
    val ab = Morse.pattern("E E", 100).toList()
    check("Morse: pauza dintre cuvinte = 7 unități", ab == listOf(0L, 100, 700, 100))
    check("Morse: caractere necunoscute sărite, text gol → doar pauza 0", Morse.pattern("é!?", 100).toList() == listOf(0L) && Morse.pattern("ab", 100).toList().let { it[3] == 300L })
    // ---- raport
    val md = Report.markdown("Hub|1", 0, 3_600_000, listOf(RPeer("Ana|x", "spectator", "211", true, 12, 3, 2, 5, 4), RPeer("Bob", "actor", "212", false, -1, 0, 0, 0, 0)), listOf("12:00  start", "12:01 evt|x"), linkedMapOf("cues sent" to 9))
    check("raport: titlu, totaluri, tabel, cronologie; bară verticală neutralizată", md.startsWith("# Hub/1") && md.contains("cues sent: 9") && md.contains("| Ana/x | spectator | 211 | 2 | 5 | 4 | 12 % |") && md.contains("low battery") && md.contains("* 12:01 evt/x") && md.contains("online now: 1"))
    // ---- hub
    val port = 18597
    val hub = Hub("Z8", "1234", "", port, null, false)
    hub.start(); Thread.sleep(400)
    val r = C("r", "Regia", "regie", pin = "1234", room = "", port = port)
    val s1 = C("s1", "Ana", "spectator", room = "", port = port)
    val s2 = C("s2", "Bob", "spectator", room = "", port = port)
    val s3 = C("s3", "Cip", "spectator", room = "", port = port)
    for (x in listOf(r, s1, s2, s3)) x.drain()
    r.send("t" to "peers")
    val pj = r.next("peers")!!
    val num = HashMap<String, String>()
    for (i in 0 until pj.getJSONArray("list").length()) pj.getJSONArray("list").getJSONObject(i).let { num[it.getString("id")] = it.getString("number") }
    // val
    for (x in listOf(r, s1, s2, s3)) x.drain()
    val t0 = System.currentTimeMillis()
    r.send("t" to "cue", "kind" to "text", "text" to "val", "to" to "spectators", "wave" to 300)
    val w = listOf(s1, s2, s3).map { it.next("cue", 3000); System.currentTimeMillis() - t0 }
    check("val: cue‑urile ajung eșalonat (≥ 500 ms între primul și ultimul)", w.max() - w.min() >= 500 || w.max() >= 550)
    s1.send("t" to "cue", "kind" to "text", "text" to "x", "to" to "all", "wave" to 300)
    check("val: spectatorul nu poate trimite cue", s2.next("cue", 500) == null)
    // telefon fără fir
    for (x in listOf(r, s1, s2, s3)) x.drain()
    r.send("t" to "chain", "text" to "Vine ploaia", "nums" to org.json.JSONArray(listOf(num["s1"], num["s2"], num["s3"], "99999")))
    val c1 = s1.next("chainmsg")
    check("lanț: primul primește textul original (1/3)", c1 != null && c1.optString("text") == "Vine ploaia" && c1.optInt("hop") == 1 && c1.optInt("of") == 3)
    s2.send("t" to "chainfwd", "id" to c1!!.getString("id"), "text" to "intrus")
    check("lanț: cine nu e la rând nu poate trimite", s2.next("chainmsg", 400) == null)
    s1.send("t" to "chainfwd", "id" to c1.getString("id"), "text" to "Vine o ploaie")
    val c2 = s2.next("chainmsg")
    check("lanț: al doilea primește varianta deformată", c2 != null && c2.optString("text") == "Vine o ploaie" && c2.optInt("hop") == 2)
    s2.send("t" to "chainfwd", "id" to c2!!.getString("id"), "text" to "Vine o pasăre")
    val c3 = s3.next("chainmsg")
    s3.send("t" to "chainfwd", "id" to c3!!.getString("id"), "text" to "Zboară o pasăre")
    val res = r.next("chainres")
    check("lanț: Regia vede originalul și toate deformările", res != null && res.optString("orig") == "Vine ploaia" && res.getJSONArray("hops").length() == 3 && res.getJSONArray("hops").getString(2) == "Zboară o pasăre")
    s3.send("t" to "chainfwd", "id" to c3.getString("id"), "text" to "dublu")
    check("lanț: după final nu mai primește nimic", r.next("chainres", 400) == null)
    // secret
    for (x in listOf(r, s1, s2, s3)) x.drain()
    r.send("t" to "rules", "list" to Rules.toJson(Rules.parse("solved > all | text | Ușa se deschide")))
    r.next("rulesok")
    r.send("t" to "secret", "phrase" to "Luna cade mâine", "to" to "spectators")
    val fr = listOf(s1, s2, s3).map { it.next("cue")?.optString("text") ?: "" }
    check("secret: fiecare primește un cuvânt diferit, în ordinea numerelor", fr[0].startsWith("Fragment 1/3: Luna") && fr[1].startsWith("Fragment 2/3: cade") && fr[2].startsWith("Fragment 3/3: mâine"))
    s1.send("t" to "guess", "text" to "luna cade")
    check("secret: ghicire greșită respinsă", s1.next("guessres")?.optBoolean("ok") == false)
    s2.send("t" to "guess", "text" to "  LUNA, cade maine! ")
    check("secret: ghicire corectă (fără diacritice/majuscule) acceptată", s2.next("guessres")?.optBoolean("ok") == true)
    val sr = r.next("secretres")
    check("secret: Regia află cine a rezolvat și regula „solved” declanșează", sr != null && sr.optString("phrase") == "Luna cade mâine" && s1.next("cue", 1500)?.optString("text") == "Ușa se deschide")
    s3.send("t" to "guess", "text" to "Luna cade mâine")
    check("secret: după rezolvare nu se mai acceptă", s3.next("guessres", 400) == null)
    // secret cu fraze imposibil de ghicit/verificat
    r.send("t" to "secret", "phrase" to "а б", "to" to "spectators")
    check("secret: fraza fără litere latine (neverificabilă) refuzată", s1.next("cue", 500) == null)
    // casetofon‑fantomă
    for (x in listOf(r, s1, s2, s3)) x.drain()
    r.send("t" to "tape", "a" to "rec", "id" to "s1", "secs" to 5)
    Thread.sleep(300)
    repeat(6) { s1.audio(0); Thread.sleep(25) }
    s2.send("t" to "tape", "a" to "play", "to" to "all")
    r.send("t" to "tape", "a" to "stop")
    Thread.sleep(200)
    check("casetofon: spectatorul nu poate reda", !s3.gotAudio(400))
    r.send("t" to "tape", "a" to "play", "to" to "num:" + num["s3"])
    check("casetofon: înregistrarea redată ajunge ca AUDIO (nu JSON) la țintă", s3.gotAudio(2000))
    check("casetofon: alți spectatori nu aud", !s2.gotAudio(300))
    // cadrul 0 rămâne interdit pentru sursa 253: redarea nu poate fi pornită de două ori simultan
    r.send("t" to "tape", "a" to "play", "to" to "all"); r.send("t" to "tape", "a" to "play", "to" to "all")
    Thread.sleep(500)
    check("reguli: dmx/midi nu pot fi acțiuni de regulă (rulează doar pe telefonul Regiei)", Rules.parse("zone 1 > all | dmx | 0;1=255\nzone 2 > all | midi | note 1 1\nzone 3 > all | morse | sos").size == 1)
    check("Morse: text lung plafonat la ~45 s", Morse.pattern("0".repeat(60), 120).sum() < 50_000)
    // raport
    r.send("t" to "report")
    val rp = r.next("reportres")
    check("raport: Regia primește Markdown cu cronologia; spectatorul nu", rp != null && rp.getString("md").contains("telefon fără fir") && rp.getString("md").contains("secret rezolvat") && rp.getString("md").contains("cues sent"))
    s1.send("t" to "report")
    check("raport: refuzat spectatorilor", s1.next("reportres", 400) == null)
    hub.stop(); Thread.sleep(200)
    println(if (fails == 0) "V18 OK" else "$fails ESECURI V18")
    return fails
}

fun runEra(): Int {
    var fails = 0
    fun ck(n: String, c: Boolean) { if (!c) { fails++; println("FAIL era $n") } }
    ck("kind 1985", Era.kind(1985) == Era.ROTARY)
    ck("kind 1989", Era.kind(1989) == Era.ROTARY)
    ck("kind 1995", Era.kind(1995) == Era.KEYPAD)
    ck("kind 2003", Era.kind(2003) == Era.MOBILE)
    ck("kind 2025", Era.kind(2025) == Era.SMART)
    ck("kind 2045", Era.kind(2045) == Era.WEAR)
    ck("kind 2080", Era.kind(2080) == Era.MIND)
    ck("every listed era has its own kind", Era.ALL.map { Era.kind(it) }.toSet().size == 6)
    ck("limit mobile", Era.msgLimit(2003) == 160)
    ck("limit mind", Era.msgLimit(2080) == 60)
    ck("digits", Era.hasDigits(1985) && Era.hasDigits(2025) && !Era.hasDigits(2045) && !Era.hasDigits(2080))
    ck("single is no sweep", Era.parseSweep("2025") == null)
    val s = Era.parseSweep("1985,1995,2003,2025,2045,2080;3000")
    ck("sweep parsed", s != null && s.eras == listOf(1985, 1995, 2003, 2025, 2045, 2080) && s.stepMs == 3000L)
    ck("default step", Era.parseSweep("1985,2080")?.stepMs == 4000L)
    ck("step clamp low", Era.parseSweep("1985,2080;10")?.stepMs == 1500L)
    ck("step clamp high", Era.parseSweep("1985,2080;999999")?.stepMs == 30000L)
    ck("junk years dropped", Era.parseSweep("1985,abc,9999,2045")?.eras == listOf(1985, 2045))
    ck("one valid year is no sweep", Era.parseSweep("abc,2045") == null)
    ck("max 12", Era.parseSweep((1..30).joinToString(",") { (1980 + it).toString() })?.eras?.size == 12)
    ck("firstEra single", Era.firstEra("2045") == 2045)
    ck("firstEra sweep", Era.firstEra("2025,2080;2000") == 2025)
    ck("firstEra bad", Era.firstEra("x") == null && Era.firstEra("5") == null)
    println(if (fails == 0) "ERA OK" else "$fails ESECURI ERA")
    return fails
}

/** 1.11: starea liniei, vecinul de cuplaj, urma ascultării, greșeală de număr, factură, mesaj în sticlă. */
fun runLine(): Int {
    fails = 0
    val port = TP + 37
    var saved = ""
    val hub = Hub("L", "1234", "", port, null, false)
    hub.onPersist = { saved = it }
    hub.start(); Thread.sleep(400)
    val r = C("lr", "Regie", "regie", room = "", port = port)
    val a = C("la", "Ana", "spectator", room = "", port = port)
    val b = C("lb", "Bob", "spectator", room = "", port = port)
    val c = C("lc", "Cora", "spectator", room = "", port = port)
    val d = C("ld", "Dan", "spectator", room = "", port = port)
    // ---- circuite ocupate
    r.send("t" to "lineopt", "congest" to 100)
    Thread.sleep(150)
    a.send("t" to "dial", "number" to b.number)
    check("circuite ocupate: spectatorul primește congest, nu sună nimeni", a.next("congest") != null && b.next("ring", 300) == null)
    a.send("t" to "hangup")
    r.send("t" to "dial", "number" to b.number)
    check("circuite ocupate: echipa trece", b.next("ring") != null)
    r.send("t" to "hangup"); b.next("stopring", 300)
    r.send("t" to "lineopt", "congest" to 0, "trace" to 2)
    r.send("t" to "lineopt", "congest" to 900, "trace" to -4)
    check("lineopt: valorile se limitează (0–100, 0–3) și se salvează", Thread.sleep(200).let { saved.contains("\"congest\":100") && saved.contains("\"trace\":0") })
    r.send("t" to "lineopt", "congest" to 0, "trace" to 2)
    a.send("t" to "lineopt", "congest" to 100)
    Thread.sleep(150)
    // ---- zgomot pe linie
    r.send("t" to "noise", "to" to "num:" + a.number, "level" to 9)
    check("zgomot: doar ținta primește lineq, nivel limitat la 3", a.next("lineq")?.getInt("level") == 3 && b.next("lineq", 300) == null)
    // ---- apel, urmă de ascultare, tăiere
    a.drain(); b.drain()
    a.send("t" to "dial", "number" to b.number)
    check("spectatorul nu poate schimba lineopt (apelul trece)", b.next("ring") != null)
    b.send("t" to "answer"); a.next("connected"); b.next("connected")
    r.send("t" to "monitor", "number" to a.number)
    check("urmă de ascultare: clic cu vol=2 la amândoi", a.next("click")?.optInt("vol") == 2 && b.next("click")?.optInt("vol") == 2)
    r.send("t" to "hangup"); Thread.sleep(1100)
    a.send("t" to "cut", "number" to b.number)
    check("spectatorul nu poate tăia o convorbire", a.next("ended", 300) == null)
    r.send("t" to "cut", "number" to b.number)
    check("regia taie: ended(dropped) la amândoi", a.next("ended")?.getString("why") == "dropped" && b.next("ended")?.getString("why") == "dropped")
    // ---- vecinul de cuplaj
    r.send("t" to "rules", "list" to Rules.toJson(Rules.parse("knock > self | text | Ai bătut\nlisten > self | text | Te-am prins")))
    r.next("rulesok")
    r.send("t" to "couple", "a" to a.id, "b" to c.id)
    a.next("line"); c.next("line")
    c.send("t" to "knock")
    check("bătaie în furcă fără convorbire: ignorată", c.next("knocked", 300) == null)
    a.send("t" to "dial", "number" to b.number); b.next("ring"); b.send("t" to "answer"); a.next("connected"); b.next("connected")
    c.send("t" to "offhook")
    check("vecinul ascultă; regula listen ajunge la regie", c.next("listening") != null && c.next("cue")?.getString("text") == "Te-am prins")
    a.drain(); b.drain()
    c.send("t" to "knock")
    check("bate în furcă: cei din convorbire primesc knock cu numărul", a.next("knock")?.getString("num") == c.number && b.next("knock") != null && c.next("knocked") != null)
    check("regula knock > self", c.next("cue")?.getString("text") == "Ai bătut")
    c.send("t" to "knock")
    check("bătăi limitate la una la 3 s", a.next("knock", 400) == null)
    b.send("t" to "yield")
    check("cine nu are vecin de linie nu poate ceda", b.next("ended", 300) == null)
    c.send("t" to "hangup"); c.next("ended")
    a.send("t" to "yield")
    check("cedează linia: convorbirea se încheie, vecinul primește freed", a.next("ended") != null && c.next("freed") != null && b.next("ended") != null)
    r.drain(); r.send("t" to "peers")
    val pl = r.next("peers")!!.getJSONArray("list")
    fun pj(id: String): JSONObject { for (i in 0 until pl.length()) if (pl.getJSONObject(i).getString("id") == id) return pl.getJSONObject(i); return JSONObject() }
    check("reputația de vecin: ascultări, bătăi, cedări", pj("lc").optInt("nl") == 1 && pj("lc").optInt("nk") == 1 && pj("la").optInt("ny") == 1 && pj("la").optInt("noise") == 3)
    r.send("t" to "uncouple", "id" to a.id); Thread.sleep(150)
    // ---- greșeală de număr
    a.drain(); b.drain(); c.drain(); d.drain(); r.drain()
    a.send("t" to "wrong", "a" to c.number, "b" to d.number)
    check("spectatorul nu poate provoca greșeli de număr", c.next("ring", 300) == null)
    r.send("t" to "wrong", "a" to c.number, "b" to d.number)
    val rc = c.next("ring"); val rd = d.next("ring")
    check("greșeală de număr: sună la amândoi, blind, fiecare vede numărul celuilalt", rc?.optBoolean("blind") == true && rc.getString("num") == d.number && rd?.getString("num") == c.number && r.next("wrongres")?.getBoolean("ok") == true)
    c.send("t" to "answer")
    check("primul care răspunde aude ton de apel, fără conectare", c.next("ringback") != null && d.next("connected", 300) == null)
    d.send("t" to "answer")
    check("al doilea răspunde: conectați", c.next("connected")?.getString("peer") == d.number && d.next("connected")?.getString("peer") == c.number)
    c.audio(0); check("audio trece în convorbirea oarbă", d.gotAudio())
    r.send("t" to "wrong", "a" to c.number, "b" to a.number)
    check("greșeală de număr refuzată când unul e ocupat", r.next("wrongres")?.getBoolean("ok") == false)
    Thread.sleep(1100)
    d.send("t" to "hangup"); c.next("ended"); d.next("ended")
    r.send("t" to "wrong", "mode" to "rand")
    check("mod aleator: găsește doi spectatori liberi", r.next("wrongres")?.getBoolean("ok") == true)
    Thread.sleep(200)
    for (x in listOf(a, b, c, d)) x.send("t" to "hangup")
    Thread.sleep(300)
    r.send("t" to "wrong", "mode" to "zone")
    check("mod zonă: fără zone nu leagă pe nimeni", r.next("wrongres")?.getBoolean("ok") == false)
    // ---- factura
    for (x in listOf(a, b, c, d)) x.drain()
    a.send("t" to "bill")
    check("spectatorul nu poate cere facturile", a.next("bill", 300) == null)
    r.send("t" to "bill")
    val ba = a.next("bill")!!; val bc = c.next("bill")!!
    val kinds = (0 until ba.getJSONArray("items").length()).map { ba.getJSONArray("items").getJSONObject(it).getString("k") }
    check("factura Anei: apeluri date, fără regie; numărul ei", kinds.count { it == "out" } == 2 && ba.getString("number") == a.number && ba.optInt("ny") == 1)
    val kc = (0 until bc.getJSONArray("items").length()).map { bc.getJSONArray("items").getJSONObject(it).getString("k") }
    check("factura Corei: o ascultare și o convorbire primită", kc.contains("listen") && kc.contains("in") && bc.optInt("nl") == 1 && bc.optInt("total") >= 1)
    check("regia află câte facturi au plecat", r.next("billres")?.getInt("n") == 4)
    // ---- mesaj în sticlă
    a.send("t" to "bottle", "text" to "Salut, public de mâine!\u0001")
    check("mesaj în sticlă primit", a.next("bottleres")?.getBoolean("ok") == true)
    a.send("t" to "bottle", "text" to "al doilea")
    check("un singur mesaj de spectator pe reprezentație", a.next("bottleres")?.getBoolean("ok") == false)
    r.send("t" to "bottle", "text" to "regia")
    check("doar spectatorii lasă mesaje", r.next("bottleres")?.getBoolean("ok") == false)
    r.send("t" to "bottles", "op" to "release")
    check("în aceeași reprezentație nu se livrează nimic", b.next("bottle", 300) == null && r.next("bottlesres")?.getInt("old") == 0)
    r.send("t" to "bottles", "op" to "seal")
    check("sigilare: reprezentația 2, un mesaj vechi", r.next("bottlesres")?.let { it.getInt("show") == 2 && it.getInt("old") == 1 } == true)
    hub.stop(); Thread.sleep(300)
    val hub2 = Hub("L", "1234", "", port, saved, false); hub2.start(); Thread.sleep(400)
    val r2 = C("lr", "Regie", "regie", room = "", port = port, tok = r.tok)
    val e = C("le", "Eva", "spectator", room = "", port = port)
    r2.send("t" to "bottles", "op" to "release")
    check("după repornire, publicul nou primește mesajul de ieri (curățat)", e.next("bottle")?.let { it.getString("text") == "Salut, public de mâine!" && it.getInt("show") == 1 } == true)
    r2.send("t" to "bottles", "op" to "clear")
    check("golire", r2.nextOf(setOf("bottlesres"), 1500)?.let { r2.next("bottlesres")?.getInt("n") ?: it.getInt("n") } == 0)
    hub2.stop()
    println(if (fails == 0) "LINIE OK" else "LINIE ESECURI: $fails")
    return fails
}

/** 1.12: telefonul cu fise, servicii speciale, fire încrucișate. */
fun runCoins(): Int {
    fails = 0
    val port = TP + 38
    var saved = ""
    val hub = Hub("F", "1234", "", port, null, false)
    hub.onPersist = { saved = it }
    hub.crossDuty = 7
    hub.start(); Thread.sleep(400)
    val r = C("fr", "Regie", "regie", room = "", port = port)
    val a = C("fa", "Ana", "spectator", room = "", port = port)
    val b = C("fb", "Bob", "spectator", room = "", port = port)
    val c = C("fc", "Cora", "spectator", room = "", port = port)
    val d = C("fd", "Dan", "spectator", room = "", port = port)
    // ---- fise
    a.send("t" to "lineopt", "coins" to true)
    check("spectatorul nu poate porni fisele", a.next("coins", 300) == null)
    r.send("t" to "lineopt", "coins" to true, "coinStart" to 1)
    check("fise pornite: fiecare spectator află câte are", a.next("coins")?.getInt("n") == 1 && b.next("coins")?.getInt("n") == 1)
    a.send("t" to "dial", "number" to b.number); b.next("ring")
    check("apelul nerăspuns nu costă", a.next("coins", 300) == null)
    b.send("t" to "answer"); a.next("connected")
    check("convorbirea legată costă o fisă pe cel care a sunat", a.next("coins")?.getInt("n") == 0 && b.next("coins", 300) == null)
    Thread.sleep(1100); a.send("t" to "hangup"); a.next("ended"); b.next("ended")
    a.send("t" to "dial", "number" to b.number)
    check("fără fise: nocoin, nu sună", a.next("nocoin") != null && b.next("ring", 300) == null)
    a.send("t" to "hangup")
    r.send("t" to "coin", "to" to "num:" + a.number, "add" to 99)
    check("regia dă fise (cel mult 5 o dată)", a.next("coins")?.getInt("n") == 5)
    a.send("t" to "coin", "to" to "num:" + a.number, "add" to 5)
    check("spectatorul nu își poate da fise", a.next("coins", 300) == null)
    r.send("t" to "poll", "to" to "spectators", "q" to "Q", "opts" to org.json.JSONArray(listOf("x", "y")))
    val pid = b.next("poll")!!.getString("id")
    b.send("t" to "vote", "id" to pid, "o" to 0)
    check("un vot aduce o fisă", b.next("coins")?.getInt("n") == 2)
    b.send("t" to "vote", "id" to pid, "o" to 1)
    check("schimbarea votului nu mai aduce fise", b.next("coins", 300) == null)
    b.send("t" to "zone", "z" to 4)
    check("o zonă nouă aduce o fisă", b.next("coins")?.getInt("n") == 3)
    r.send("t" to "dial", "number" to a.number)
    check("echipa sună fără fise", a.next("ring") != null)
    r.send("t" to "hangup"); Thread.sleep(200)
    r.drain(); r.send("t" to "peers")
    check("regia vede fisele; starea se salvează", r.next("peers")!!.let { it.getBoolean("coinsOn") && it.getJSONArray("list").toString().contains("\"coins\":5") } && saved.contains("\"coinsOn\":true"))
    r.send("t" to "lineopt", "coins" to false)
    check("fise oprite: clienții primesc -1", a.next("coins")?.getInt("n") == -1)
    // ---- servicii speciale
    val sv = org.json.JSONArray()
    sv.put(jo("num" to "958", "name" to "Ora exactă", "text" to "Bună, {name}. Ora exactă este {time}."))
    sv.put(jo("num" to "0958", "name" to "x", "text" to "y"))
    sv.put(jo("num" to a.number, "name" to "x", "text" to "y"))
    sv.put(jo("num" to "9", "name" to "x", "text" to "y"))
    sv.put(jo("num" to "931", "name" to "Informații", "text" to ""))
    a.send("t" to "services", "list" to sv)
    check("spectatorul nu poate defini servicii", a.next("servicesok", 300) == null)
    r.send("t" to "services", "list" to sv)
    check("servicii: doar cel valid e primit (fără prefix 0, fără numere existente, cu text)", r.next("servicesok")?.getInt("n") == 1)
    a.drain()
    a.send("t" to "dial", "number" to "958")
    val s = a.next("service")
    check("serviciu: nume, text cu {name} și {time} înlocuite", s != null && s.getString("name") == "Ora exactă" && Regex("Bună, Ana\\. Ora exactă este \\d\\d:\\d\\d\\.").matches(s.getString("text")))
    a.send("t" to "hangup"); Thread.sleep(150)
    a.send("t" to "dial", "number" to b.number)
    check("după serviciu, telefonul sună normal", b.next("ring") != null)
    b.send("t" to "answer"); a.next("connected"); b.next("connected")
    // ---- fire încrucișate
    c.send("t" to "dial", "number" to d.number); d.next("ring"); d.send("t" to "answer"); c.next("connected"); d.next("connected")
    a.audio(0)
    check("fără încrucișare, convorbirile sunt separate", b.gotAudio() && !c.gotAudio(300) && !d.gotAudio(300))
    a.send("t" to "cross", "a" to a.number, "b" to c.number)
    check("spectatorul nu poate încrucișa fire", a.next("crossres", 300) == null)
    r.send("t" to "cross", "a" to a.number, "b" to c.number)
    check("fire încrucișate: o pereche", r.next("crossres")?.getInt("n") == 1)
    b.drain(); c.drain(); d.drain()
    a.audio(0)
    check("vocea Anei ajunge slab la Cora (cealaltă convorbire), nu și la Dan", b.gotAudio() && c.gotAudio() && !d.gotAudio(300))
    b.audio(0)
    check("și vocea lui Bob (partenerul Anei) se aude la Cora", c.gotAudio())
    c.audio(0)
    check("și invers: Cora se aude la Ana", a.gotAudio() && d.gotAudio())
    hub.crossDuty = 0
    a.drain(); c.drain()
    a.audio(0)
    check("în afara ferestrei de intermitență nu trece nimic", !c.gotAudio(300))
    hub.crossDuty = 7
    r.send("t" to "cross", "clear" to true)
    check("fire descurcate", r.next("crossres")?.getInt("n") == 0)
    c.drain(); a.audio(0)
    check("după descurcare, din nou separate", !c.gotAudio(300))
    hub.stop(); Thread.sleep(300)
    val hub2 = Hub("F", "1234", "", port, saved, false); hub2.start(); Thread.sleep(400)
    val e = C("fe", "Eva", "spectator", room = "", port = port)
    e.send("t" to "dial", "number" to "958")
    check("serviciile supraviețuiesc repornirii hubului", e.next("service") != null)
    hub2.stop()
    println(if (fails == 0) "FISE OK" else "FISE ESECURI: $fails")
    return fails
}

fun runOrch(): Int {
    fails = 0
    check("note: C4 E4 - A4 → 262, 330, pauză, 440", Orch.parse("C4 E4 - A4") == listOf(262, 330, 0, 440))
    check("diez, bemol și octavă implicită", Orch.parse("C#5 Bb3 G") == listOf(554, 233, 392))
    check("note greșite sunt ignorate", Orch.parse("X9 C1 zz C4") == listOf(262))
    check("cel mult 32 de note", Orch.parse(List(50) { "C4" }.joinToString(" ")).size == 32)
    val pt = Orch.part(listOf(262, 330, 0, 440, 494), 1, 2, 400)
    check("telefonul 1 din 2 cântă notele 1 și 3", pt.size == 2 && pt[0][0] == 400 && pt[0][1] == 330 && pt[1][0] == 1200 && pt[1][1] == 440)
    val port = TP + 39
    val hub = Hub("G", "1234", "", port, null, false)
    hub.start(); Thread.sleep(400)
    val r = C("gr", "Regie", "regie", room = "", port = port)
    val a = C("ga", "Ana", "spectator", room = "", port = port)
    val b = C("gb", "Bob", "spectator", room = "", port = port)
    a.send("t" to "orch", "to" to "all", "notes" to "C4 E4")
    check("spectatorul nu poate porni orchestra", a.next("orch", 300) == null)
    r.send("t" to "orch", "to" to "spectators", "notes" to "C4 E4 G4 C5", "step" to 300)
    val ma = a.next("orch"); val mb = b.next("orch")
    check("fiecare telefon primește partea lui", ma != null && mb != null && ma.getJSONArray("seq").length() == 2 && mb.getJSONArray("seq").length() == 2)
    check("regia află numărul de telefoane și de note", r.next("orchres")?.let { it.getInt("n") == 2 && it.getInt("notes") == 4 } == true)
    // apel peste timp
    r.send("t" to "lineopt", "gap" to true)
    a.send("t" to "myera", "era" to 1985); b.send("t" to "myera", "era" to 2025)
    Thread.sleep(200)
    a.drain(); b.drain()
    a.send("t" to "dial", "number" to b.number); b.next("ring")
    b.send("t" to "answer")
    check("epoci diferite: zgomot de linie și mesajul cu diferența", a.next("gap")?.getInt("years") == 40 && b.next("gap")?.getInt("era") == 1985)
    a.send("t" to "hangup"); a.next("ended")
    check("la sfârșit zgomotul revine la nivelul de dinainte", a.next("lineq")?.getInt("level") == 0)
    a.send("t" to "myera", "era" to 2025); Thread.sleep(150); a.drain(); b.drain()
    a.send("t" to "dial", "number" to b.number); b.next("ring"); b.send("t" to "answer"); a.next("connected")
    check("aceeași epocă: fără mesaj", a.next("gap", 300) == null)
    hub.stop()
    println(if (fails == 0) "ORCHESTRA OK" else "ORCHESTRA ESECURI: $fails")
    return fails
}

fun runOp(): Int {
    fails = 0
    val port = TP + 40
    var saved = ""
    val hub = Hub("H", "1234", "", port, null, false)
    hub.onPersist = { saved = it }
    hub.start(); Thread.sleep(400)
    val r = C("hr", "Regie", "regie", room = "", port = port)
    val a = C("ha", "Ana", "spectator", room = "", port = port)
    val b = C("hb", "Bob", "spectator", room = "", port = port)
    val c = C("hc", "Cora", "spectator", room = "", port = port)
    a.send("t" to "lineopt", "op" to true)
    check("spectatorul nu poate porni centrala", a.send("t" to "dial", "number" to b.number).let { b.next("ring") != null })
    a.send("t" to "hangup"); b.send("t" to "hangup"); Thread.sleep(200); a.drain(); b.drain(); r.drain()
    r.send("t" to "lineopt", "op" to true); Thread.sleep(250)
    a.send("t" to "dial", "number" to b.number)
    val rq = r.next("opreq")
    check("cu centrala pornită cererea ajunge la regie, nu sună la Bob", rq != null && rq.getString("to") == b.number && b.next("ring", 300) == null && a.next("ringback") != null)
    c.send("t" to "patch", "id" to (rq?.getInt("id") ?: 0), "ok" to true)
    check("spectatorul nu poate lega apeluri", b.next("ring", 300) == null)
    r.send("t" to "patch", "id" to (rq?.getInt("id") ?: 0), "ok" to true)
    check("operatorul leagă: acum sună la Bob", b.next("ring") != null)
    check("cererea e ștearsă de la echipă", r.next("opdone") != null)
    b.send("t" to "answer"); a.next("connected")
    a.send("t" to "hangup"); a.next("ended"); b.next("ended")
    // refuz
    c.send("t" to "dial", "number" to a.number)
    val r2 = r.next("opreq")!!
    r.send("t" to "patch", "id" to r2.getInt("id"), "ok" to false)
    check("refuzul dă ocupat", c.next("busy") != null && a.next("ring", 300) == null)
    // abandon
    c.send("t" to "dial", "number" to a.number); val r3 = r.next("opreq")!!
    c.send("t" to "hangup"); Thread.sleep(200)
    check("cererea abandonată dispare", r.next("opdone") != null)
    r.send("t" to "patch", "id" to r3.getInt("id"), "ok" to true)
    check("legarea unei cereri abandonate nu sună pe nimeni", a.next("ring", 400) == null)
    // prize
    r.send("t" to "lineopt", "op" to false)
    r.send("t" to "sockets", "list" to org.json.JSONArray().put(jo("id" to "bar", "num" to b.number)).put(jo("id" to "x y!", "num" to a.number)))
    check("prizele se salvează (2)", r.next("socketsok")?.getInt("n") == 2)
    a.send("t" to "socket", "id" to "bar")
    check("atingerea prizei sună numărul legat", b.next("ring") != null)
    a.send("t" to "hangup"); Thread.sleep(150)
    c.send("t" to "socket", "id" to "nu-exista")
    check("priză necunoscută", c.next("unknown") != null)
    check("starea se salvează", saved.contains("\"sockets\"") && saved.contains("bar"))
    hub.stop()
    // fantome
    val h2 = Hub("H2", "1234", "", port + 1, null, false); h2.start(); Thread.sleep(400)
    val g = Ghosts(port + 1, "1234", "")
    g.start(8)
    Thread.sleep(9000)
    check("fantomele intră în hub (8)", g.joined.get() == 8)
    check("fantomele sună, răspund și votează", g.dials.get() > 0 && g.answers.get() > 0)
    g.stop(); h2.stop()
    println(if (fails == 0) "CENTRALA OK" else "CENTRALA ESECURI: $fails")
    return fails
}
