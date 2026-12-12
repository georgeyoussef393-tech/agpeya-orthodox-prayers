package com.example.data.model

import com.example.localization.AppLanguage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AgpeyaBookStoreTest {

    @Test
    fun bookStoreLoadsAllPsalmsAndSections() {
        val psalmKeys = AgpeyaBookStore.allPsalmKeys()
        val sectionKeys = AgpeyaBookStore.allSectionKeys()

        assertEquals("Expected 78 unique Coptic Agpeya psalms", 78, psalmKeys.size)
        assertEquals("Expected 49 liturgical sections", 49, sectionKeys.size)

        psalmKeys.forEach { key ->
            val psalm = AgpeyaBookStore.getPsalm(key)
            val minLen = if (key == "116") 80 else 120 // Psalm 116 is 2 verses (shortest psalm in Bible)
            assertTrue("Psalm $key Arabic title blank", psalm.titleAr.isNotBlank())
            assertTrue("Psalm $key English title blank", psalm.titleEn.isNotBlank())
            assertTrue("Psalm $key Arabic content too short (${psalm.contentAr.length})", psalm.contentAr.length >= minLen)
            assertTrue("Psalm $key English content too short (${psalm.contentEn.length})", psalm.contentEn.length >= minLen)
            assertFalse("Psalm $key Arabic contains truncation ellipsis", psalm.contentAr.contains("..."))
            assertFalse("Psalm $key English contains truncation ellipsis", psalm.contentEn.contains("..."))
        }

        val sectionsWithOurFatherCue = setOf("common_trisagion", "common_kyrie_holy")
        sectionKeys.forEach { key ->
            val section = AgpeyaBookStore.getSection(key)
            assertTrue("Section $key Arabic content blank", section.contentAr.isNotBlank())
            assertTrue("Section $key English content blank", section.contentEn.isNotBlank())
            if (key !in sectionsWithOurFatherCue) {
                assertFalse("Section $key Arabic contains truncation ellipsis", section.contentAr.contains("..."))
                assertFalse("Section $key English contains truncation ellipsis", section.contentEn.contains("..."))
            }
        }
    }

    @Test
    fun allEightCanonicalHoursBuildCompleteUnabridgedSections() {
        val expectedPsalmCounts = mapOf(
            PrayerId.PRIME to 19,
            PrayerId.TERCE to 12,
            PrayerId.SEXT to 12,
            PrayerId.NONE to 12,
            PrayerId.VESPERS to 12,
            PrayerId.COMPLINE to 12,
            PrayerId.VEIL to 29,
            PrayerId.MIDNIGHT to 31
        )

        for (prayerId in PrayerId.entries) {
            for (lang in listOf(AppLanguage.ARABIC, AppLanguage.ENGLISH)) {
                val sections = AgpeyaHourDetails.getFullPrayerSections(prayerId, lang)
                assertTrue("$prayerId ($lang) returned empty sections", sections.isNotEmpty())

                val ids = sections.map { it.id }
                assertEquals(
                    "$prayerId ($lang) has duplicate section IDs",
                    ids.size,
                    ids.toSet().size
                )

                sections.forEach { item ->
                    assertTrue("${item.id} titleAr blank", item.titleAr.isNotBlank())
                    assertTrue("${item.id} titleEn blank", item.titleEn.isNotBlank())
                    assertTrue("${item.id} contentAr blank", item.contentAr.isNotBlank())
                    assertTrue("${item.id} contentEn blank", item.contentEn.isNotBlank())
                    val isLiturgicalOurFatherCue = item.id.contains("trisagion") || item.id.contains("kyrie")
                    if (!isLiturgicalOurFatherCue) {
                        assertFalse("${item.id} contentAr truncated", item.contentAr.contains("..."))
                        assertFalse("${item.id} contentEn truncated", item.contentEn.contains("..."))
                    }
                }

                val psalmCount = sections.count { it.id.contains("_psalm_") }
                assertEquals(
                    "Unexpected psalm count for $prayerId ($lang)",
                    expectedPsalmCounts[prayerId],
                    psalmCount
                )
            }
        }
    }

    @Test
    fun greatPsalm118AndChurchWordingAreUnabridged() {
        val psalm118 = AgpeyaBookStore.getPsalm("118")
        assertTrue("Psalm 118 AR should be full 22 parts (>8000 chars)", psalm118.contentAr.length > 8000)
        assertTrue("Psalm 118 EN should be full 22 parts (>12000 chars)", psalm118.contentEn.length > 12000)
        assertTrue("Psalm 118 AR should end with Alleluia", psalm118.contentAr.contains("هلليلويا"))

        val psalm50 = AgpeyaBookStore.getPsalm("50")
        assertTrue(psalm50.contentAr.contains("ارحمني يا الله كعظيم رحمتك"))
        assertTrue(psalm50.contentEn.contains("Have mercy upon me, O God"))

        val psalm1 = AgpeyaBookStore.getPsalm("1")
        assertTrue(psalm1.contentAr.contains("طوبى للرجل الذي لم يسلك في مشورة المنافقين"))
        assertTrue(psalm1.contentEn.contains("Blessed is the man who has not walked"))
    }
}
