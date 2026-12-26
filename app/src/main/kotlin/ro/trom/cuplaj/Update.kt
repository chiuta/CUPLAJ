package ro.trom.cuplaj

import org.json.JSONArray
import java.io.IOException
import java.net.ConnectException
import java.net.HttpURLConnection
import java.net.NoRouteToHostException
import java.net.SocketTimeoutException
import java.net.URL
import java.net.UnknownHostException

/**
 * Verificarea de versiune, doar la cerere (butonul din „Despre”).
 * Doar citește lista de lansări de pe GitHub: nu descarcă și nu instalează nimic.
 */
object Update {
    const val PAGE = "https://github.com/chiuta/CUPLAJ/releases"
    const val RELEASES = "https://api.github.com/repos/chiuta/CUPLAJ/releases?per_page=20"
    const val TAGS = "https://api.github.com/repos/chiuta/CUPLAJ/tags?per_page=30"

    sealed class Result {
        data class Newer(val version: String) : Result()
        object Latest : Result()
        data class Failed(val why: String, val offline: Boolean) : Result()
    }

    /** `v1.2.3`, `1.2.3-alpha.10`; etichetele care nu arată a versiune (ex. `engine-v2`) dau null. */
    class Version private constructor(private val core: List<Long>, private val pre: List<String>) : Comparable<Version> {
        override fun compareTo(other: Version): Int {
            for (i in 0 until maxOf(core.size, other.core.size)) {
                val c = core.getOrElse(i) { 0L }.compareTo(other.core.getOrElse(i) { 0L })
                if (c != 0) return c
            }
            // versiunea finală (fără sufix) e mai nouă decât prerelease-urile ei
            if (pre.isEmpty() || other.pre.isEmpty()) return (if (pre.isEmpty()) 1 else 0) - (if (other.pre.isEmpty()) 1 else 0)
            for (i in 0 until minOf(pre.size, other.pre.size)) {
                val a = pre[i].toLongOrNull()
                val b = other.pre[i].toLongOrNull()
                val c = when {
                    a != null && b != null -> a.compareTo(b)
                    a != null -> -1
                    b != null -> 1
                    else -> pre[i].compareTo(other.pre[i])
                }
                if (c != 0) return c
            }
            return pre.size.compareTo(other.pre.size)
        }

        companion object {
            private val FORM = Regex("""v?(\d+(?:\.\d+)*)(?:-([0-9A-Za-z.-]+))?(?:\+[0-9A-Za-z.-]+)?""")

            fun parse(tag: String): Version? {
                val m = FORM.matchEntire(tag.trim()) ?: return null
                val core = m.groupValues[1].split('.').map { it.toLongOrNull() ?: return null }
                val pre = m.groupValues[2].let { if (it.isEmpty()) emptyList() else it.split('.') }
                return Version(core, pre)
            }
        }
    }

    /** Eticheta cu versiunea cea mai mare (inclusiv prerelease); ciornele sunt sărite. */
    fun newest(json: String, field: String): String? {
        val a = JSONArray(json)
        var best: String? = null
        var bestV: Version? = null
        for (i in 0 until a.length()) {
            val o = a.optJSONObject(i) ?: continue
            if (o.optBoolean("draft")) continue
            val tag = o.optString(field)
            val v = Version.parse(tag) ?: continue
            if (bestV == null || v > bestV) {
                best = tag
                bestV = v
            }
        }
        return best
    }

    /** Blocant: se apelează de pe un fir separat. */
    fun check(current: String, fetch: (String) -> String = ::httpGet): Result = try {
        val tag = newest(fetch(RELEASES), "tag_name") ?: newest(fetch(TAGS), "name")
        val there = tag?.let { Version.parse(it) }
        val here = Version.parse(current)
        when {
            tag == null || there == null || here == null -> Result.Failed("?", false)
            there > here -> Result.Newer(tag.removePrefix("v"))
            else -> Result.Latest
        }
    } catch (e: Exception) {
        val offline = e is UnknownHostException || e is ConnectException || e is NoRouteToHostException || e is SocketTimeoutException
        Result.Failed(e.message ?: e.javaClass.simpleName, offline)
    }

    private fun httpGet(url: String): String {
        val c = URL(url).openConnection() as HttpURLConnection
        try {
            c.connectTimeout = 8000
            c.readTimeout = 8000
            c.setRequestProperty("User-Agent", "CUPLAJ/$VERSION")
            c.setRequestProperty("Accept", "application/vnd.github+json")
            if (c.responseCode != 200) throw IOException("HTTP ${c.responseCode}")
            return c.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
        } finally {
            c.disconnect()
        }
    }
}
