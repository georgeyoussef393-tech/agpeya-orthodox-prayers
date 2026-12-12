package com.example.data.model

import com.example.localization.AppLanguage

/**
 * Complete unabridged liturgical text of the Third Hour Prayer (صلاة الساعة الثالثة),
 * backed by AgpeyaBookStore (Arabic & English).
 */
object TercePrayerData {

    private val PSALM_KEYS = listOf(
        "19", "22", "23", "25", "28", "29", "33", "40", "42", "44", "45", "46"
    )

    fun getSections(lang: AppLanguage): List<PrayerSectionItem> = buildList {
        add(AgpeyaCommonPrayers.getIntroduction(lang).copy(id = "terce_intro"))
        add(AgpeyaCommonPrayers.getThanksgivingPrayer().copy(id = "terce_thanksgiving"))
        add(AgpeyaCommonPrayers.getPsalm50().copy(id = "terce_psalm50"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "terce_opening",
                sectionKey = "terce_opening",
                titleAr = "بدء صلاة الساعة الثالثة",
                titleEn = "Beginning of the Third Hour Prayer",
                rubricAr = "نتذكر في الساعة الثالثة حلول الروح القدس على التلاميذ في العلية:",
                rubricEn = "In the Third Hour we commemorate the descent of the Holy Spirit upon the disciples:"
            )
        )

        addAll(AgpeyaPsalmsRegistry.buildPsalmSections("terce", PSALM_KEYS))

        add(
            AgpeyaBookStore.sectionItem(
                id = "terce_gospel",
                sectionKey = "terce_gospel",
                titleAr = "إنجيل الساعة الثالثة (يوحنا ١٤: ٢٦ - ١٥: ٤)",
                titleEn = "Gospel of the Third Hour (John 14:26 - 15:4)",
                subtitleAr = "من إنجيل معلمنا يوحنا البشير بركاته علينا. آمين",
                subtitleEn = "According to Saint John (14:26 - 15:4)",
                isGospel = true
            )
        )

        add(
            AgpeyaBookStore.sectionItem(
                id = "terce_litanies",
                sectionKey = "terce_litanies",
                titleAr = "قطع الساعة الثالثة",
                titleEn = "Litanies of the Third Hour"
            )
        )

        add(AgpeyaCommonPrayers.getKyrieEleisonAndConcludingSupplication().copy(id = "terce_kyrie_41"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "terce_absolution",
                sectionKey = "terce_absolution",
                titleAr = "تحليل الساعة الثالثة",
                titleEn = "Absolution of the Third Hour"
            )
        )

        add(AgpeyaCommonPrayers.getFinalConcludingPrayer(lang).copy(id = "terce_conclusion"))
    }
}
