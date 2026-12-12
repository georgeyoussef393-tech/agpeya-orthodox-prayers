package com.example.data.model

import com.example.localization.AppLanguage

/**
 * Common liturgical prayers present across canonical hours of the Agpeya,
 * sourced directly from the verified unabridged Agpeya book dataset (`AgpeyaBookStore`).
 */
object AgpeyaCommonPrayers {

    fun getIntroduction(lang: AppLanguage): PrayerSectionItem = AgpeyaBookStore.sectionItem(
        id = "intro",
        sectionKey = "common_intro",
        titleAr = "مقدمة كل ساعة والصلاة الربانية",
        titleEn = "Introduction to Every Hour & The Lord's Prayer",
        rubricAr = "يقول المصلي راشماً ذاته بعلامة الصليب المقدس:",
        rubricEn = "The worshipper signs themselves with the sign of the Cross:"
    )

    fun getThanksgivingPrayer(): PrayerSectionItem = AgpeyaBookStore.sectionItem(
        id = "thanksgiving",
        sectionKey = "common_thanksgiving",
        titleAr = "صلاة الشكر",
        titleEn = "The Prayer of Thanksgiving",
        rubricAr = "صلاة الشكر لصانع الخيرات التي تفتتح بها جميع صلوات الكنيسة القبطية الأرثوذكسية:",
        rubricEn = "The introductory prayer said at the beginning of all Coptic Orthodox prayers:"
    )

    fun getPsalm50(): PrayerSectionItem = AgpeyaBookStore.psalmSectionItem(
        idPrefix = "common",
        psalmKey = "50"
    ).copy(
        id = "psalm50",
        subtitleAr = "مزمور لداود النبي عندما جاءه ناثان النبي",
        subtitleEn = "A Psalm of David when Nathan the prophet came to him"
    )

    fun getTrisagion(): PrayerSectionItem = AgpeyaBookStore.sectionItem(
        id = "trisagion",
        sectionKey = "common_trisagion",
        titleAr = "الثلاث تقديسات (آجيوس)",
        titleEn = "The Trisagion (Agios)",
        copticIntro = "Ⲁ̀ⲅⲓⲟⲥ ⲟ̀ Ⲑⲉⲟⲥ"
    )

    fun getHailToYou(): PrayerSectionItem = AgpeyaBookStore.sectionItem(
        id = "hail_to_you",
        sectionKey = "common_hail",
        titleAr = "طلبة السلام لك",
        titleEn = "Litany “Hail to you”"
    )

    fun getCreed(): PrayerSectionItem = AgpeyaBookStore.sectionItem(
        id = "orthodox_creed",
        sectionKey = "common_creed",
        titleAr = "مقدمة قانون الإيمان وقانون الإيمان الأرثوذكسي",
        titleEn = "Introduction to the Orthodox Creed & The Orthodox Creed"
    )

    fun getKyrieEleisonAndConcludingSupplication(): PrayerSectionItem {
        val holy = AgpeyaBookStore.getSection("common_kyrie_holy")
        return PrayerSectionItem(
            id = "kyrie_41",
            titleAr = "كيرياليسون ٤١ مرة وطلبة «قدوس، قدوس، قدوس»",
            titleEn = "Lord Have Mercy (41 times) & Litany “Holy, Holy, Holy”",
            rubricAr = "يطلب المصلي «يا رب ارحم» (كيرياليسون) ٤١ مرة تذكاراً لآلام المسيح ثم يقول:",
            rubricEn = "Recite “Lord have mercy” (Kyrie Eleison) 41 times, followed by:",
            contentAr = "كيرياليسون (يا رب ارحم) ٤١ مرة.\n\n${holy.contentAr}",
            contentEn = "Kyrie Eleison (Lord have mercy) 41 times.\n\n${holy.contentEn}"
        )
    }

    fun getFinalConcludingPrayer(lang: AppLanguage): PrayerSectionItem = AgpeyaBookStore.sectionItem(
        id = "conclusion_all_hours",
        sectionKey = "common_conclusion",
        titleAr = "طلبة تصلى آخر كل ساعة",
        titleEn = "Conclusion of Every Hour",
        rubricAr = "تقال في خاتمة كل صلاة من صلوات السواعي:",
        rubricEn = "Recited at the conclusion of every Canonical Hour:"
    )
}
