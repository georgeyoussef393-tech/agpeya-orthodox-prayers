package com.example.data.model

import com.example.localization.AppLanguage

/**
 * Complete unabridged liturgical text of the Eleventh Hour / Vespers Prayer (صلاة الغروب),
 * backed by AgpeyaBookStore (Arabic & English).
 */
object VespersPrayerData {

    private val PSALM_KEYS = listOf(
        "116", "117", "119", "120", "121", "122", "123", "124", "125", "126", "127", "128"
    )

    fun getSections(lang: AppLanguage): List<PrayerSectionItem> = buildList {
        add(AgpeyaCommonPrayers.getIntroduction(lang).copy(id = "vespers_intro"))
        add(AgpeyaCommonPrayers.getThanksgivingPrayer().copy(id = "vespers_thanksgiving"))
        add(AgpeyaCommonPrayers.getPsalm50().copy(id = "vespers_psalm50"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "vespers_opening",
                sectionKey = "vespers_opening",
                titleAr = "بدء صلاة الغروب (الساعة الحادية عشرة)",
                titleEn = "Beginning of the Eleventh Hour Prayer (Vespers)",
                rubricAr = "نتذكر في صلاة الغروب إنزال جسد المخلص عن الصليب وتكفينه:",
                rubricEn = "In the Eleventh Hour we commemorate the taking down of Christ's body from the Cross:"
            )
        )

        addAll(AgpeyaPsalmsRegistry.buildPsalmSections("vespers", PSALM_KEYS))

        add(
            AgpeyaBookStore.sectionItem(
                id = "vespers_gospel",
                sectionKey = "vespers_gospel",
                titleAr = "إنجيل صلاة الغروب (لوقا ٤: ٣٨-٤١)",
                titleEn = "Gospel of the Eleventh Hour (Luke 4:38-41)",
                subtitleAr = "شفاء حماة سمعان والمرضى من إنجيل معلمنا لوقا البشير",
                subtitleEn = "Healing of Simon's Mother-in-Law according to Saint Luke (4:38-41)",
                isGospel = true
            )
        )

        add(
            AgpeyaBookStore.sectionItem(
                id = "vespers_litanies",
                sectionKey = "vespers_litanies",
                titleAr = "قطع صلاة الغروب",
                titleEn = "Litanies of the Eleventh Hour"
            )
        )

        add(AgpeyaCommonPrayers.getKyrieEleisonAndConcludingSupplication().copy(id = "vespers_kyrie_41"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "vespers_absolution",
                sectionKey = "vespers_absolution",
                titleAr = "تحليل صلاة الغروب",
                titleEn = "Absolution of the Eleventh Hour"
            )
        )

        add(AgpeyaCommonPrayers.getFinalConcludingPrayer(lang).copy(id = "vespers_conclusion"))
    }
}
