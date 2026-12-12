package com.example.data.model

import com.example.localization.AppLanguage

/**
 * Complete unabridged liturgical text of the Twelfth Hour / Compline Prayer (صلاة النوم),
 * backed by AgpeyaBookStore (Arabic & English).
 */
object ComplinePrayerData {

    private val PSALM_KEYS = listOf(
        "129", "130", "131", "132", "133", "136", "137", "140", "141", "145", "146", "147"
    )

    fun getSections(lang: AppLanguage): List<PrayerSectionItem> = buildList {
        add(AgpeyaCommonPrayers.getIntroduction(lang).copy(id = "compline_intro"))
        add(AgpeyaCommonPrayers.getThanksgivingPrayer().copy(id = "compline_thanksgiving"))
        add(AgpeyaCommonPrayers.getPsalm50().copy(id = "compline_psalm50"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "compline_opening",
                sectionKey = "compline_opening",
                titleAr = "بدء صلاة النوم (الساعة الثانية عشرة)",
                titleEn = "Beginning of the Twelfth Hour Prayer (Compline)",
                rubricAr = "نتذكر في صلاة النوم دفن السيد المسيح وتأمل نهاية حياتنا الأرضية:",
                rubricEn = "In the Twelfth Hour we commemorate the burial of our Savior and contemplate eternity:"
            )
        )

        addAll(AgpeyaPsalmsRegistry.buildPsalmSections("compline", PSALM_KEYS))

        add(
            AgpeyaBookStore.sectionItem(
                id = "compline_gospel",
                sectionKey = "compline_gospel",
                titleAr = "إنجيل صلاة النوم (لوقا ٢: ٢٥-٣٢)",
                titleEn = "Gospel of the Twelfth Hour (Luke 2:25-32)",
                subtitleAr = "تسبحة سمعان الشيخ من إنجيل معلمنا لوقا البشير",
                subtitleEn = "Song of Simeon according to Saint Luke (2:25-32)",
                isGospel = true
            )
        )

        add(
            AgpeyaBookStore.sectionItem(
                id = "compline_litanies",
                sectionKey = "compline_litanies",
                titleAr = "قطع صلاة النوم",
                titleEn = "Litanies of the Twelfth Hour"
            )
        )

        add(
            AgpeyaBookStore.sectionItem(
                id = "compline_graciously",
                sectionKey = "compline_graciously",
                titleAr = "طلبة «تفضل يا رب»",
                titleEn = "Litany “Graciously accord, O Lord”"
            )
        )

        add(AgpeyaCommonPrayers.getTrisagion().copy(id = "compline_trisagion"))
        add(AgpeyaCommonPrayers.getHailToYou().copy(id = "compline_hail"))
        add(AgpeyaCommonPrayers.getCreed().copy(id = "compline_creed"))
        add(AgpeyaCommonPrayers.getKyrieEleisonAndConcludingSupplication().copy(id = "compline_kyrie_41"))

        add(
            AgpeyaBookStore.sectionItem(
                id = "compline_absolution",
                sectionKey = "compline_absolution",
                titleAr = "تحليل صلاة النوم",
                titleEn = "Absolution of the Twelfth Hour"
            )
        )

        add(AgpeyaCommonPrayers.getFinalConcludingPrayer(lang).copy(id = "compline_conclusion"))
    }
}
