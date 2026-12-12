package com.example.data.model

import com.example.localization.AppLanguage

/**
 * Complete unabridged liturgical text of the Sixth Hour Prayer (صلاة الساعة السادسة),
 * backed by AgpeyaBookStore (Arabic & English).
 */
object SextPrayerData {

    private val PSALM_KEYS = listOf(
        "53", "56", "60", "62", "66", "69", "83", "84", "85", "86", "90", "92"
    )

    fun getSections(lang: AppLanguage): List<PrayerSectionItem> = buildList {
        add(AgpeyaCommonPrayers.getIntroduction(lang).copy(id = "sext_intro"))
        add(AgpeyaCommonPrayers.getThanksgivingPrayer().copy(id = "sext_thanksgiving"))
        add(AgpeyaCommonPrayers.getPsalm50().copy(id = "sext_psalm50"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "sext_opening",
                sectionKey = "sext_opening",
                titleAr = "بدء صلاة الساعة السادسة",
                titleEn = "Beginning of the Sixth Hour Prayer",
                rubricAr = "نتذكر في الساعة السادسة صلب رب المجد يسوع المسيح على عود الصليب:",
                rubricEn = "In the Sixth Hour we commemorate the Crucifixion of our Lord Jesus Christ:"
            )
        )

        addAll(AgpeyaPsalmsRegistry.buildPsalmSections("sext", PSALM_KEYS))

        add(
            AgpeyaBookStore.sectionItem(
                id = "sext_gospel",
                sectionKey = "sext_gospel",
                titleAr = "إنجيل الساعة السادسة (متى ٥: ١-١٦)",
                titleEn = "Gospel of the Sixth Hour (Matthew 5:1-16)",
                subtitleAr = "التطويبات من إنجيل معلمنا متى البشير بركاته علينا. آمين",
                subtitleEn = "The Beatitudes according to Saint Matthew (5:1-16)",
                isGospel = true
            )
        )

        add(
            AgpeyaBookStore.sectionItem(
                id = "sext_litanies",
                sectionKey = "sext_litanies",
                titleAr = "قطع الساعة السادسة",
                titleEn = "Litanies of the Sixth Hour"
            )
        )

        add(AgpeyaCommonPrayers.getKyrieEleisonAndConcludingSupplication().copy(id = "sext_kyrie_41"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "sext_absolution",
                sectionKey = "sext_absolution",
                titleAr = "تحليل الساعة السادسة",
                titleEn = "Absolution of the Sixth Hour"
            )
        )

        add(AgpeyaCommonPrayers.getFinalConcludingPrayer(lang).copy(id = "sext_conclusion"))
    }
}
