package com.example.data.model

import com.example.localization.AppLanguage

/**
 * Complete unabridged liturgical text of Prime Prayer (صلاة باكر),
 * backed by AgpeyaBookStore (Arabic & English).
 */
object PrimePrayerData {

    private val PSALM_KEYS = listOf(
        "1", "2", "3", "4", "5", "6", "8", "11", "12", "14",
        "15", "18", "24", "26", "62", "66", "69", "112", "142"
    )

    fun getSections(lang: AppLanguage): List<PrayerSectionItem> = buildList {
        add(AgpeyaCommonPrayers.getIntroduction(lang).copy(id = "prime_intro"))
        add(AgpeyaCommonPrayers.getThanksgivingPrayer().copy(id = "prime_thanksgiving"))
        add(AgpeyaCommonPrayers.getPsalm50().copy(id = "prime_psalm50"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "prime_opening",
                sectionKey = "prime_opening",
                titleAr = "بدء صلاة باكر (هلم نسجد • البولس • من إيمان الكنيسة)",
                titleEn = "Opening of Prime (Come Let Us Kneel • Epistle • Faith of the Church)",
                subtitleAr = "رسالة أفسس ٤: ١-٥ وإيمان الكنيسة وبدء المزامير",
                subtitleEn = "Ephesians 4:1-5, Faith of the Church & Beginning of Morning Prayer"
            )
        )

        addAll(AgpeyaPsalmsRegistry.buildPsalmSections("prime", PSALM_KEYS))

        add(
            AgpeyaBookStore.sectionItem(
                id = "prime_gospel",
                sectionKey = "prime_gospel",
                titleAr = "إنجيل صلاة باكر (يوحنا ١: ١-١٧)",
                titleEn = "Gospel of the First Hour (John 1:1-17)",
                subtitleAr = "من إنجيل معلمنا يوحنا البشير بركاته علينا. آمين",
                subtitleEn = "According to Saint John (1:1-17)",
                isGospel = true
            )
        )

        add(
            AgpeyaBookStore.sectionItem(
                id = "prime_litanies",
                sectionKey = "prime_litanies",
                titleAr = "قطع صلاة باكر",
                titleEn = "Litanies of the First Hour"
            )
        )

        add(
            AgpeyaBookStore.sectionItem(
                id = "prime_gloria",
                sectionKey = "prime_gloria",
                titleAr = "تسبحة الملائكة (المجد لله في الأعالي)",
                titleEn = "The Gloria (Angelic Hymn)"
            )
        )

        add(AgpeyaCommonPrayers.getTrisagion().copy(id = "prime_trisagion"))
        add(AgpeyaCommonPrayers.getHailToYou().copy(id = "prime_hail"))
        add(AgpeyaCommonPrayers.getCreed().copy(id = "prime_creed"))
        add(AgpeyaCommonPrayers.getKyrieEleisonAndConcludingSupplication().copy(id = "prime_kyrie_41"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "prime_absolution",
                sectionKey = "prime_absolution",
                titleAr = "التحليل الأول والتحليل الثاني لصلاة باكر",
                titleEn = "The First and Second Absolutions of Prime"
            )
        )

        add(AgpeyaCommonPrayers.getFinalConcludingPrayer(lang).copy(id = "prime_conclusion"))
    }
}
