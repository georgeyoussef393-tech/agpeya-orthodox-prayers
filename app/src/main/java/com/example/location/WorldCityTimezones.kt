package com.example.location

import java.util.TimeZone
import kotlin.math.abs

data class WorldCityPreset(
    val id: String,
    val nameAr: String,
    val nameEn: String,
    val countryAr: String,
    val countryEn: String,
    val latitude: Double,
    val longitude: Double,
    val timezoneId: String,
    val regionAr: String,
    val regionEn: String
) {
    fun displayCityCountry(isArabic: Boolean): String =
        if (isArabic) "$nameAr، $countryAr" else "$nameEn, $countryEn"
}

/**
 * Curated global catalog of cities across all continents with accurate coordinates
 * and IANA timezone identifiers (automatically observing local DST rules).
 */
object WorldCityTimezones {

    val globalCities: List<WorldCityPreset> = listOf(
        // Egypt & Middle East
        WorldCityPreset("cairo", "القاهرة", "Cairo", "مصر", "Egypt", 30.0444, 31.2357, "Africa/Cairo", "مصر والشرق الأوسط", "Middle East & Egypt"),
        WorldCityPreset("alexandria", "الإسكندرية", "Alexandria", "مصر", "Egypt", 31.2001, 29.9187, "Africa/Cairo", "مصر والشرق الأوسط", "Middle East & Egypt"),
        WorldCityPreset("asyut", "أسيوط", "Asyut", "مصر", "Egypt", 27.1809, 31.1837, "Africa/Cairo", "مصر والشرق الأوسط", "Middle East & Egypt"),
        WorldCityPreset("luxor", "الأقصر", "Luxor", "مصر", "Egypt", 25.6872, 32.6396, "Africa/Cairo", "مصر والشرق الأوسط", "Middle East & Egypt"),
        WorldCityPreset("jerusalem", "القدس", "Jerusalem", "الأراضي المقدسة", "Holy Land", 31.7683, 35.2137, "Asia/Jerusalem", "مصر والشرق الأوسط", "Middle East & Egypt"),
        WorldCityPreset("beirut", "بيروت", "Beirut", "لبنان", "Lebanon", 33.8938, 35.5018, "Asia/Beirut", "مصر والشرق الأوسط", "Middle East & Egypt"),
        WorldCityPreset("amman", "عمّان", "Amman", "الأردن", "Jordan", 31.9454, 35.9284, "Asia/Amman", "مصر والشرق الأوسط", "Middle East & Egypt"),
        WorldCityPreset("dubai", "دبي", "Dubai", "الإمارات", "UAE", 25.2048, 55.2708, "Asia/Dubai", "مصر والشرق الأوسط", "Middle East & Egypt"),
        WorldCityPreset("riyadh", "الرياض", "Riyadh", "السعودية", "Saudi Arabia", 24.7136, 46.6753, "Asia/Riyadh", "مصر والشرق الأوسط", "Middle East & Egypt"),
        WorldCityPreset("kuwait", "الكويت", "Kuwait City", "الكويت", "Kuwait", 29.3759, 47.9774, "Asia/Kuwait", "مصر والشرق الأوسط", "Middle East & Egypt"),
        WorldCityPreset("khartoum", "الخرطوم", "Khartoum", "السودان", "Sudan", 15.5007, 32.5599, "Africa/Khartoum", "أفريقيا", "Africa"),

        // Europe
        WorldCityPreset("london", "لندن", "London", "المملكة المتحدة", "United Kingdom", 51.5074, -0.1278, "Europe/London", "أوروبا", "Europe"),
        WorldCityPreset("paris", "باريس", "Paris", "فرنسا", "France", 48.8566, 2.3522, "Europe/Paris", "أوروبا", "Europe"),
        WorldCityPreset("rome", "روما", "Rome", "إيطاليا", "Italy", 41.9028, 12.4964, "Europe/Rome", "أوروبا", "Europe"),
        WorldCityPreset("milan", "ميلانو", "Milan", "إيطاليا", "Italy", 45.4642, 9.1900, "Europe/Rome", "أوروبا", "Europe"),
        WorldCityPreset("berlin", "برلين", "Berlin", "ألمانيا", "Germany", 52.5200, 13.4050, "Europe/Berlin", "أوروبا", "Europe"),
        WorldCityPreset("munich", "ميونخ", "Munich", "ألمانيا", "Germany", 48.1351, 11.5820, "Europe/Berlin", "أوروبا", "Europe"),
        WorldCityPreset("vienna", "فيينا", "Vienna", "النمسا", "Austria", 48.2082, 16.3738, "Europe/Vienna", "أوروبا", "Europe"),
        WorldCityPreset("zurich", "زيورخ", "Zurich", "سويسرا", "Switzerland", 47.3769, 8.5417, "Europe/Zurich", "أوروبا", "Europe"),
        WorldCityPreset("amsterdam", "أمستردام", "Amsterdam", "هولندا", "Netherlands", 52.3676, 4.9041, "Europe/Amsterdam", "أوروبا", "Europe"),
        WorldCityPreset("athens", "أثينا", "Athens", "اليونان", "Greece", 37.9838, 23.7275, "Europe/Athens", "أوروبا", "Europe"),
        WorldCityPreset("madrid", "مدريد", "Madrid", "إسبانيا", "Spain", 40.4168, -3.7038, "Europe/Madrid", "أوروبا", "Europe"),
        WorldCityPreset("stockholm", "ستوكهولم", "Stockholm", "السويد", "Sweden", 59.3293, 18.0686, "Europe/Stockholm", "أوروبا", "Europe"),

        // Americas
        WorldCityPreset("new_york", "نيويورك", "New York", "الولايات المتحدة", "United States", 40.7128, -74.0060, "America/New_York", "الأمريكتان", "Americas"),
        WorldCityPreset("los_angeles", "لوس أنجلوس", "Los Angeles", "الولايات المتحدة", "United States", 34.0522, -118.2437, "America/Los_Angeles", "الأمريكتان", "Americas"),
        WorldCityPreset("chicago", "شيكاغو", "Chicago", "الولايات المتحدة", "United States", 41.8781, -87.6298, "America/Chicago", "الأمريكتان", "Americas"),
        WorldCityPreset("houston", "هيوستن", "Houston", "الولايات المتحدة", "United States", 29.7604, -95.3698, "America/Chicago", "الأمريكتان", "Americas"),
        WorldCityPreset("toronto", "تورنتو", "Toronto", "كندا", "Canada", 43.6532, -79.3832, "America/Toronto", "الأمريكتان", "Americas"),
        WorldCityPreset("montreal", "مونتريال", "Montreal", "كندا", "Canada", 45.5017, -73.5673, "America/Toronto", "الأمريكتان", "Americas"),
        WorldCityPreset("vancouver", "فانكوفر", "Vancouver", "كندا", "Canada", 49.2827, -123.1207, "America/Vancouver", "الأمريكتان", "Americas"),
        WorldCityPreset("sao_paulo", "ساو باولو", "Sao Paulo", "البرازيل", "Brazil", -23.5505, -46.6333, "America/Sao_Paulo", "الأمريكتان", "Americas"),

        // Asia & Oceania
        WorldCityPreset("sydney", "سيدني", "Sydney", "أستراليا", "Australia", -33.8688, 151.2093, "Australia/Sydney", "آسيا وأستراليا", "Asia & Oceania"),
        WorldCityPreset("melbourne", "ملبورن", "Melbourne", "أستراليا", "Australia", -37.8136, 144.9631, "Australia/Melbourne", "آسيا وأستراليا", "Asia & Oceania"),
        WorldCityPreset("tokyo", "طوكيو", "Tokyo", "اليابان", "Japan", 35.6762, 139.6503, "Asia/Tokyo", "آسيا وأستراليا", "Asia & Oceania"),
        WorldCityPreset("seoul", "سيول", "Seoul", "كوريا الجنوبية", "South Korea", 37.5665, 126.9780, "Asia/Seoul", "آسيا وأستراليا", "Asia & Oceania"),
        WorldCityPreset("singapore", "سنغافورة", "Singapore", "سنغافورة", "Singapore", 1.3521, 103.8198, "Asia/Singapore", "آسيا وأستراليا", "Asia & Oceania"),
        WorldCityPreset("mumbai", "مومباي", "Mumbai", "الهند", "India", 19.0760, 72.8777, "Asia/Kolkata", "آسيا وأستراليا", "Asia & Oceania"),

        // Sub-Saharan Africa
        WorldCityPreset("nairobi", "نيروبي", "Nairobi", "كينيا", "Kenya", -1.2921, 36.8219, "Africa/Nairobi", "أفريقيا", "Africa"),
        WorldCityPreset("johannesburg", "جوهانسبرج", "Johannesburg", "جنوب أفريقيا", "South Africa", -26.2041, 28.0473, "Africa/Johannesburg", "أفريقيا", "Africa")
    )

    fun findByTimezoneOrOffset(tzId: String): WorldCityPreset {
        globalCities.firstOrNull { it.timezoneId.equals(tzId, ignoreCase = true) }?.let { return it }

        val targetTz = TimeZone.getTimeZone(tzId)
        val targetOffset = targetTz.rawOffset
        return globalCities.minByOrNull { city ->
            abs(TimeZone.getTimeZone(city.timezoneId).rawOffset - targetOffset)
        } ?: globalCities.first()
    }

    fun findNearestCity(latitude: Double, longitude: Double): WorldCityPreset {
        return globalCities.minByOrNull { city ->
            val dLat = city.latitude - latitude
            val dLon = city.longitude - longitude
            dLat * dLat + dLon * dLon
        } ?: globalCities.first()
    }

    fun searchCities(query: String): List<WorldCityPreset> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return globalCities
        return globalCities.filter { city ->
            city.nameAr.lowercase().contains(q) ||
                city.nameEn.lowercase().contains(q) ||
                city.countryAr.lowercase().contains(q) ||
                city.countryEn.lowercase().contains(q) ||
                city.timezoneId.lowercase().contains(q)
        }
    }
}
