package com.example.data.model

import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi

@JsonClass(generateAdapter = true)
data class AgpeyaPsalmEntry(
    val titleAr: String,
    val titleEn: String,
    val contentAr: String,
    val contentEn: String
)

@JsonClass(generateAdapter = true)
data class AgpeyaSectionEntry(
    val contentAr: String,
    val contentEn: String
)

@JsonClass(generateAdapter = true)
data class AgpeyaBookPayload(
    val psalms: Map<String, AgpeyaPsalmEntry>,
    val sections: Map<String, AgpeyaSectionEntry>
)

/**
 * Loads the complete verified Coptic Orthodox Agpeya liturgical dataset
 * (from Rites_Agpeya_Book.pdf — Arabic & English unabridged) once from
 * bundled classpath resources (`agpeya_book_data.json`).
 */
object AgpeyaBookStore {

    private const val RESOURCE_NAME = "agpeya_book_data.json"

    private val payload: AgpeyaBookPayload by lazy {
        val stream = AgpeyaBookStore::class.java.classLoader?.getResourceAsStream(RESOURCE_NAME)
            ?: error("Missing required resource $RESOURCE_NAME on classpath")
        val jsonText = stream.bufferedReader(Charsets.UTF_8).use { it.readText() }
        val moshi = Moshi.Builder().build()
        val adapter = moshi.adapter(AgpeyaBookPayload::class.java)
        adapter.fromJson(jsonText)
            ?: error("Failed to parse $RESOURCE_NAME into AgpeyaBookPayload")
    }

    fun getPsalm(key: String): AgpeyaPsalmEntry =
        payload.psalms[key] ?: error("Psalm '$key' not found in $RESOURCE_NAME")

    fun getSection(key: String): AgpeyaSectionEntry =
        payload.sections[key] ?: error("Section '$key' not found in $RESOURCE_NAME")

    fun psalmSectionItem(idPrefix: String, psalmKey: String): PrayerSectionItem {
        val entry = getPsalm(psalmKey)
        return PrayerSectionItem(
            id = "${idPrefix}_psalm_$psalmKey",
            titleAr = entry.titleAr,
            titleEn = entry.titleEn,
            contentAr = entry.contentAr,
            contentEn = entry.contentEn
        )
    }

    fun sectionItem(
        id: String,
        sectionKey: String,
        titleAr: String,
        titleEn: String,
        subtitleAr: String = "",
        subtitleEn: String = "",
        rubricAr: String = "",
        rubricEn: String = "",
        copticIntro: String = "",
        isGospel: Boolean = false
    ): PrayerSectionItem {
        val entry = getSection(sectionKey)
        return PrayerSectionItem(
            id = id,
            titleAr = titleAr,
            titleEn = titleEn,
            subtitleAr = subtitleAr,
            subtitleEn = subtitleEn,
            rubricAr = rubricAr,
            rubricEn = rubricEn,
            copticIntro = copticIntro,
            contentAr = entry.contentAr,
            contentEn = entry.contentEn,
            isGospel = isGospel
        )
    }

    fun allPsalmKeys(): Set<String> = payload.psalms.keys
    fun allSectionKeys(): Set<String> = payload.sections.keys
}
