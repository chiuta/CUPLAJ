package ro.trom.cuplaj

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException
import java.net.UnknownHostException

/** Comparare de versiuni și citirea răspunsului GitHub, cu date fixe; fără rețea. */
class UpdateTest {
    private fun v(s: String) = Update.Version.parse(s)!!

    private val releases = """[
        {"tag_name":"engine-v9.9.9","draft":false,"prerelease":false},
        {"tag_name":"v3.0.0","draft":true,"prerelease":false},
        {"tag_name":"v2.0.0-alpha.9","draft":false,"prerelease":true},
        {"tag_name":"v2.0.0-alpha.10","draft":false,"prerelease":true},
        {"tag_name":"v1.10.0","draft":false,"prerelease":true}
    ]"""

    @Test fun versionOrder() {
        assertTrue(v("v1.10.0") > v("1.9.1"))
        assertTrue(v("2.0.0-alpha.10") > v("2.0.0-alpha.9"))
        assertTrue(v("2.0.0") > v("2.0.0-rc.1"))
        assertTrue(v("2.0.0-beta") > v("2.0.0-alpha.10"))
        assertTrue(v("1.0.0-alpha.1") > v("1.0.0-alpha"))
        assertEquals(0, v("v1.2").compareTo(v("1.2.0+build.5")))
        assertNull(Update.Version.parse("engine-v2.0"))
        assertNull(Update.Version.parse("latest"))
    }

    @Test fun newestSkipsDraftsAndOtherTagsButKeepsPrereleases() {
        assertEquals("v2.0.0-alpha.10", Update.newest(releases, "tag_name"))
        assertNull(Update.newest("[]", "tag_name"))
    }

    @Test fun outcomes() {
        assertEquals(Update.Result.Newer("2.0.0-alpha.10"), Update.check("1.15.0") { releases })
        assertEquals(Update.Result.Latest, Update.check("2.0.0") { releases })
        // fără lansări: se uită la etichete
        val tags = """[{"name":"v1.16.0"},{"name":"nightly"}]"""
        assertEquals(Update.Result.Newer("1.16.0"), Update.check("1.15.0") { url -> if (url == Update.TAGS) tags else "[]" })
        assertTrue((Update.check("1.15.0") { throw UnknownHostException("api.github.com") } as Update.Result.Failed).offline)
        assertEquals(Update.Result.Failed("HTTP 403", false), Update.check("1.15.0") { throw IOException("HTTP 403") })
        assertTrue(Update.check("1.15.0") { "{\"message\":\"rate limit\"}" } is Update.Result.Failed)
    }
}
