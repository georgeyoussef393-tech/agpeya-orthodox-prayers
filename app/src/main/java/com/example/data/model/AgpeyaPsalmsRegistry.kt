package com.example.data.model

/**
 * Single centralized registry for all verified Coptic Orthodox Agpeya Psalms
 * (Arabic & English, unabridged), backed by AgpeyaBookStore (`agpeya_book_data.json`).
 */
object AgpeyaPsalmsRegistry {

    fun getArabicPsalm(number: Int): String? =
        runCatching { AgpeyaBookStore.getPsalm(number.toString()).contentAr }.getOrNull()

    fun requireArabicPsalm(number: Int): String =
        AgpeyaBookStore.getPsalm(number.toString()).contentAr

    fun requireEnglishPsalm(number: Int): String =
        AgpeyaBookStore.getPsalm(number.toString()).contentEn

    fun buildPsalmSections(idPrefix: String, psalmKeys: List<String>): List<PrayerSectionItem> =
        psalmKeys.map { key -> AgpeyaBookStore.psalmSectionItem(idPrefix, key) }

    fun formatArabicPsalmWithHeader(number: Int): String {
        val entry = AgpeyaBookStore.getPsalm(number.toString())
        return "(${entry.titleAr})\n${entry.contentAr}"
    }

    fun toArabicDigits(number: Int): String {
        val arabicDigits = charArrayOf('٠', '١', '٢', '٣', '٤', '٥', '٦', '٧', '٨', '٩')
        return number.toString().map { ch ->
            if (ch in '0'..'9') arabicDigits[ch - '0'] else ch
        }.joinToString("")
    }
}
