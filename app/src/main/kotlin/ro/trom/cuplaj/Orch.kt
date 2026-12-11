package ro.trom.cuplaj

import kotlin.math.pow
import kotlin.math.roundToInt

/** Orchestra de sonerii: o melodie împărțită între telefoane, fiecare cântă doar notele lui. */
object Orch {
    const val MAX_NOTES = 32
    private val BASE = mapOf('C' to 0, 'D' to 2, 'E' to 4, 'F' to 5, 'G' to 7, 'A' to 9, 'B' to 11)

    /** "C4 E4 G4 - C5" → frecvențe (Hz); 0 = pauză. Nota: literă, # sau b opțional, octavă 2..7 (implicit 4). */
    fun parse(text: String): List<Int> {
        val out = ArrayList<Int>()
        for (tok in text.trim().split(Regex("[\\s,;]+"))) {
            if (tok.isEmpty() || out.size >= MAX_NOTES) continue
            if (tok == "-" || tok == "_") { out.add(0); continue }
            val b = BASE[tok[0].uppercaseChar()] ?: continue
            var semi = b
            var i = 1
            if (i < tok.length && tok[i] == '#') { semi++; i++ } else if (i < tok.length && tok[i] == 'b') { semi--; i++ }
            val oct = if (i < tok.length) (tok.substring(i).toIntOrNull() ?: continue) else 4
            if (oct !in 2..7) continue
            val midi = 12 * (oct + 1) + semi
            out.add((440.0 * 2.0.pow((midi - 69) / 12.0)).roundToInt())
        }
        return out
    }

    /** Partea telefonului cu indexul idx din n: notele i, i+n, … cu întârzierea lor. Fiecare element: [întârziere ms, Hz, durată ms]. */
    fun part(freqs: List<Int>, idx: Int, n: Int, stepMs: Int): List<IntArray> {
        val out = ArrayList<IntArray>()
        if (n <= 0) return out
        for (i in freqs.indices) if (i % n == idx && freqs[i] > 0) out.add(intArrayOf(i * stepMs, freqs[i], (stepMs * 9 / 10).coerceAtLeast(80)))
        return out
    }
}
