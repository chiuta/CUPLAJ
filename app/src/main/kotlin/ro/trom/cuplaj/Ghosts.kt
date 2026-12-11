package ro.trom.cuplaj

import java.net.Socket
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicInteger

/**
 * Sala-fantomă: telefoane simulate care intră în hubul propriu (127.0.0.1) ca spectatori,
 * își sună unele pe altele, răspund, închid, votează, schimbă zona și trimit audio de liniște.
 * Servește la repetiții și la proba de încărcare fără 40 de telefoane.
 */
class Ghosts(private val port: Int, private val pin: String, private val room: String) {
    @Volatile private var run = false
    @Volatile private var gen = 0
    private val numbers = CopyOnWriteArrayList<String>()
    private val conns = CopyOnWriteArrayList<Conn>()
    val dials = AtomicInteger()
    val answers = AtomicInteger()
    val votes = AtomicInteger()
    val joined = AtomicInteger()
    private val rnd = java.util.Random()

    val running: Boolean get() = run

    /** Pornește n fantome (1..60); apelurile repetate nu adaugă peste 60. */
    fun start(n: Int) {
        run = true
        val my = gen
        val k = n.coerceIn(1, 60 - conns.size.coerceAtMost(60))
        for (i in 0 until k) Thread { one(conns.size + i, my) }.apply { isDaemon = true; start() }
    }

    fun stop() {
        run = false
        gen++
        for (c in conns) try { c.close() } catch (_: Exception) {}
        conns.clear(); numbers.clear()
    }

    private fun one(idx: Int, my: Int) {
        try {
            val s = Socket("127.0.0.1", port)
            val c = Conn(SocketChan(s), null, false)
            c.startWriter()
            val id = "ghost-" + (1000 + idx) + "-" + rnd.nextInt(1000000)
            c.sendJson(jo("t" to "hello", "id" to id, "name" to "Fantoma " + (idx + 1), "role" to "spectator", "pin" to pin, "room" to room, "tok" to ""))
            conns.add(c)
            var mine = ""
            var inCall = false
            var ringing = false
            var nextAct = System.currentTimeMillis() + 1500 + rnd.nextInt(4000)
            var hangAt = 0L
            var giveUp = 0L
            val reader = Thread {
                try {
                    while (run && gen == my) {
                        val f = c.readFrame()
                        if (f.type != T_JSON) continue
                        val m = parseJson(f)
                        when (m.optString("t")) {
                            "welcome" -> { mine = m.optString("number"); numbers.add(mine); joined.incrementAndGet() }
                            "ring" -> { ringing = true; nextAct = System.currentTimeMillis() + 800 + rnd.nextInt(2500) }
                            "stopring", "ended", "busy", "unknown", "congest", "nocoin" -> { ringing = false; inCall = false; hangAt = 0 }
                            "connected" -> { inCall = true; ringing = false; giveUp = 0; hangAt = System.currentTimeMillis() + 4000 + rnd.nextInt(9000) }
                            "poll" -> if (rnd.nextInt(10) < 8) {
                                val n = m.optJSONArray("opts")?.length() ?: 0
                                if (n > 0) { c.sendJson(jo("t" to "vote", "id" to m.optString("id"), "o" to rnd.nextInt(n))); votes.incrementAndGet() }
                            }
                        }
                    }
                } catch (_: Exception) {}
            }
            reader.isDaemon = true; reader.start()
            while (run && gen == my) {
                Thread.sleep(250)
                val now = System.currentTimeMillis()
                if (inCall) {
                    c.send(Frame(T_AUDIO, ByteArray(321)))
                    if (hangAt in 1..now) { c.sendJson(jo("t" to "hangup")); inCall = false; hangAt = 0; nextAct = now + 2000 + rnd.nextInt(8000) }
                } else if (giveUp in 1..now) {
                    c.sendJson(jo("t" to "hangup")); giveUp = 0; nextAct = now + 3000
                } else if (now >= nextAct && mine.isNotEmpty()) {
                    if (ringing) { c.sendJson(jo("t" to "answer")); answers.incrementAndGet(); ringing = false; nextAct = now + 3000 }
                    else {
                        val r = rnd.nextInt(10)
                        if (r < 7 && numbers.size > 1) {
                            val to = numbers[rnd.nextInt(numbers.size)]
                            if (to != mine) { c.sendJson(jo("t" to "dial", "number" to to)); dials.incrementAndGet(); giveUp = now + 20000 }
                        } else c.sendJson(jo("t" to "zone", "z" to rnd.nextInt(6)))
                        nextAct = now + 2500 + rnd.nextInt(7000)
                    }
                }
            }
        } catch (_: Exception) {}
    }
}
