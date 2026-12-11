package ro.trom.cuplaj

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.hardware.camera2.CameraCharacteristics
import android.hardware.camera2.CameraManager
import android.media.AudioManager
import android.net.wifi.WifiManager
import android.os.BatteryManager
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.VibrationEffect
import android.os.Vibrator
import org.json.JSONArray
import org.json.JSONObject
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.Inet4Address
import java.net.InetSocketAddress
import java.net.NetworkInterface
import java.net.SocketTimeoutException
import java.util.UUID

class Msg(val from: String, val num: String, val text: String, val mine: Boolean, val to: String)

class PeerInfo(
    val id: String, val name: String, val role: String, val number: String, val group: String,
    val line: Int, val slot: Int, val online: Boolean, val busy: Boolean, val mon: Boolean,
    val muted: Boolean, val bat: Int, val zone: Int = 0, val fx: String = "",
    val noise: Int = 0, val nl: Int = 0, val nk: Int = 0, val ny: Int = 0, val coins: Int = -1
)

class Found(val name: String, val host: String, val locked: Boolean, val keyed: Boolean = false, val via: String = "lan")

class Fake(val name: String, val num: String, val text: String)

class Step(var name: String, var to: String, var kind: String, var text: String, var delay: Int)

/** Starea aplicației și logica telefonului; trăiește cât trăiește procesul (serviciul îl ține în viață). */
object App {
    lateinit var ctx: Context
    private var inited = false
    val ui = Handler(Looper.getMainLooper())

    var hubObj: Hub? = null
    var net: Net? = null
    val playout = Playout()
    val ringer = Ringer()
    @Volatile
    var myFx: VoiceFx? = null

    val mic = Mic { f0 ->
        val f = myFx?.processBytes(f0) ?: f0
        val l = p2pLink
        if (micMode == 0 && p2pOn && l != null && l.sendPcm(f)) Unit else net?.sendAudio(micMode, f)
    }

    // P2P direct, SIP, SMS
    var p2pLink: P2pLink? = null

    @Volatile
    var p2pOn = false
    var sipGw: SipGateway? = null
    var optP2p = 1
    var netKey = ""          // cheia de rețea generată de regie
    var joinKey = ""         // cheia de rețea introdusă de client
    var encOn = false        // regie: legătură cifrată
    var smsGw = false        // regie: poartă SMS
    var btOn = false         // regie: acceptă conexiuni Bluetooth
    var wfdOn = false        // regie: grup Wi‑Fi Direct
    private var btServer: Bt.Server? = null
    private var wfd: Wfd? = null
    private var btScan: Bt.Scanner? = null
    private val nsd: Nsd by lazy { Nsd(ctx) }
    var sipOn = false
    var sipHost = ""
    var sipPort = 5060
    var sipUser = ""
    var sipPass = ""
    var sipDomain = ""
    var sipInbound = "100"


    @Volatile
    var micMode = 0

    // profil
    var role = "spectator"
    var myName = ""
    var hubHost = ""
    var apin = ""
    var room = ""
    var era = 1995
    var hubPin = ""
    var deviceId = ""
    var textScale = 1f

    // rețea
    var connected = false
    var status = ""
    var number = ""
    var myGroup = ""
    var line = 0
    var slot = 0
    var partnerNum = ""
    private var curTarget = ""

    // telefon
    var ph = "idle"   // idle dialtone dialing ringback ringing talking listening busy unknown
    val dialed = StringBuilder()
    var peerNumber = ""
    var peerName = ""
    var forNum = ""
    var congested = false
    var noCoin = false
    var coins = -1
    var optCoins = false
    var optCross = 0
    var breathKind = ""
    var servicesText = ""
    var knockFrom = ""
    var lineNoise = 0
    var bill: JSONObject? = null
    var optCongest = 0
    var optGap = false
    var optOp = false
    var socketsText = ""
    var readAloud = false
    val opReqs = ArrayList<Triple<Int, String, String>>()   // id, „de la”, „la”
    var ghosts: Ghosts? = null
    fun toggleGhosts(n: Int): Boolean {
        val g = ghosts
        if (g != null && g.running) { g.stop(); ghosts = null; return false }
        ghosts = Ghosts(PORT, hubPin, room).also { it.start(n) }
        return true
    }
    fun sendSockets(text: String) {
        socketsText = text
        val arr = org.json.JSONArray()
        for (l in text.lines()) {
            val p = l.split(";", limit = 2).map { it.trim() }
            if (p.size == 2) arr.put(jo("id" to p[0], "num" to p[1]))
        }
        send(jo("t" to "sockets", "list" to arr))
    }
    var optTrace = 0
    var intervening = false
    var ringNum = ""
    var ringName = ""
    var ringParty = false
    var pttMode = -1
    var speaker = true
    var fake: Fake? = null

    // ecran negru comandat de regie
    var blackoutOn = false
    var blackoutText = ""

    val msgs = ArrayList<Msg>()
    val contacts = ArrayList<Pair<String, String>>()
    val log = ArrayList<String>()
    var peers: List<PeerInfo> = emptyList()
    var optListen = true
    var optClick = true
    var optPeerMsg = true
    val found = LinkedHashMap<String, Found>()

    // scenariu
    val script = ArrayList<Step>()
    var cursor = 0
    var playing = false
    private var nextStep = 0

    var onEvent: ((String) -> Unit)? = null

    fun notify(k: String) {
        onEvent?.invoke(k)
    }

    private fun prefs() = ctx.getSharedPreferences("cuplaj", Context.MODE_PRIVATE)

    fun init(c: Context) {
        if (inited) return
        ctx = c.applicationContext
        inited = true
        L.load(ctx)
        val p = prefs()
        deviceId = p.getString("did", null) ?: UUID.randomUUID().toString().also { p.edit().putString("did", it).apply() }
        myName = p.getString("name", "") ?: ""
        role = p.getString("role", "spectator") ?: "spectator"
        hubHost = p.getString("host", "") ?: ""
        era = p.getInt("era", 1995)
        readAloud = p.getBoolean("readaloud", false)
        room = p.getString("room", "") ?: ""
        textScale = p.getFloat("scale", 1f)
        L.lang = p.getString("lang", null) ?: L.detect()
        hubPin = p.getString("hpin", null) ?.takeIf { it.length >= 6 } ?: Sec.pin(6).also { p.edit().putString("hpin", it).apply() }
        apin = p.getString("apin", "") ?: ""
        encOn = p.getBoolean("enc", false)
        netKey = p.getString("nkey", null) ?: Sec.newPassphrase().also { p.edit().putString("nkey", it).apply() }
        joinKey = p.getString("jkey", "") ?: ""
        smsGw = p.getBoolean("smsgw", false)
        btOn = p.getBoolean("bton", false)
        autoMode = p.getBoolean("auto", true)
        rulesText = p.getString("rules", "") ?: ""
        oscOutHost = p.getString("oscoh", "") ?: ""
        oscOutPort = p.getInt("oscop", 53000)
        oscInOn = p.getBoolean("oscin", false)
        oscInPort = p.getInt("oscip", 8473)
        hwPtt = p.getBoolean("hwptt", false)
        wfdOn = p.getBoolean("wfdon", false)
        Bt.ctx = ctx
        sipOn = p.getBoolean("sipon", false)
        sipHost = p.getString("siph", "") ?: ""
        sipPort = p.getInt("sipp", 5060)
        sipUser = p.getString("sipu", "") ?: ""
        sipPass = p.getString("sipw", "") ?: ""
        sipDomain = p.getString("sipd", "") ?: ""
        sipInbound = p.getString("sipi", "100") ?: "100"
        val cs = p.getString("contacts", "") ?: ""
        for (l in cs.split("\n")) {
            val i = l.indexOf(';')
            if (i > 0) contacts.add(Pair(l.substring(0, i), l.substring(i + 1)))
        }
        loadScript(p.getString("script", "") ?: "")
    }

    fun saveNet() {
        prefs().edit().putBoolean("enc", encOn).putString("nkey", netKey).putBoolean("smsgw", smsGw).putBoolean("bton", btOn).putBoolean("auto", autoMode).putBoolean("hwptt", hwPtt).putBoolean("wfdon", wfdOn).putString("jkey", joinKey)
            .putBoolean("sipon", sipOn).putString("siph", sipHost).putInt("sipp", sipPort).putString("sipu", sipUser)
            .putString("sipw", sipPass).putString("sipd", sipDomain).putString("sipi", sipInbound).apply()
    }

    fun saveProfile() {
        prefs().edit().putBoolean("readaloud", readAloud).putString("name", myName).putString("role", role).putString("host", hubHost)
            .putInt("era", era).putString("apin", apin).putString("room", room).apply()
    }

    fun setLang(code: String) {
        L.lang = code
        prefs().edit().putString("lang", code).apply()
        notify("lang")
    }

    fun setScale(s: Float) {
        textScale = s
        prefs().edit().putFloat("scale", s).apply()
        notify("lang")
    }

    private fun saveContacts() {
        prefs().edit().putString("contacts", contacts.joinToString("\n") { it.first + ";" + it.second }).apply()
    }

    fun hasMic() = ctx.checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED

    fun resetHubMemory() {
        prefs().edit().remove("hubstate").apply()
    }

    // ------------------------------------------------------------------ descoperire hub

    @Volatile
    private var discRun = false
    private var mlock: WifiManager.MulticastLock? = null

    fun startDiscovery() {
        if (discRun) return
        discRun = true
        try {
            val wm = ctx.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager
            val l = wm.createMulticastLock("cuplaj")
            l.setReferenceCounted(false)
            l.acquire()
            mlock = l
        } catch (_: Exception) {
        }
        try {
            nsd.discover { name, host, port ->
                val h = if (port == PORT) host else "$host:$port"
                addFound(h, Found(name, h, false, false, "nsd"))
            }
        } catch (_: Exception) {
        }
        Thread {
            var ds: DatagramSocket? = null
            try {
                val d = DatagramSocket(null)
                ds = d
                d.reuseAddress = true
                d.bind(InetSocketAddress(BEACON_PORT))
                d.soTimeout = 1000
                val buf = ByteArray(256)
                while (discRun) {
                    try {
                        val pk = DatagramPacket(buf, buf.size)
                        d.receive(pk)
                        val s = String(pk.data, 0, pk.length, Charsets.UTF_8).split("|")
                        val h = pk.address.hostAddress
                        if (s.size >= 3 && s[0] == "CUPLAJ1" && h != null) {
                            val f = Found(s[1], h, s.size >= 4 && s[3] == "1", s.size >= 5 && s[4] == "1")
                            addFound(h, f)
                        }
                    } catch (_: SocketTimeoutException) {
                    }
                }
            } catch (_: Exception) {
            } finally {
                ds?.close()
            }
        }.apply {
            isDaemon = true
            start()
        }
    }

    // ------------------------------------------------------------------ plug and play

    @Volatile
    var autoJoin = false
    var autoMode = true
    private var awareHub: Aware.Hub? = null
    private var awareScan = false

    private val autoRun = Runnable {
        if (!autoJoin) return@Runnable
        fun prio(f: Found) = when {
            f.via == "lan" -> 0
            f.via == "nsd" -> 1
            f.via == "wfd" -> 2
            f.via == "aw" -> 3
            else -> 4
        }
        val c = found.values.filter { !(it.via == "wfd" && it.host.startsWith("wfd:")) }.sortedBy { prio(it) }
        if (c.isNotEmpty()) {
            autoJoin = false
            notify("autojoin:" + c[0].host)
        }
    }

    private fun addFound(key: String, f: Found) {
        ui.post {
            if (found.put(key, f) == null) {
                notify("found")
                if (autoJoin) {
                    ui.removeCallbacks(autoRun)
                    ui.postDelayed(autoRun, 3500)
                }
            }
        }
    }

    /** Client: pornește toate căutările posibile deodată (rețea locală, mDNS, Bluetooth, Wi‑Fi Direct, Wi‑Fi Aware). */
    fun scanAll(join: Boolean) {
        autoJoin = join
        found.clear()
        startDiscovery()
        try {
            if (Bt.available(ctx) && Bt.hasPerm(ctx)) scanBluetooth()
            if (Wfd.available(ctx) && Wfd.hasPerm(ctx)) scanWifiDirect()
            if (Aware.available(ctx) && Aware.hasPerm(ctx) && !awareScan) {
                awareScan = Aware.scan(ctx) { k, name -> addFound(k, Found(name, k, false, false, "aw")) }
            }
        } catch (_: Exception) {
        }
        if (join) {
            ui.removeCallbacks(autoRun)
            ui.postDelayed(autoRun, 6000)
        }
    }

    private fun hasLan(): Boolean = localIps().any { it.startsWith("192.168.") || it.startsWith("10.") || Regex("^172\\.(1[6-9]|2[0-9]|3[01])\\..*").matches(it) }

    /** Regie: deschide legăturile potrivite; apelabilă din nou după acordarea permisiunilor. */
    fun openLinks() {
        val hb = hubObj ?: return
        try {
            if (btServer == null && (autoMode || btOn) && Bt.available(ctx) && Bt.hasPerm(ctx)) {
                val bs = Bt.Server(ctx, hb)
                if (bs.start()) btServer = bs
            }
            if (wfd == null && (wfdOn || (autoMode && !hasLan())) && Wfd.available(ctx) && Wfd.hasPerm(ctx)) {
                val w = Wfd(ctx)
                wfd = w
                w.startGroup { ok -> if (!ok) ui.post { notify("toast:" + L.t("wfd_fail")) } }
            }
            if (awareHub == null && autoMode && Aware.available(ctx) && Aware.hasPerm(ctx)) {
                val ah = Aware.Hub(ctx, hb)
                if (ah.start()) awareHub = ah
            }
        } catch (_: Exception) {
        }
    }

    /** Textul „Legături active” afișat Regiei. */
    fun linksSummary(): String {
        val l = ArrayList<String>()
        l.add(if (hasLan()) "Wi‑Fi / hotspot" else L.t("link_none_lan"))
        if (btServer != null) l.add("Bluetooth")
        if (wfd != null) l.add("Wi‑Fi Direct")
        if (awareHub != null) l.add("Wi‑Fi Aware")
        l.add("mDNS")
        return l.joinToString(" · ")
    }

    /** Invitație (link) pentru un spectator sau un actor. */
    fun inviteText(forRole: String): String {
        val hosts = localIps().filter { !it.contains(':') }.map { if (hubHostPort() == PORT) it else "$it:${hubHostPort()}" }
        val i = Invite(hosts, if (encOn) netKey else "", if (forRole == "actor") hubPin else "", room, myName, forRole)
        return L.t("invite_text", InviteLink.build(i))
    }

    private fun hubHostPort(): Int = PORT

    fun scanBluetooth(): Boolean {
        btScan?.stop()
        val sc = Bt.Scanner(ctx) { name, mac ->
            addFound("bt:$mac", Found(name, "bt:$mac", false, false, "bt"))
        }
        btScan = sc
        return sc.start()
    }

    fun scanWifiDirect(): Boolean {
        val w = wfd ?: Wfd(ctx).also { wfd = it }
        w.onPeer = { name, mac ->
            addFound("wfd:$mac", Found(name, "wfd:$mac", false, false, "wfd"))
        }
        w.onGroupOwner = { ip ->
            addFound(ip, Found("Wi‑Fi Direct", ip, false, false, "wfd"))
        }
        return w.scan()
    }

    fun joinWifiDirect(mac: String) {
        wfd?.join(mac) { ok -> ui.post { notify("toast:" + L.t(if (ok) "wfd_joining" else "wfd_fail")) } }
    }

    fun stopDiscovery() {
        try {
            nsd.stopDiscover()
        } catch (_: Exception) {
        }
        btScan?.stop()
        btScan = null
        discRun = false
        try {
            mlock?.release()
        } catch (_: Exception) {
        }
        mlock = null
    }

    fun localIps(): List<String> {
        val out = ArrayList<String>()
        try {
            val en = NetworkInterface.getNetworkInterfaces()
            while (en != null && en.hasMoreElements()) {
                val ni = en.nextElement()
                if (!ni.isUp || ni.isLoopback) continue
                for (a in ni.inetAddresses) {
                    if (a is Inet4Address && !a.isLoopbackAddress) out.add(a.hostAddress ?: "")
                }
            }
        } catch (_: Exception) {
        }
        return out
    }

    // ------------------------------------------------------------------ sesiune

    fun start(c: Context, r: String, name: String, host: String, pin: String, rm: String, e: Int) {
        init(c)
        stopSession()
        role = r
        myName = name
        hubHost = host
        apin = pin
        room = rm
        era = e
        saveProfile()
        stopDiscovery()
        resetPhone()
        msgs.clear()
        log.clear()
        peers = emptyList()
        val target: String
        if (r == "regie") {
            val p = prefs()
            val hb = Hub(name, hubPin, rm, PORT, p.getString("hubstate", null), false, if (encOn) netKey else "")
            hb.onPersist = { s -> p.edit().putString("hubstate", s).apply() }
            hubObj = hb
            hb.start()
            startOsc()
            loadDmx()
            openLinks()
            try {
                nsd.advertise(name, PORT)
            } catch (_: Exception) {
            }
            ui.postDelayed({
                if (hubObj?.error != null) notify("toast:" + L.t("err_port"))
            }, 1000)
            target = "127.0.0.1"
        } else {
            target = host
        }
        curTarget = target
        playout.start()
        applyAudioMode()
        val n = Net(
            { m -> ui.post { handle(m) } },
            { src, d -> playout.feed(src, d, 1) },
            { s -> ui.post { connected = false; status = s; stopP2p(false); if (ph != "idle") resetPhone(); notify("state") } }
        )
        net = n
        val tok = prefs().getString("tok_$target", "") ?: ""
        val keyStr = if (r == "regie") (if (encOn) netKey else "") else joinKey.trim()
        n.start(
            target,
            jo("t" to "hello", "id" to deviceId, "name" to name, "role" to r, "pin" to (if (r == "regie") hubPin else pin), "room" to rm, "tok" to tok,
                "p2p" to (r != "regie"), "smsgw" to (r == "regie" && smsGw && Telco.hasSms(ctx))),
            Sec.deriveKey(keyStr)
        )
        if (r == "regie" && sipOn && sipHost.isNotBlank() && sipUser.isNotBlank()) startSip(keyStr)
        startService()
    }

    fun startService() {
        try {
            val i = Intent(ctx, CoreService::class.java)
            if (Build.VERSION.SDK_INT >= 26) ctx.startForegroundService(i) else ctx.startService(i)
        } catch (_: Exception) {
        }
    }

    fun stopSession() {
        ui.removeCallbacks(statTick)
        stopScript()
        stopP2p(true)
        stopSip()
        btServer?.stop()
        btServer = null
        awareHub?.stop()
        awareHub = null
        if (awareScan) { Aware.stopScan(); awareScan = false }
        try {
            wfd?.stop()
            nsd.unadvertise()
        } catch (_: Exception) {
        }
        wfd = null
        net?.stop()
        net = null
        hubObj?.stop()
        hubObj = null
        resetPhone()
        playout.stop()
        connected = false
        status = ""
        number = ""
        line = 0
        slot = 0
        blackoutOn = false
        colorPlanNow = null
        stopOsc()
        ui.removeCallbacks(syncTick)
        try {
            ctx.stopService(Intent(ctx, CoreService::class.java))
        } catch (_: Exception) {
        }
        try {
            val am = ctx.getSystemService(Context.AUDIO_SERVICE) as AudioManager
            @Suppress("DEPRECATION")
            am.isSpeakerphoneOn = false
            am.mode = AudioManager.MODE_NORMAL
        } catch (_: Exception) {
        }
    }

    fun send(o: JSONObject) {
        net?.send(o)
    }

    @Suppress("DEPRECATION")
    fun applyAudioMode() {
        try {
            val am = ctx.getSystemService(Context.AUDIO_SERVICE) as AudioManager
            am.mode = AudioManager.MODE_IN_COMMUNICATION
            am.isSpeakerphoneOn = speaker
        } catch (_: Exception) {
        }
    }

    fun changeSpeaker(on: Boolean) {
        speaker = on
        applyAudioMode()
        notify("state")
    }

    fun changeEra(e: Int) {
        era = e
        if (connected) send(jo("t" to "myera", "era" to e))
        saveProfile()
        notify("era")
    }

    private var eraSweepRun: Runnable? = null

    /** An era cue: a single year, or a "time travel" sweep such as `1985,1995,2003,2025,2045,2080;4000`. */
    fun applyEraCue(text: String) {
        eraSweepRun?.let { ui.removeCallbacks(it) }
        eraSweepRun = null
        val sw = Era.parseSweep(text)
        if (sw == null) {
            Era.firstEra(text)?.let { changeEra(it) }
            return
        }
        var i = 0
        val r = object : Runnable {
            override fun run() {
                changeEra(sw.eras[i])
                i++
                if (i < sw.eras.size) ui.postDelayed(this, sw.stepMs) else eraSweepRun = null
            }
        }
        eraSweepRun = r
        ui.post(r)
    }

    private val statTick = object : Runnable {
        override fun run() {
            sendStat()
            ui.postDelayed(this, 60000)
        }
    }

    private fun sendStat() {
        try {
            val i = ctx.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
            val lvl = i?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
            val sc = i?.getIntExtra(BatteryManager.EXTRA_SCALE, 100) ?: 100
            val pct = if (lvl >= 0 && sc > 0) lvl * 100 / sc else -1
            send(jo("t" to "stat", "bat" to pct))
            p2pLink?.let { send(jo("t" to "udp", "lan" to it.lanCandidate(localIps()))) }
        } catch (_: Exception) {
        }
    }

    // ------------------------------------------------------------------ mesaje de la hub

    private fun handle(m: JSONObject) {
        when (m.optString("t")) {
            "welcome" -> {
                send(jo("t" to "myera", "era" to era))
                if (role != "regie" && !prefs().getBoolean("consent", false)) {
                    prefs().edit().putBoolean("consent", true).apply()
                    ui.postDelayed({ notify("bigtext:" + L.t("consent_note")) }, 600)
                }
                number = m.optString("number")
                myFx = m.optString("fx").takeIf { it in VoiceFx.KINDS }?.let { VoiceFx(it) }
                if (role == "regie") ui.postDelayed({ sendRules() }, 800)
                myGroup = m.optString("group")
                connected = true
                status = L.t("connected_to", m.optString("hub")) + netIcon()
                setupP2p(m.optString("tok").ifEmpty { prefs().getString("tok_$curTarget", "") ?: "" })
                val tk = m.optString("tok")
                if (tk.isNotEmpty()) prefs().edit().putString("tok_$curTarget", tk).apply()
                ui.removeCallbacks(statTick)
                ui.postDelayed(statTick, 1500)
                ui.removeCallbacks(syncTick)
                for (i in 0 until 5) ui.postDelayed({ send(jo("t" to "sync", "c" to System.currentTimeMillis())) }, 200L + i * 300L)
                ui.postDelayed(syncTick, 60000)
                notify("state")
            }
            "denied" -> {
                val why = m.optString("why")
                knockFrom = ""
                if (why == "dropped") notify("toast:" + L.t("call_dropped"))
                val key = "denied_$why"
                status = if (L.t(key) == key) L.t("denied_other") else L.t(key)
                net?.stop()
                connected = false
                notify("denied")
            }
            "line" -> {
                line = m.optInt("line")
                slot = m.optInt("slot")
                partnerNum = m.optString("partner")
                notify("state")
            }
            "peers" -> {
                val arr = m.optJSONArray("list")
                val l = ArrayList<PeerInfo>()
                if (arr != null) {
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        l.add(
                            PeerInfo(
                                o.optString("id"), o.optString("name"), o.optString("role"), o.optString("number"),
                                o.optString("group"), o.optInt("line"), o.optInt("slot"), o.optBoolean("online"),
                                o.optBoolean("busy"), o.optBoolean("mon"), o.optBoolean("muted"), o.optInt("bat", -1), o.optInt("zone"), o.optString("fx"),
                                o.optInt("noise"), o.optInt("nl"), o.optInt("nk"), o.optInt("ny"), o.optInt("coins", -1)
                            )
                        )
                    }
                }
                peers = l
                optListen = m.optBoolean("listen", true)
                optClick = m.optBoolean("click", true)
                optPeerMsg = m.optBoolean("peerMsg", true)
                optP2p = m.optInt("p2p", 1)
                optCongest = m.optInt("congest")
                optGap = m.optBoolean("gap")
                optOp = m.optBoolean("op")
                optTrace = m.optInt("trace")
                optCoins = m.optBoolean("coinsOn")
                optCross = m.optInt("cross")
                notify("peers")
            }
            "log" -> {
                log.add(m.optString("line"))
                while (log.size > 500) log.removeAt(0)
                notify("log")
            }
            "msg" -> {
                msgs.add(Msg(m.optString("from"), m.optString("num"), m.optString("text"), false, m.optString("to")))
                if (readAloud) Voice.speak(ctx, (m.optString("from") + ". " + m.optString("text")).filter { it >= ' ' }.take(300), L.lang)
                playout.effect(Fx.beep(1000, 90))
                vibrate(200)
                notify("msg")
            }
            "cue" -> cueTimed(m)
            "pong" -> {}
            "sync" -> clock.add(m.optLong("c"), m.optLong("s"), System.currentTimeMillis())
            "cueack" -> notify("toast:" + L.t("cue_sent_n", m.optInt("sent"), m.optInt("online")))
            "poll" -> {
                pollCur = m
                playout.effect(Fx.beep(900, 120))
                vibrate(300)
                notify("poll")
            }
            "pollres" -> pollResult(m)
            "media" -> mediaChunk(m)
            "fx" -> myFx = m.optString("k").takeIf { it in VoiceFx.KINDS }?.let { VoiceFx(it) }
            "goto" -> gotoStep(m.optString("step"))
            "meterreq" -> {
                val id = m.optString("id"); val kind = m.optString("kind"); val secs = m.optInt("secs", 5).coerceIn(1, 30)
                Thread {
                    val v = if (kind == "noise") Meter.noise(ctx, secs) else Meter.motion(ctx, secs)
                    if (v != null) send(jo("t" to "meterval", "id" to id, "v" to v))
                }.apply { isDaemon = true; start() }
            }
            "meterres" -> if (!m.optBoolean("open", true)) {
                if (breathKind.isNotEmpty()) {
                    val v = (40 + m.optInt("avg").coerceIn(0, 100) * 215 / 100)
                    sendCue("spectators", "color", String.format("#%02x%02x%02x;8", v, v * 8 / 10, v / 2))
                }
                meterSummary = L.t("meter_result", L.t("meter_" + m.optString("kind")), m.optInt("avg"), m.optInt("max"), m.optInt("n"), m.optInt("of"))
                log.add(meterSummary)
                notify("meterfinal")
            }
            "rulesok" -> notify("toast:" + L.t("rules_saved", m.optInt("n")))
            "chainmsg" -> {
                chainCur = m
                playout.effect(Fx.beep(700, 120))
                vibrate(300)
                notify("chain")
            }
            "chainres" -> {
                val h = m.optJSONArray("hops")
                val sb = StringBuilder(L.t("chain_result_h")).append("\n").append(m.optString("orig"))
                if (h != null) for (i in 0 until h.length()) sb.append("\n→ ").append(h.optString(i))
                chainSummary = sb.toString()
                log.add(chainSummary.replace("\n", " "))
                notify("chainfinal")
            }
            "guessres" -> notify("toast:" + L.t(if (m.optBoolean("ok")) "guess_ok" else "guess_no"))
            "secretres" -> {
                chainSummary = L.t("secret_solved", m.optString("by"), m.optString("phrase"))
                log.add(chainSummary)
                notify("chainfinal")
            }
            "reportres" -> {
                reportMd = m.optString("md")
                notify("report")
            }
            "p2p" -> {
                val l = p2pLink
                val k = m.optString("key")
                val arr = m.optJSONArray("cand")
                if (l != null && k.length == 32 && arr != null) {
                    val c = ArrayList<java.net.InetSocketAddress>()
                    for (i in 0 until arr.length()) parseAddr(arr.optString(i))?.let { c.add(it) }
                    l.begin(unhex(k), c, m.optBoolean("init"))
                    ui.postDelayed({ p2pOn = l.up; notify("state") }, 1500)
                    ui.postDelayed({ p2pOn = l.up; notify("state") }, 3500)
                }
            }
            "p2pstop" -> stopP2p(false)
            "smsout" -> {
                if (smsGw) Thread { Telco.sendSms(ctx, m.optString("to"), m.optString("text")) }.start()
            }
            "smsres" -> notify("toast:" + (if (m.optBoolean("ok")) L.t("sms_sent") else L.t("sms_err_" + m.optString("why"))))
            "dialtone" -> if (dialed.isEmpty()) enter("dialtone")
            "ringback" -> enter("ringback")
            "busy" -> enter("busy")
            "congest" -> { enter("busy"); congested = true; notify("phone") }
            "nocoin" -> { enter("busy"); noCoin = true; notify("phone") }
            "coins" -> { coins = m.optInt("n", -1); notify("phone") }
            "service" -> {
                peerNumber = m.optString("num")
                peerName = m.optString("name").filter { it >= ' ' }.take(40)
                forNum = ""
                dialed.setLength(0)
                enter("talking")
                Voice.speak(ctx, m.optString("text").filter { it >= ' ' }.take(300), L.lang)
            }
            "opreq" -> {
                opReqs.removeAll { it.first == m.optInt("id") }
                if (opReqs.size < 30) opReqs.add(Triple(m.optInt("id"), m.optString("from") + " " + m.optString("fromName").filter { it >= ' ' }.take(30), m.optString("to") + " " + m.optString("toName").filter { it >= ' ' }.take(30)))
                playout.effect(Fx.beep(1200, 80)); vibrate(120)
                notify("toast:" + L.t("op_new", opReqs.size))
            }
            "opdone" -> opReqs.removeAll { it.first == m.optInt("id") }
            "socketsok" -> notify("toast:" + L.t("sock_saved", m.optInt("n")))
            "servicesok" -> notify("toast:" + L.t("svc_saved", m.optInt("n")))
            "crossres" -> notify("toast:" + L.t("cross_n", m.optInt("n")))
            "lineq" -> { lineNoise = m.optInt("level").coerceIn(0, 3); ui.removeCallbacks(crackle); if (lineNoise > 0) ui.postDelayed(crackle, 400) }
            "knock" -> {
                knockFrom = m.optString("num")
                playout.effect(Fx.click(0.6)); ui.postDelayed({ playout.effect(Fx.click(0.6)) }, 180)
                vibratePattern(longArrayOf(0, 80, 120, 80), -1)
                notify("phone")
            }
            "knocked" -> notify("toast:" + L.t("knock_sent"))
            "orch" -> {
                val sq = m.optJSONArray("seq")
                if (sq != null) for (i in 0 until minOf(sq.length(), Orch.MAX_NOTES)) {
                    val e = sq.optJSONArray(i) ?: continue
                    val f = e.optInt(1).coerceIn(50, 4000); val ms = e.optInt(2).coerceIn(20, 2000)
                    ui.postDelayed({ playout.effect(Fx.beep(f, ms, 0.5)) }, e.optLong(0).coerceIn(0L, 70000L))
                }
            }
            "orchres" -> notify("toast:" + L.t("orch_res", m.optInt("n"), m.optInt("notes")))
            "gap" -> notify("toast:" + L.t("gap_msg", m.optInt("years"), m.optInt("era")))
            "freed" -> { vibratePattern(longArrayOf(0, 200), -1); notify("toast:" + L.t("line_freed")) }
            "bill" -> { bill = m; notify("bill") }
            "bottle" -> notify("bigtext:" + L.t("bottle_from", m.optInt("show")) + "\n\n" + m.optString("text").filter { it >= ' ' }.take(200))
            "bottleask" -> notify("bottleask")
            "bottleres" -> notify("toast:" + L.t(if (m.optBoolean("ok")) "bottle_ok" else "bottle_no"))
            "wrongres" -> notify("toast:" + L.t(if (m.optBoolean("ok")) "wrong_ok" else "wrong_no"))
            "billres" -> notify("toast:" + L.t("bill_sent_n", m.optInt("n")))
            "bottlesres" -> notify("toast:" + L.t("bottles_state", m.optInt("n"), m.optInt("old"), m.optInt("show")))
            "unknown" -> enter("unknown")
            "listening" -> {
                intervening = false
                enter("listening")
            }
            "ring" -> if (ph == "idle" || ph == "busy" || ph == "unknown") {
                ringNum = m.optString("num")
                ringName = m.optString("name")
                ringParty = m.optBoolean("party")
                fake = null
                startRinging(m.optInt("pat"))
            }
            "stopring" -> if (ph == "ringing" && fake == null) enter("idle")
            "connected" -> {
                peerNumber = m.optString("peer")
                peerName = m.optString("name")
                forNum = m.optString("forNum")
                dialed.setLength(0)
                intervening = false
                enter("talking")
            }
            "ended" -> {
                stopP2p(false)
                playout.clearVoice()
                dialed.setLength(0)
                intervening = false
                val why = m.optString("why")
                if ((why == "rejected" || why == "noanswer") && ph == "ringback") enter("busy") else enter("idle")
            }
            "click" -> playout.effect(Fx.click(clickAmp(m.optInt("vol"))))
        }
    }

    private fun startRinging(pat: Int) {
        enter("ringing")
        ringer.start(era, pat)
        if (pat == 1) vibratePattern(longArrayOf(0, 400, 200, 400, 4000), 0)
        else vibratePattern(longArrayOf(0, 1300, 3700), 0)
        val who = if (ringParty || era < 1990) L.t("ring_plain") else (ringName.ifEmpty { fmtNum(ringNum) })
        Notif.showRing(ctx, L.t("notif_call"), who, L.t("answer"), L.t("reject"))
    }

    private val fakeTimeout = Runnable {
        if (ph == "ringing" && fake != null) {
            fake = null
            enter("idle")
        }
    }

    // ------------------------------------------------------------------ v1.5: ceas comun, panică, culoare, sondaj

    val clock = ClockSync()
    private val pending = java.util.concurrent.CopyOnWriteArrayList<Runnable>()
    var colorPlanNow: ColorPlan? = null
    var pollCur: JSONObject? = null
    var pollSummary = ""
    var hwPtt = false
    var meterSummary = ""
    var rulesText = ""
    var captionText = ""
    var curZone = 0
    private var lastZoneAt = 0L
    private var zoneWatch = false

    fun saveRules() {
        prefs().edit().putString("rules", rulesText).apply()
        sendRules()
    }

    fun sendRules() {
        if (role != "regie" || net == null) return
        send(jo("t" to "rules", "list" to Rules.toJson(Rules.parse(rulesText))))
    }

    fun sendMeter(kind: String, to: String) {
        send(jo("t" to "meter", "kind" to kind, "secs" to 5, "to" to to))
    }

    /** O zonă de spectacol a fost auzită (semnal sonor de poziționare); se raportează la schimbare, iar după 30 s de tăcere se iese din zonă. */
    fun zoneHeard(z: Int) {
        lastZoneAt = System.currentTimeMillis()
        if (z != curZone) { curZone = z; send(jo("t" to "zone", "z" to z)); notify("zone") }
        if (!zoneWatch) {
            zoneWatch = true
            ui.postDelayed(object : Runnable {
                override fun run() {
                    if (curZone != 0 && System.currentTimeMillis() - lastZoneAt > 30000) { curZone = 0; send(jo("t" to "zone", "z" to 0)); notify("zone") }
                    if (curZone != 0) ui.postDelayed(this, 5000) else zoneWatch = false
                }
            }, 5000)
        }
    }

    /** Ramificare: Regia sare la pasul numit (sau numerotat de la 1) din scenariu. */
    private fun gotoStep(s: String) {
        val t = s.trim()
        val i = t.toIntOrNull()?.minus(1) ?: script.indexOfFirst { it.name.equals(t, ignoreCase = true) }
        if (i != null && i in script.indices) playFrom(i)
    }

    private val syncTick = object : Runnable {
        override fun run() {
            send(jo("t" to "sync", "c" to System.currentTimeMillis()))
            ui.postDelayed(this, 60000)
        }
    }

    /** Cue cu oră comună (`at`, ora hubului): așteaptă până atunci, ca toate telefoanele să pornească odată. */
    private fun cueTimed(m: JSONObject) {
        val at = m.optLong("at", 0)
        if (at <= 0) { cue(m); return }
        val d = clock.delayFor(at, System.currentTimeMillis())
        if (d == null) return
        if (d == 0L) { cue(m); return }
        val r = object : Runnable {
            override fun run() { pending.remove(this); cue(m) }
        }
        pending.add(r)
        ui.postDelayed(r, d)
    }

    // ---- media (imagine / video / clip audio) trimise de Regie prin hub
    private val media by lazy { MediaAsm(java.io.File(ctx.cacheDir, "media")).also { it.trim(48L * 1024 * 1024) } }
    var lastMediaId = ""
    var mediaShow: Triple<String, String, Long>? = null   // tip, cale, secunde
    private var clip: android.media.MediaPlayer? = null

    private fun mediaChunk(m: JSONObject) {
        when (media.add(m)) {
            "done" -> notify("toast:" + L.t("media_ready"))
            "bad_hash", "overflow", "bad_meta", "bad_data" -> notify("toast:" + L.t("media_bad"))
        }
    }

    private fun mediaPlay(kind: String, text: String) {
        val p = text.split(";")
        val f = media.file(p[0].trim(), kind) ?: return
        val secs = p.getOrNull(1)?.trim()?.toLongOrNull()?.coerceIn(1L, 3600L) ?: 0L
        if (kind == "clip") {
            try {
                clip?.release()
                val mp = android.media.MediaPlayer()
                mp.setDataSource(f.path)
                mp.prepare()
                mp.start()
                clip = mp
                if (secs > 0) ui.postDelayed({ if (clip === mp) { try { mp.stop(); mp.release() } catch (_: Exception) {}; clip = null } }, secs * 1000)
            } catch (_: Exception) {
            }
            return
        }
        val t = Triple(kind, f.path, secs)
        mediaShow = t
        notify("media")
        if (secs > 0) ui.postDelayed({ if (mediaShow === t) { mediaShow = null; notify("media") } }, secs * 1000)
    }

    /** Regia: trimite un fișier către țintele alese, în bucăți (cel mult 8 MB), apoi memorează id‑ul pentru cue. */
    fun pushMedia(kind: String, data: ByteArray, to: List<String>) {
        if (kind !in Media.KINDS || data.isEmpty() || data.size > Media.MAX_BYTES) { notify("toast:" + L.t("media_big")); return }
        val id = Sec.pin(6).let { java.lang.Long.toString(System.nanoTime() and 0xFFFFFFFFFFL, 36) }.take(12)
        val sha = Media.sha256(data)
        Thread {
            val ch = Media.chunks(data)
            for (t in to) {
                for ((i, n, b) in ch) {
                    val o = jo("t" to "media", "to" to t, "mid" to id, "kind" to kind, "i" to i, "n" to n, "b64" to b)
                    if (i == 0) { o.put("size", data.size.toLong()); o.put("sha", sha) }
                    send(o)
                    try { Thread.sleep(12) } catch (_: Exception) {}
                }
            }
            ui.post { lastMediaId = id; notify("toast:" + L.t("media_sent", id)) }
        }.apply { isDaemon = true; start() }
    }

    // ---- OSC
    var oscOutHost = ""
    var oscOutPort = 53000
    var oscInOn = false
    var oscInPort = 8473
    private var oscOut: OscOut? = null
    private var oscIn: OscIn? = null

    fun saveOsc() {
        prefs().edit().putString("oscoh", oscOutHost).putInt("oscop", oscOutPort).putBoolean("oscin", oscInOn).putInt("oscip", oscInPort).apply()
    }

    private fun startOsc() {
        stopOsc()
        if (oscOutHost.isNotBlank()) oscOut = OscOut(oscOutHost.trim(), oscOutPort)
        if (oscInOn) {
            val i = OscIn(oscInPort, { hubPin }) { c -> ui.post { oscCmd(c) } }
            if (i.start()) oscIn = i else notify("toast:" + L.t("err_port"))
        }
    }

    private fun stopOsc() {
        oscOut?.close(); oscOut = null
        oscIn?.stop(); oscIn = null
    }

    // ---- v1.8: lanț („telefonul fără fir”), secret, raport, DMX/MIDI
    var chainCur: JSONObject? = null
    var chainSummary = ""
    var reportMd = ""
    var dmxHost = ""
    var dmxOn = false
    private var dmx: DmxOut? = null
    private var midi: MidiOut? = null

    fun saveDmx() {
        prefs().edit().putString("dmxh", dmxHost).putBoolean("dmxon", dmxOn).apply()
        dmx?.close(); dmx = null
        if (dmxOn) dmx = DmxOut(dmxHost)
    }

    fun loadDmx() {
        dmxHost = prefs().getString("dmxh", "") ?: ""
        dmxOn = prefs().getBoolean("dmxon", false)
        if (dmxOn && dmx == null) dmx = DmxOut(dmxHost)
    }

    fun chainForward(text: String) {
        val id = chainCur?.optString("id") ?: return
        send(jo("t" to "chainfwd", "id" to id, "text" to text.take(200)))
        chainCur = null
    }

    fun startChain(text: String, nums: List<String>) = send(jo("t" to "chain", "text" to text, "nums" to org.json.JSONArray(nums)))
    fun startSecret(phrase: String, to: String) = send(jo("t" to "secret", "phrase" to phrase, "to" to to))
    fun guess(text: String) = send(jo("t" to "guess", "text" to text.take(120)))
    fun requestReport() = send(jo("t" to "report"))
    fun tape(a: String, id: String = "", to: String = "all", secs: Int = 60) = send(jo("t" to "tape", "a" to a, "id" to id, "to" to to, "secs" to secs))

    private fun validTarget(t: String) = t in setOf("all", "staff", "spectators", "actors") || Regex("(num|id|grp):[A-Za-z0-9 _.-]{1,40}").matches(t)

    private fun oscCmd(c: Osc.Cmd) {
        if (role != "regie" || net == null) return
        when (c.kind) {
            "go" -> goNext()
            "stop" -> stopScript()
            "panic" -> sendCue("all", "panic", "")
            "cue" -> if (validTarget(c.to)) sendCue(c.to, c.cue, c.text)
        }
    }

    /** PANICĂ: oprește tot ce a pornit un cue, pe acest telefon. */
    fun panic() {
        for (r in pending) ui.removeCallbacks(r)
        pending.clear()
        ringer.stop()
        vibCancel()
        Voice.stop()
        playout.clearEffects()
        captionText = ""
        notify("caption")
        try { clip?.release() } catch (_: Exception) {}
        clip = null
        if (mediaShow != null) { mediaShow = null; notify("media") }
        blackoutOn = false
        colorPlanNow = null
        fake = null
        if (ph == "ringing") enter("idle")
        notify("blackout")
        notify("color")
    }

    private fun pollResult(m: JSONObject) {
        val os = m.optJSONArray("opts") ?: return
        val cs = m.optJSONArray("counts") ?: return
        val sb = StringBuilder(m.optString("q")).append("\n")
        for (i in 0 until os.length()) sb.append(os.optString(i)).append(": ").append(cs.optInt(i)).append("\n")
        sb.append(m.optInt("n")).append("/").append(m.optInt("of"))
        pollSummary = sb.toString()
        if (!m.optBoolean("open", true)) {
            log.add(pollSummary.replace("\n", " · "))
            notify("pollfinal")
        }
    }

    private fun cue(m: JSONObject) {
        val text = expandTokens(pickLang(m.optString("text"), L.lang), myName, number)
        when (m.optString("kind")) {
            "caption" -> {
                captionText = text
                notify("caption")
                val t = text
                ui.postDelayed({ if (captionText === t) { captionText = ""; notify("caption") } }, (3000L + t.length * 70L).coerceAtMost(20000L))
            }
            "image", "video", "clip" -> mediaPlay(m.optString("kind"), text)
            "morse" -> vibratePattern(Morse.pattern(text), -1)
            "house" -> {
                panic()
                vibratePattern(longArrayOf(0, 600, 200, 600, 200, 600), -1)
                val cp = colorPlan("#ffffff;" + 300)
                colorPlanNow = cp
                notify("color")
                captionText = text.ifBlank { L.t("house_default") }
                notify("caption")
            }
            "panic" -> panic()
            "color" -> {
                val cp = colorPlan(text)
                colorPlanNow = cp
                notify("color")
                if (cp != null) ui.postDelayed({ if (colorPlanNow === cp) { colorPlanNow = null; notify("color") } }, cp.ms)
            }
            "text" -> {
                msgs.add(Msg(L.t("role_regie"), m.optString("from"), text, false, "all"))
                vibrate(500)
                notify("msg")
                notify("bigtext:$text")
            }
            "vibrate" -> vibrate(text.toLongOrNull() ?: 800L)
            "ring" -> {
                ringer.start(era, 0)
                vibratePattern(longArrayOf(0, 1300, 3700), 0)
                ui.postDelayed({
                    if (ph != "ringing") {
                        ringer.stop()
                        vibCancel()
                    }
                }, 8000)
            }
            "flash" -> torch(text.toLongOrNull() ?: 1500L)
            "speaker" -> changeSpeaker(text == "1")
            "era" -> applyEraCue(text)
            "contact" -> {
                val i = text.indexOf(';')
                if (i > 0) addContact(text.substring(0, i).trim(), text.substring(i + 1).filter { it.isDigit() })
            }
            "say" -> Voice.speak(ctx, text, L.lang)
            "realcall" -> Telco.dial(ctx, text.trim())
            "sound" -> playout.effect(Fx.preset(text.trim()))
            "blackout" -> {
                val i = text.indexOf(';')
                blackoutOn = (if (i >= 0) text.substring(0, i) else text).trim() == "1"
                blackoutText = if (i >= 0) text.substring(i + 1) else ""
                notify("blackout")
            }
            "fakecall" -> {
                if (ph != "idle") return
                val p = text.split(";")
                val nm = p.getOrElse(0) { "?" }.trim()
                val num = p.getOrElse(1) { "" }.filter { it.isDigit() }
                val say = p.drop(2).joinToString(";").trim()
                fake = Fake(nm, num, say)
                ringNum = num
                ringName = nm
                ringParty = false
                startRinging(0)
                ui.removeCallbacks(fakeTimeout)
                ui.postDelayed(fakeTimeout, 30000)
            }
        }
    }

    // ------------------------------------------------------------------ telefon

    private val autoDial = Runnable { if (ph == "dialing") placeCall() }

    /** Pârâituri pe linie cât timp regia ține zgomotul pornit (doar în convorbire). */
    private val crackle: Runnable = object : Runnable {
        override fun run() {
            if (lineNoise <= 0 || net == null) return
            if ((ph == "talking" || ph == "listening") && Math.random() < 0.25 * lineNoise) playout.effect(Fx.click(0.08 + 0.1 * lineNoise * Math.random()))
            ui.postDelayed(this, 220)
        }
    }

    /** „Sala care respiră”: la fiecare 8 s măsoară zgomotul sau mișcarea sălii și potrivește lumina ecranelor după rezultat. */
    private val breath: Runnable = object : Runnable {
        override fun run() {
            if (breathKind.isEmpty() || net == null || role != "regie") { breathKind = ""; return }
            sendMeter(breathKind, "spectators")
            ui.postDelayed(this, 8000)
        }
    }

    fun setBreath(kind: String) {
        ui.removeCallbacks(breath)
        breathKind = kind
        if (kind.isNotEmpty()) ui.post(breath)
    }

    /** „958; Ora exactă; Ora exactă este {time}” pe fiecare rând. */
    fun sendServices(text: String) {
        servicesText = text
        val arr = org.json.JSONArray()
        for (l in text.lines()) {
            val p = l.split(";", limit = 3).map { it.trim() }
            if (p.size == 3) arr.put(jo("num" to p[0], "name" to p[1], "text" to p[2]))
        }
        send(jo("t" to "services", "list" to arr))
    }

    fun knock() = send(jo("t" to "knock"))
    fun yieldLine() = send(jo("t" to "yield"))
    fun sendBottle(text: String) = send(jo("t" to "bottle", "text" to text.take(200)))

    /** Factura telefonică de la final, ca text simplu. */
    fun billText(): String {
        val m = bill ?: return ""
        fun dur(s: Int) = (s / 60).toString() + ":" + String.format("%02d", s % 60)
        val sb = StringBuilder()
        sb.append(L.t("bill_title")).append(" · ").append(era).append('\n')
        sb.append(L.t("bill_sub", fmtNum(m.optString("number")), m.optInt("show"))).append("\n────────────\n")
        val arr = m.optJSONArray("items")
        if (arr == null || arr.length() == 0) sb.append(L.t("bill_none")).append('\n')
        else for (i in 0 until arr.length()) {
            val o = arr.optJSONObject(i) ?: continue
            val sign = when (o.optString("k")) { "out" -> "→"; "in" -> "←"; "listen" -> "👂"; "missed" -> "✕"; else -> "…" }
            val nm = o.optString("name").filter { it >= ' ' }.take(24)
            sb.append(sign).append(' ').append(fmtNum(o.optString("n"))).append(if (nm.isNotEmpty() && Era.kind(era) != Era.ROTARY) " $nm" else "")
            if (o.optInt("s") > 0) sb.append("  ").append(dur(o.optInt("s")))
            sb.append('\n')
        }
        sb.append("────────────\n").append(L.t("bill_total", dur(m.optInt("total")))).append('\n')
        sb.append(L.t("bill_rep", m.optInt("nl"), m.optInt("nk"), m.optInt("ny")))
        return sb.toString()
    }

    fun enter(s: String) {
        ph = s
        if (s != "busy") { congested = false; noCoin = false }
        if (s == "idle") knockFrom = ""
        playout.tone = when (s) {
            "dialtone" -> Tones.DIAL
            "ringback" -> Tones.RINGBACK
            "busy" -> Tones.BUSY
            "unknown" -> Tones.UNKNOWN
            else -> null
        }
        if (s != "ringing") {
            ringer.stop()
            vibCancel()
            Notif.cancel(ctx)
        }
        if (s == "idle") {
            fake = null
            Voice.stop()
        }
        updateMic()
        notify("phone")
    }

    fun resetPhone() {
        ui.removeCallbacks(autoDial)
        ui.removeCallbacks(fakeTimeout)
        ph = "idle"
        fake = null
        dialed.setLength(0)
        intervening = false
        pttMode = -1
        playout.tone = null
        ringer.stop()
        vibCancel()
        Voice.stop()
        if (inited) Notif.cancel(ctx)
        mic.stop()
        playout.clearVoice()
    }

    private fun updateMic() {
        val want = when {
            pttMode > 0 -> pttMode
            fake == null && (ph == "talking" || (ph == "listening" && intervening)) -> 0
            else -> -1
        }
        if (want < 0) {
            mic.stop()
        } else {
            micMode = want
            if (hasMic()) mic.start() else notify("toast:" + L.t("err_mic"))
        }
    }

    fun ptt(mode: Int, down: Boolean) {
        pttMode = if (down) mode else -1
        updateMic()
        notify("ptt")
    }

    /** Receptorul: răspunde dacă sună, ridică dacă e închis, altfel închide. */
    fun lift() {
        val f = fake
        if (ph == "ringing" && f != null) {
            ui.removeCallbacks(fakeTimeout)
            send(jo("t" to "offhook"))
            peerNumber = f.num
            peerName = f.name
            forNum = ""
            enter("talking")
            if (f.text.isNotEmpty()) Voice.speak(ctx, f.text, L.lang)
            return
        }
        if (!connected) {
            notify("toast:" + L.t("err_conn"))
            return
        }
        when (ph) {
            "ringing" -> send(jo("t" to "answer"))
            "idle" -> send(jo("t" to "offhook"))
            else -> hang()
        }
    }

    fun hang() {
        ui.removeCallbacks(autoDial)
        ui.removeCallbacks(fakeTimeout)
        send(jo("t" to "onhook"))
        dialed.setLength(0)
        intervening = false
        playout.clearVoice()
        enter("idle")
    }

    fun digit(ch: Char) {
        val ok = ph == "dialtone" || ph == "dialing" || (era >= 2000 && ph == "idle")
        if (!ok || dialed.length >= 12) return
        if (ph == "dialtone") {
            playout.tone = null
            ph = "dialing"
        }
        dialed.append(ch)
        if (era in 1990..1999) playout.effect(Fx.dtmf(ch))
        else if (era >= 2000) playout.effect(Fx.beep(800, 40))
        ui.removeCallbacks(autoDial)
        if (era < 2000) ui.postDelayed(autoDial, 3500)
        notify("phone")
    }

    fun backspace() {
        if (dialed.isNotEmpty() && (ph == "dialing" || ph == "idle")) {
            dialed.setLength(dialed.length - 1)
            notify("phone")
        }
    }

    fun placeCall() {
        ui.removeCallbacks(autoDial)
        val n = dialed.toString()
        if (n.isEmpty()) return
        if (!connected) {
            notify("toast:" + L.t("err_conn"))
            return
        }
        if (ph == "idle") send(jo("t" to "offhook"))
        else if (ph != "dialtone" && ph != "dialing") return
        send(jo("t" to "dial", "number" to n))
        playout.tone = null
        ph = "dialing"
        notify("phone")
    }

    fun callNumber(n: String) {
        if (ph == "idle" || ph == "dialtone" || ph == "dialing") {
            dialed.setLength(0)
            dialed.append(n)
            placeCall()
        } else {
            notify("toast:" + L.t("err_busy_line"))
        }
    }

    fun toggleIntervene() {
        intervening = !intervening
        send(jo("t" to "intervene", "on" to intervening))
        updateMic()
        notify("phone")
    }

    // ------------------------------------------------------------------ mesaje, contacte, regie

    fun sendMsg(to: String, text: String) {
        if (text.isBlank()) return
        send(jo("t" to "msg", "to" to to, "text" to text))
        msgs.add(Msg(myName, number, text, true, to))
        notify("msg")
    }

    fun addContact(n: String, num: String) {
        if (n.isBlank() || num.isBlank()) return
        contacts.removeAll { it.second == num }
        contacts.add(Pair(n, num))
        saveContacts()
        notify("contacts")
    }

    /** Cue primit prin aer (lumină/sunet/vibrații), deja autentificat de AirLink. */
    fun airCue(kind: String, text: String) {
        ui.post { cue(jo("kind" to kind, "text" to text, "from" to L.t("role_regie"))) }
    }

    fun sendCue(to: String, kind: String, text: String) {
        if (kind == "poll") {
            // „întrebare;opțiune;opțiune…”
            val p = text.split(";").map { it.trim() }.filter { it.isNotEmpty() }
            if (p.size >= 3) send(jo("t" to "poll", "to" to to, "q" to p[0], "opts" to org.json.JSONArray(p.drop(1).take(6))))
            return
        }
        if (kind == "pollend") { send(jo("t" to "pollend")); return }
        val (delay, body1) = parseAt(text)
        val wm = Regex("^~(\\d{1,4});").find(body1)
        val wave = wm?.groupValues?.get(1)?.toInt() ?: 0
        val body0 = if (wm != null) body1.substring(wm.value.length) else body1
        if (kind == "dmx" || kind == "midi") {
            // ieșiri locale ale Regiei, nu trec prin hub
            val ok = if (kind == "dmx") DmxCmd.parse(body0)?.let { c -> dmx?.go(c); dmx != null } ?: false
            else Midi.encode(body0)?.let { b -> (midi ?: MidiOut(ctx).also { midi = it }).send(b) } ?: false
            notify("toast:" + L.t(if (ok) "out_ok" else "out_fail"))
            return
        }
        val body = if (kind in Media.KINDS && body0.isBlank()) lastMediaId else body0
        oscOut?.send(Osc.encode("/cuplaj/cue", to, kind, body))
        val o = jo("t" to "cue", "to" to to, "kind" to kind, "text" to body, "id" to Integer.toHexString((System.nanoTime() and 0xFFFFFF).toInt()))
        if (delay > 0) o.put("at", clock.hubNow(System.currentTimeMillis()) + delay)
        if (wave > 0) o.put("wave", wave)
        send(o)
        if (kind == "panic") panic()
    }

    fun vote(opt: Int) {
        val id = pollCur?.optString("id") ?: return
        send(jo("t" to "vote", "id" to id, "o" to opt))
    }

    // ------------------------------------------------------------------ scenariu

    private fun saveScript() {
        prefs().edit().putString("script", scriptJson()).apply()
    }

    fun scriptJson(): String {
        val a = JSONArray()
        for (s in script) a.put(jo("name" to s.name, "to" to s.to, "kind" to s.kind, "text" to s.text, "delay" to s.delay))
        return a.toString(1)
    }

    fun loadScript(s: String): Boolean {
        return try {
            val a = JSONArray(s)
            val l = ArrayList<Step>()
            for (i in 0 until a.length()) {
                val o = a.getJSONObject(i)
                l.add(Step(o.optString("name"), o.optString("to", "all"), o.optString("kind", "text"), o.optString("text"), o.optInt("delay")))
            }
            script.clear()
            script.addAll(l)
            cursor = 0
            true
        } catch (_: Exception) {
            false
        }
    }

    fun importScript(s: String): Boolean {
        val ok = loadScript(s)
        if (ok) {
            saveScript()
            notify("script")
        }
        return ok
    }

    fun addStep(s: Step) {
        script.add(s)
        saveScript()
        notify("script")
    }

    fun removeStep(i: Int) {
        if (i in script.indices) {
            script.removeAt(i)
            if (cursor > script.size) cursor = script.size
            saveScript()
            notify("script")
        }
    }

    fun moveStep(i: Int, d: Int) {
        val j = i + d
        if (i in script.indices && j in script.indices) {
            val t = script[i]
            script[i] = script[j]
            script[j] = t
            saveScript()
            notify("script")
        }
    }

    fun runStep(s: Step) {
        if (s.kind == "msg") {
            sendMsg(s.to, s.text)
        } else {
            sendCue(s.to, s.kind, s.text)
            if (s.kind == "era" && s.to == "all") applyEraCue(s.text)
        }
    }

    fun goNext() {
        if (cursor in script.indices) {
            runStep(script[cursor])
            cursor++
            notify("script")
        }
    }

    private val playRun = Runnable { stepTimer(nextStep) }

    fun playFrom(i: Int) {
        if (i !in script.indices) return
        playing = true
        stepTimer(i)
    }

    private fun stepTimer(i: Int) {
        if (!playing || i !in script.indices) {
            playing = false
            notify("script")
            return
        }
        runStep(script[i])
        cursor = i + 1
        notify("script")
        if (cursor >= script.size) {
            playing = false
            notify("script")
            return
        }
        nextStep = cursor
        ui.postDelayed(playRun, script[cursor].delay * 1000L)
    }

    fun stopScript() {
        playing = false
        ui.removeCallbacks(playRun)
        notify("script")
    }

    // ------------------------------------------------------------------ rețea: P2P, SIP, SMS

    fun netIcon(): String = when (Telco.netKind(ctx)) {
        "wifi" -> " · Wi‑Fi"
        "mobile" -> " · 📱"
        else -> ""
    }

    private fun setupP2p(tok: String) {
        if (role == "regie" || tok.isEmpty()) return
        try {
            var l = p2pLink
            if (l == null) {
                l = P2pLink { pcm ->
                    val b = ByteArray(pcm.size + 1)
                    b[0] = 255.toByte()
                    System.arraycopy(pcm, 0, b, 1, pcm.size)
                    playout.feed(255, b, 1)
                }
                p2pLink = l
            }
            val (h, p) = parseHostPort(curTarget)
            Thread {
                try {
                    l.registerAt(java.net.InetSocketAddress(java.net.InetAddress.getByName(h), p + P2P_PORT_OFFSET), deviceId, tok)
                    ui.post { send(jo("t" to "udp", "lan" to l.lanCandidate(localIps()))) }
                } catch (_: Exception) {
                }
            }.start()
        } catch (_: Exception) {
        }
    }

    fun stopP2p(closeSocket: Boolean) {
        p2pOn = false
        p2pLink?.end()
        if (closeSocket) {
            p2pLink?.close()
            p2pLink = null
        }
    }

    private fun startSip(keyStr: String) {
        val cfg = SipConfig(sipHost.trim(), sipPort, sipUser.trim(), sipPass, sipDomain.trim(), sipInbound.trim().ifEmpty { "100" }, "", PORT, hubPin, keyStr, 900, room)
        val g = SipGateway(cfg) { s -> ui.post { log.add("SIP: $s"); notify("log") } }
        sipGw = g
        Thread {
            try {
                g.start()
            } catch (e: Exception) {
                ui.post { notify("toast:" + L.t("sip_err")) }
            }
        }.start()
    }

    private fun stopSip() {
        try {
            sipGw?.stop()
        } catch (_: Exception) {
        }
        sipGw = null
    }

    fun sendSms(to: String, text: String) {
        if (text.isBlank()) return
        send(jo("t" to "sms", "to" to to, "text" to text))
    }

    fun onSmsReceived(from: String, text: String) {
        if (smsGw && connected && role == "regie") send(jo("t" to "smsin", "from" to from, "text" to text))
    }

    // ------------------------------------------------------------------ vibrații, bliț

    @Suppress("DEPRECATION")
    private fun vib(): Vibrator? = try {
        ctx.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    } catch (_: Exception) {
        null
    }

    @Suppress("DEPRECATION")
    fun vibrate(ms: Long) {
        val v = vib() ?: return
        try {
            if (Build.VERSION.SDK_INT >= 26) v.vibrate(VibrationEffect.createOneShot(ms, VibrationEffect.DEFAULT_AMPLITUDE))
            else v.vibrate(ms)
        } catch (_: Exception) {
        }
    }

    @Suppress("DEPRECATION")
    fun vibratePattern(p: LongArray, repeat: Int) {
        val v = vib() ?: return
        try {
            if (Build.VERSION.SDK_INT >= 26) v.vibrate(VibrationEffect.createWaveform(p, repeat))
            else v.vibrate(p, repeat)
        } catch (_: Exception) {
        }
    }

    fun vibCancel() {
        try {
            vib()?.cancel()
        } catch (_: Exception) {
        }
    }

    fun torch(ms: Long) {
        try {
            val cm = ctx.getSystemService(Context.CAMERA_SERVICE) as CameraManager
            var id: String? = null
            for (c in cm.cameraIdList) {
                if (cm.getCameraCharacteristics(c).get(CameraCharacteristics.FLASH_INFO_AVAILABLE) == true) {
                    id = c
                    break
                }
            }
            val cid = id ?: return
            cm.setTorchMode(cid, true)
            ui.postDelayed({
                try {
                    cm.setTorchMode(cid, false)
                } catch (_: Exception) {
                }
            }, ms.coerceIn(100L, 30000L))
        } catch (_: Exception) {
        }
    }
}
