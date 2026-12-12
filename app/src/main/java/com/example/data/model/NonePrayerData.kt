package com.example.data.model

import com.example.localization.AppLanguage

/**
 * Complete unabridged liturgical text of the Ninth Hour Prayer (صلاة الساعة التاسعة),
 * backed by AgpeyaBookStore (Arabic & English).
 */
object NonePrayerData {

    private val PSALM_KEYS = listOf(
        "95", "96", "97", "98", "99", "100", "109", "110", "111", "112", "114", "115"
    )

    fun getSections(lang: AppLanguage): List<PrayerSectionItem> = buildList {
        add(AgpeyaCommonPrayers.getIntroduction(lang).copy(id = "none_intro"))
        add(AgpeyaCommonPrayers.getThanksgivingPrayer().copy(id = "none_thanksgiving"))
        add(AgpeyaCommonPrayers.getPsalm50().copy(id = "none_psalm50"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "none_opening",
                sectionKey = "none_opening",
                titleAr = "بدء صلاة الساعة التاسعة",
                titleEn = "Beginning of the Ninth Hour Prayer",
                rubricAr = "نتذكر في الساعة التاسعة موت المخلص بالجسد على الصليب وقبول توبة اللص اليمين:",
                rubricEn = "In the Ninth Hour we commemorate the redemptive death of Christ on the Cross:"
            )
        )

        addAll(AgpeyaPsalmsRegistry.buildPsalmSections("none", PSALM_KEYS))

        add(
            AgpeyaBookStore.sectionItem(
                id = "none_gospel",
                sectionKey = "none_gospel",
                titleAr = "إنجيل الساعة التاسعة (لوقا ٩: ١٠-١٧)",
                titleEn = "Gospel of the Ninth Hour (Luke 9:10-17)",
                subtitleAr = "إشباع الجموع من إنجيل معلمنا لوقا البشير بركاته علينا. آمين",
                subtitleEn = "Feeding of the Five Thousand according to Saint Luke (9:10-17)",
                isGospel = true
            )
        )

        add(
            AgpeyaBookStore.sectionItem(
                id = "none_litanies",
                sectionKey = "none_litanies",
                titleAr = "قطع الساعة التاسعة",
                titleEn = "Litanies of the Ninth Hour"
            )
        )

        add(AgpeyaCommonPrayers.getKyrieEleisonAndConcludingSupplication().copy(id = "none_kyrie_41"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "none_absolution",
                sectionKey = "none_absolution",
                titleAr = "تحليل الساعة التاسعة",
                titleEn = "Absolution of the Ninth Hour"
            )
        )

        add(AgpeyaCommonPrayers.getFinalConcludingPrayer(lang).copy(id = "none_conclusion"))
    }
}
