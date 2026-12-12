package com.example.data.model

import com.example.localization.AppLanguage

/**
 * Complete unabridged liturgical text of the Monastic Veil Prayer (صلاة الستار),
 * containing all 29 canonical Psalms (including Psalm 118:20-22), Gospel, Litanies,
 * Trisagion, Creed, Absolution, and Conclusion — backed by AgpeyaBookStore.
 */
object VeilPrayerData {

    private val PSALM_KEYS = listOf(
        "4", "6", "12", "15", "24", "26", "66", "69", "22", "29",
        "42", "56", "85", "90", "96", "109", "114", "115", "120", "128",
        "129", "130", "131", "132", "133", "136", "140", "145", "118_20_22"
    )

    fun getSections(lang: AppLanguage): List<PrayerSectionItem> = buildList {
        add(AgpeyaCommonPrayers.getIntroduction(lang).copy(id = "veil_intro"))
        add(AgpeyaCommonPrayers.getThanksgivingPrayer().copy(id = "veil_thanksgiving"))
        add(AgpeyaCommonPrayers.getPsalm50().copy(id = "veil_psalm50"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "veil_opening",
                sectionKey = "veil_opening",
                titleAr = "بدء صلاة الستار (خاصة بالرهبان)",
                titleEn = "Beginning of the Veil Prayer (Monastic Prayer)",
                subtitleAr = "٢٩ مزموراً كاملة للتوبة والتأمل والسهر الروحي",
                subtitleEn = "29 unabridged Psalms for contrition and spiritual vigilance"
            )
        )

        addAll(AgpeyaPsalmsRegistry.buildPsalmSections("veil", PSALM_KEYS))

        add(
            AgpeyaBookStore.sectionItem(
                id = "veil_gospel",
                sectionKey = "veil_gospel",
                titleAr = "إنجيل صلاة الستار (يوحنا ٦: ١٥-٢٣)",
                titleEn = "Gospel of the Veil Prayer (John 6:15-23)",
                subtitleAr = "مشي السيد المسيح على البحر (أنا هو لا تخافوا)",
                subtitleEn = "Jesus Walking on the Sea (It is I; do not be afraid)",
                isGospel = true
            )
        )

        add(
            AgpeyaBookStore.sectionItem(
                id = "veil_litanies",
                sectionKey = "veil_litanies",
                titleAr = "قطع صلاة الستار",
                titleEn = "Litanies of the Veil Prayer"
            )
        )

        add(AgpeyaCommonPrayers.getTrisagion().copy(id = "veil_trisagion"))
        add(AgpeyaCommonPrayers.getHailToYou().copy(id = "veil_hail"))
        add(AgpeyaCommonPrayers.getCreed().copy(id = "veil_creed"))
        add(AgpeyaCommonPrayers.getKyrieEleisonAndConcludingSupplication().copy(id = "veil_kyrie_41"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "veil_absolution",
                sectionKey = "veil_absolution",
                titleAr = "تحليل صلاة الستار",
                titleEn = "Absolution of the Veil Prayer"
            )
        )

        add(AgpeyaCommonPrayers.getFinalConcludingPrayer(lang).copy(id = "veil_conclusion"))
    }
}
