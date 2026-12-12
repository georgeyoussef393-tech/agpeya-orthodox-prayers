package com.example.location

import com.example.data.model.PrayerId
import java.util.Calendar
import java.util.Date
import java.util.TimeZone
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.tan

data class SolarPrayerSchedule(
    val latitude: Double,
    val longitude: Double,
    val timezoneId: String,
    val gmtOffsetLabel: String,
    val isDaylightSaving: Boolean,
    val sunriseHour: Int,
    val sunriseMinute: Int,
    val solarNoonHour: Int,
    val solarNoonMinute: Int,
    val sunsetHour: Int,
    val sunsetMinute: Int,
    val prayerTimes: Map<PrayerId, Pair<Int, Int>>,
    val source: String
) {
    fun formattedSunrise(): String = String.format("%02d:%02d", sunriseHour, sunriseMinute)
    fun formattedSunset(): String = String.format("%02d:%02d", sunsetHour, sunsetMinute)
}

/**
 * Pure Kotlin NOAA Solar Position & Coptic Seasonal Hours Calculator.
 * Calculates accurate Sunrise, Solar Noon, Sunset, Solar Midnight, and all 8 Agpeya
 * canonical prayer hours for any (latitude, longitude), any date, and any world timezone
 * including automatic Daylight Saving Time (DST) awareness.
 */
object AgpeyaSolarCalculator {

    private const val SUNRISE_SUNSET_ZENITH_DEG = 90.833 // Official atmospheric refraction zenith

    fun calculateForLocation(
        latitude: Double,
        longitude: Double,
        timeZone: TimeZone = TimeZone.getDefault(),
        dateMillis: Long = System.currentTimeMillis(),
        source: String = "NOAA_SOLAR"
    ): SolarPrayerSchedule {
        val cal = Calendar.getInstance(timeZone).apply {
            timeInMillis = dateMillis
            set(Calendar.HOUR_OF_DAY, 12)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val year = cal.get(Calendar.YEAR)
        val month = cal.get(Calendar.MONTH) + 1
        val day = cal.get(Calendar.DAY_OF_MONTH)

        val isDst = timeZone.inDaylightTime(Date(cal.timeInMillis))
        val offsetMillis = timeZone.getOffset(cal.timeInMillis)
        val offsetMinutesTotal = offsetMillis / 60_000.0
        val gmtOffsetLabel = formatUtcOffset(offsetMillis)

        val jd = toJulianDay(year, month, day)
        val (sunriseUtcMin, noonUtcMin, sunsetUtcMin) = computeSunriseNoonSunsetUtc(
            julianDay = jd,
            latitudeDeg = latitude.coerceIn(-89.5, 89.5),
            longitudeDeg = longitude.coerceIn(-180.0, 180.0)
        )

        if (sunriseUtcMin == null || sunsetUtcMin == null) {
            // Polar day/night fallback to liturgical standard schedule while preserving location & timezone metadata
            return buildFallbackSchedule(
                latitude = latitude,
                longitude = longitude,
                timezoneId = timeZone.id,
                gmtOffsetLabel = gmtOffsetLabel,
                isDst = isDst,
                source = "POLAR_LITURGICAL_FALLBACK"
            )
        }

        val sunriseLocalMin = normalizeMinutes(sunriseUtcMin + offsetMinutesTotal)
        val noonLocalMin = normalizeMinutes(noonUtcMin + offsetMinutesTotal)
        val sunsetLocalMin = normalizeMinutes(sunsetUtcMin + offsetMinutesTotal)

        return computeScheduleFromSunriseSunsetMinutes(
            latitude = latitude,
            longitude = longitude,
            timezoneId = timeZone.id,
            gmtOffsetLabel = gmtOffsetLabel,
            isDst = isDst,
            sunriseLocalMinutes = sunriseLocalMin,
            solarNoonLocalMinutes = noonLocalMin,
            sunsetLocalMinutes = sunsetLocalMin,
            source = source
        )
    }

    /**
     * Builds all 8 canonical prayer hours directly from explicit local sunrise & sunset minutes
     * (e.g., returned by Open-Meteo API in the location's local timezone).
     */
    fun computeScheduleFromSunriseSunsetMinutes(
        latitude: Double,
        longitude: Double,
        timezoneId: String,
        gmtOffsetLabel: String,
        isDst: Boolean,
        sunriseLocalMinutes: Double,
        solarNoonLocalMinutes: Double? = null,
        sunsetLocalMinutes: Double,
        source: String
    ): SolarPrayerSchedule {
        val sr = normalizeMinutes(sunriseLocalMinutes)
        var ss = normalizeMinutes(sunsetLocalMinutes)
        if (ss <= sr) {
            ss += 1440.0
        }
        val daylight = (ss - sr).coerceIn(180.0, 1260.0) // 3h..21h sanity bounds
        val noon = solarNoonLocalMinutes?.let { normalizeMinutes(it) } ?: normalizeMinutes(sr + daylight * 0.5)
        val night = (1440.0 - daylight).coerceIn(180.0, 1260.0)

        // Coptic Orthodox seasonal hours mapped to solar position:
        // 1st Hour (Prime / باكر): Sunrise
        val primeMin = sr
        // 3rd Hour (Terce / الثالثة): Mid-morning (25% of daylight after sunrise)
        val terceMin = sr + daylight * 0.25
        // 6th Hour (Sext / السادسة): Solar Noon (50% of daylight)
        val sextMin = noon
        // 9th Hour (None / التاسعة): Mid-afternoon (75% of daylight after sunrise)
        val noneMin = sr + daylight * 0.75
        // 11th Hour (Vespers / الغروب): One seasonal hour (1/12 of daylight) before sunset
        val vespersMin = ss - (daylight / 12.0)
        // 12th Hour (Compline / النوم): One seasonal night hour after sunset (evening/dusk)
        val complineMin = ss + (night / 12.0)
        // Veil (الستار - Monastic late evening): Quarter of night after sunset
        val veilMin = ss + night * 0.25
        // Midnight (نصف الليل): Solar midnight (exact midpoint between sunset and next sunrise)
        val midnightMin = ss + night * 0.50

        val srPair = minutesToHourMinute(sr)
        val noonPair = minutesToHourMinute(noon)
        val ssPair = minutesToHourMinute(ss)

        val prayerMap = mapOf(
            PrayerId.PRIME to minutesToHourMinute(primeMin),
            PrayerId.TERCE to minutesToHourMinute(terceMin),
            PrayerId.SEXT to minutesToHourMinute(sextMin),
            PrayerId.NONE to minutesToHourMinute(noneMin),
            PrayerId.VESPERS to minutesToHourMinute(vespersMin),
            PrayerId.COMPLINE to minutesToHourMinute(complineMin),
            PrayerId.VEIL to minutesToHourMinute(veilMin),
            PrayerId.MIDNIGHT to minutesToHourMinute(midnightMin)
        )

        return SolarPrayerSchedule(
            latitude = latitude,
            longitude = longitude,
            timezoneId = timezoneId,
            gmtOffsetLabel = gmtOffsetLabel,
            isDaylightSaving = isDst,
            sunriseHour = srPair.first,
            sunriseMinute = srPair.second,
            solarNoonHour = noonPair.first,
            solarNoonMinute = noonPair.second,
            sunsetHour = ssPair.first,
            sunsetMinute = ssPair.second,
            prayerTimes = prayerMap,
            source = source
        )
    }

    private fun buildFallbackSchedule(
        latitude: Double,
        longitude: Double,
        timezoneId: String,
        gmtOffsetLabel: String,
        isDst: Boolean,
        source: String
    ): SolarPrayerSchedule {
        val prayerMap = PrayerId.canonicalPrayers.associateWith { it.defaultHour to it.defaultMinute }
        return SolarPrayerSchedule(
            latitude = latitude,
            longitude = longitude,
            timezoneId = timezoneId,
            gmtOffsetLabel = gmtOffsetLabel,
            isDaylightSaving = isDst,
            sunriseHour = 6,
            sunriseMinute = 0,
            solarNoonHour = 12,
            solarNoonMinute = 0,
            sunsetHour = 18,
            sunsetMinute = 0,
            prayerTimes = prayerMap,
            source = source
        )
    }

    private fun computeSunriseNoonSunsetUtc(
        julianDay: Double,
        latitudeDeg: Double,
        longitudeDeg: Double
    ): Triple<Double?, Double, Double?> {
        val t = (julianDay - 2451545.0) / 36525.0
        val l0 = normalizeDeg(280.46646 + t * (36000.76983 + t * 0.0003032))
        val m = normalizeDeg(357.52911 + t * (35999.05029 - 0.0001537 * t))
        val mRad = Math.toRadians(m)
        val e = 0.016708634 - t * (0.000042037 + 0.0000001267 * t)

        val sunEqCenter = sin(mRad) * (1.914602 - t * (0.004817 + 0.000014 * t)) +
            sin(2.0 * mRad) * (0.019993 - 0.000101 * t) +
            sin(3.0 * mRad) * 0.000289

        val trueLong = l0 + sunEqCenter
        val omega = 125.04 - 1934.136 * t
        val apparentLong = trueLong - 0.00569 - 0.00478 * sin(Math.toRadians(omega))

        val meanObliquitySec = 21.448 - t * (46.8150 + t * (0.00059 - t * 0.001813))
        val meanObliquityDeg = 23.0 + (26.0 + meanObliquitySec / 60.0) / 60.0
        val obliquityCorrDeg = meanObliquityDeg + 0.00256 * cos(Math.toRadians(omega))

        val obliqRad = Math.toRadians(obliquityCorrDeg)
        val appLongRad = Math.toRadians(apparentLong)

        val sinDecl = sin(obliqRad) * sin(appLongRad)
        val declRad = asin(sinDecl.coerceIn(-1.0, 1.0))

        val y = tan(obliqRad / 2.0) * tan(obliqRad / 2.0)
        val l0Rad = Math.toRadians(l0)
        val eqTime = 4.0 * Math.toDegrees(
            y * sin(2.0 * l0Rad) -
                2.0 * e * sin(mRad) +
                4.0 * e * y * sin(mRad) * cos(2.0 * l0Rad) -
                0.5 * y * y * sin(4.0 * l0Rad) -
                1.25 * e * e * sin(2.0 * mRad)
        )

        val solarNoonUtcMin = 720.0 - 4.0 * longitudeDeg - eqTime

        val latRad = Math.toRadians(latitudeDeg)
        val cosHa = cos(Math.toRadians(SUNRISE_SUNSET_ZENITH_DEG)) / (cos(latRad) * cos(declRad)) -
            tan(latRad) * tan(declRad)

        if (cosHa < -1.0 || cosHa > 1.0) {
            return Triple(null, solarNoonUtcMin, null)
        }

        val haDeg = Math.toDegrees(acos(cosHa.coerceIn(-1.0, 1.0)))
        val sunriseUtc = solarNoonUtcMin - 4.0 * haDeg
        val sunsetUtc = solarNoonUtcMin + 4.0 * haDeg
        return Triple(sunriseUtc, solarNoonUtcMin, sunsetUtc)
    }

    private fun toJulianDay(year: Int, month: Int, day: Int): Double {
        var y = year
        var m = month
        if (m <= 2) {
            y -= 1
            m += 12
        }
        val a = floor(y / 100.0)
        val b = 2.0 - a + floor(a / 4.0)
        return floor(365.25 * (y + 4716)) + floor(30.6001 * (m + 1)) + day + b - 1524.5
    }

    private fun normalizeDeg(deg: Double): Double {
        var d = deg % 360.0
        if (d < 0) d += 360.0
        return d
    }

    private fun normalizeMinutes(minutes: Double): Double {
        var m = minutes % 1440.0
        if (m < 0) m += 1440.0
        return m
    }

    private fun minutesToHourMinute(totalMinutes: Double): Pair<Int, Int> {
        val rounded = normalizeMinutes(totalMinutes).roundToInt() % 1440
        return (rounded / 60) to (rounded % 60)
    }

    fun formatUtcOffset(offsetMillis: Int): String {
        val totalMinutes = offsetMillis / 60_000
        val sign = if (totalMinutes >= 0) "+" else "-"
        val absMinutes = kotlin.math.abs(totalMinutes)
        val hours = absMinutes / 60
        val mins = absMinutes % 60
        return if (mins == 0) "UTC$sign$hours" else String.format("UTC%s%d:%02d", sign, hours, mins)
    }

    /**
     * Parses ISO-8601 local timestamp returned by Open-Meteo (e.g., "2026-12-03T06:34")
     * into minutes from midnight.
     */
    fun parseIsoLocalTimeMinutes(isoString: String): Double? {
        val timePart = isoString.substringAfter('T', missingDelimiterValue = "")
        val pieces = timePart.split(":")
        if (pieces.size < 2) return null
        val h = pieces[0].toIntOrNull() ?: return null
        val m = pieces[1].take(2).toIntOrNull() ?: return null
        return h * 60.0 + m
    }
}
