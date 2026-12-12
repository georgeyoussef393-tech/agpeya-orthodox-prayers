package com.example.data.model

import com.example.localization.AppLanguage

/**
 * Complete unabridged liturgical text of the Midnight Prayer (صلاة نصف الليل - الثلاث خدمات),
 * including ALL 22 parts of Great Psalm 118, all 3 Watches, all Gospels, Litanies,
 * Creed, Absolution, and Conclusion — backed by AgpeyaBookStore (Arabic & English).
 */
object MidnightPrayerData {

    private val WATCH_1_PSALMS = listOf("3", "6", "12", "69", "85", "90", "116", "117", "118")
    private val WATCH_2_PSALMS = listOf("119", "120", "121", "122", "123", "124", "125", "126", "127", "128")
    private val WATCH_3_PSALMS = listOf("129", "130", "131", "132", "133", "136", "137", "140", "141", "145", "146", "147")

    fun getSections(lang: AppLanguage): List<PrayerSectionItem> = buildList {
        add(AgpeyaCommonPrayers.getIntroduction(lang).copy(id = "midnight_intro"))
        add(AgpeyaCommonPrayers.getThanksgivingPrayer().copy(id = "midnight_thanksgiving"))
        add(AgpeyaCommonPrayers.getPsalm50().copy(id = "midnight_psalm50"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "midnight_arise",
                sectionKey = "midnight_arise",
                titleAr = "قوموا يا بني النور (دعوة صلاة نصف الليل)",
                titleEn = "Arise, O Children of the Light"
            )
        )

        // ==================== الخدمة الأولى (First Watch) ====================
        add(
            AgpeyaBookStore.sectionItem(
                id = "midnight_w1_opening",
                sectionKey = "midnight_w1_opening",
                titleAr = "الخدمة الأولى من صلاة نصف الليل",
                titleEn = "The First Watch of Midnight Prayer",
                subtitleAr = "المزامير: ٣، ٦، ١٢، ٦٩، ٨٥، ٩٠، ١١٦، ١١٧، والمزمور الكبير ١١٨ كاملاً",
                subtitleEn = "Psalms 3, 6, 12, 69, 85, 90, 116, 117 & Great Psalm 118 (all 22 parts)"
            )
        )
        addAll(AgpeyaPsalmsRegistry.buildPsalmSections("midnight_w1", WATCH_1_PSALMS))
        add(
            AgpeyaBookStore.sectionItem(
                id = "midnight_w1_gospel",
                sectionKey = "midnight_w1_gospel",
                titleAr = "إنجيل الخدمة الأولى (متى ٢٥: ١-١٣)",
                titleEn = "Gospel of the First Watch (Matthew 25:1-13)",
                subtitleAr = "مثل العشر عذارى واستقبال العريس السماوي",
                subtitleEn = "Parable of the Ten Virgins",
                isGospel = true
            )
        )
        add(
            AgpeyaBookStore.sectionItem(
                id = "midnight_w1_litanies",
                sectionKey = "midnight_w1_litanies",
                titleAr = "قطع الخدمة الأولى",
                titleEn = "Litanies of the First Watch"
            )
        )
        add(AgpeyaCommonPrayers.getKyrieEleisonAndConcludingSupplication().copy(id = "midnight_w1_kyrie"))

        // ==================== الخدمة الثانية (Second Watch) ====================
        add(
            AgpeyaBookStore.sectionItem(
                id = "midnight_w2_opening",
                sectionKey = "midnight_w2_opening",
                titleAr = "الخدمة الثانية من صلاة نصف الليل",
                titleEn = "The Second Watch of Midnight Prayer",
                subtitleAr = "مزامير المصاعد: ١١٩ - ١٢٨ كاملة",
                subtitleEn = "Psalms of Ascents: 119–128"
            )
        )
        addAll(AgpeyaPsalmsRegistry.buildPsalmSections("midnight_w2", WATCH_2_PSALMS))
        add(
            AgpeyaBookStore.sectionItem(
                id = "midnight_w2_gospel",
                sectionKey = "midnight_w2_gospel",
                titleAr = "إنجيل الخدمة الثانية (لوقا ٧: ٣٦-٥٠)",
                titleEn = "Gospel of the Second Watch (Luke 7:36-50)",
                subtitleAr = "المرأة الخاطئة التي غسلت قدمي المخلص بدموعها",
                subtitleEn = "The Sinful Woman Forgiven by Christ",
                isGospel = true
            )
        )
        add(
            AgpeyaBookStore.sectionItem(
                id = "midnight_w2_litanies",
                sectionKey = "midnight_w2_litanies",
                titleAr = "قطع الخدمة الثانية",
                titleEn = "Litanies of the Second Watch"
            )
        )
        add(AgpeyaCommonPrayers.getKyrieEleisonAndConcludingSupplication().copy(id = "midnight_w2_kyrie"))

        // ==================== الخدمة الثالثة (Third Watch) ====================
        add(
            AgpeyaBookStore.sectionItem(
                id = "midnight_w3_opening",
                sectionKey = "midnight_w3_opening",
                titleAr = "الخدمة الثالثة من صلاة نصف الليل",
                titleEn = "The Third Watch of Midnight Prayer",
                subtitleAr = "المزامير: ١٢٩ - ١٤٧ كاملة",
                subtitleEn = "Psalms 129–147"
            )
        )
        addAll(AgpeyaPsalmsRegistry.buildPsalmSections("midnight_w3", WATCH_3_PSALMS))
        add(
            AgpeyaBookStore.sectionItem(
                id = "midnight_w3_gospel",
                sectionKey = "midnight_w3_gospel",
                titleAr = "إنجيل الخدمة الثالثة (لوقا ١٢: ٣٢-٤٦)",
                titleEn = "Gospel of the Third Watch (Luke 12:32-46)",
                subtitleAr = "السهر والاستعداد لمجيء السيد",
                subtitleEn = "The Faithful and Wise Steward",
                isGospel = true
            )
        )
        add(
            AgpeyaBookStore.sectionItem(
                id = "midnight_w3_litanies",
                sectionKey = "midnight_w3_litanies",
                titleAr = "قطع الخدمة الثالثة",
                titleEn = "Litanies of the Third Watch"
            )
        )
        add(
            AgpeyaBookStore.sectionItem(
                id = "midnight_luke2",
                sectionKey = "midnight_luke2",
                titleAr = "من إنجيل معلمنا لوقا (لوقا ٢: ٢٩-٣٢)",
                titleEn = "The Gospel of Luke (Luke 2:29-32)",
                subtitleAr = "تسبحة سمعان الشيخ (الآن يا سيد تطلق عبدك بسلام)",
                subtitleEn = "Nunc Dimittis (Song of Simeon)",
                isGospel = true
            )
        )

        add(AgpeyaCommonPrayers.getCreed().copy(id = "midnight_creed"))
        add(AgpeyaCommonPrayers.getKyrieEleisonAndConcludingSupplication().copy(id = "midnight_w3_kyrie"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "midnight_absolution",
                sectionKey = "midnight_absolution",
                titleAr = "تحليل صلاة نصف الليل",
                titleEn = "Absolution of the Midnight Prayer"
            )
        )

        add(AgpeyaCommonPrayers.getFinalConcludingPrayer(lang).copy(id = "midnight_conclusion"))
    }
}
