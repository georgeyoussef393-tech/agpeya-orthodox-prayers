package com.example.location

import com.example.alarm.AgpeyaAlarmScheduler
import com.example.data.model.PrayerId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Calendar
import java.util.TimeZone

class AgpeyaSolarCalculatorTest {

    @Test
    fun cairoWinterAndSummerSolarTimesAreAccurateAndComplete() {
        val cairoTz = TimeZone.getTimeZone("Africa/Cairo")
        val winterDate = Calendar.getInstance(cairoTz).apply {
            set(2026, Calendar.DECEMBER, 21, 12, 0, 0)
        }.timeInMillis

        val winterSchedule = AgpeyaSolarCalculator.calculateForLocation(
            latitude = 30.0444,
            longitude = 31.2357,
            timeZone = cairoTz,
            dateMillis = winterDate
        )

        assertEquals(8, winterSchedule.prayerTimes.size)
        assertEquals("UTC+2", winterSchedule.gmtOffsetLabel)
        assertTrue("Cairo Dec sunrise hour should be 6", winterSchedule.sunriseHour == 6)
        assertTrue("Cairo Dec sunset hour should be 16 or 17", winterSchedule.sunsetHour in 16..17)

        // Verify Prime == Sunrise and Sext == Solar Noon
        assertEquals(winterSchedule.sunriseHour to winterSchedule.sunriseMinute, winterSchedule.prayerTimes[PrayerId.PRIME])
        assertEquals(winterSchedule.solarNoonHour to winterSchedule.solarNoonMinute, winterSchedule.prayerTimes[PrayerId.SEXT])
    }

    @Test
    fun southernHemisphereAndDstWorkAcrossWorldTimezones() {
        val sydneyTz = TimeZone.getTimeZone("Australia/Sydney")
        val decSummer = Calendar.getInstance(sydneyTz).apply {
            set(2026, Calendar.DECEMBER, 15, 12, 0, 0)
        }.timeInMillis

        val sydneySchedule = AgpeyaSolarCalculator.calculateForLocation(
            latitude = -33.8688,
            longitude = 151.2093,
            timeZone = sydneyTz,
            dateMillis = decSummer
        )

        assertTrue("Sydney Dec should observe DST", sydneySchedule.isDaylightSaving)
        assertEquals("UTC+11", sydneySchedule.gmtOffsetLabel)
        // Southern hemisphere December = long summer days: early sunrise (~5h), late sunset (~19-20h)
        assertTrue("Sydney Dec sunrise should be 5..6", sydneySchedule.sunriseHour in 5..6)
        assertTrue("Sydney Dec sunset should be 19..20", sydneySchedule.sunsetHour in 19..20)
    }

    @Test
    fun polarLatitudeDoesNotCrashAndReturnsValidFallback() {
        val utc = TimeZone.getTimeZone("UTC")
        val solstice = Calendar.getInstance(utc).apply {
            set(2026, Calendar.JUNE, 21, 12, 0, 0)
        }.timeInMillis

        val arctic = AgpeyaSolarCalculator.calculateForLocation(
            latitude = 85.0,
            longitude = 0.0,
            timeZone = utc,
            dateMillis = solstice
        )

        assertEquals(8, arctic.prayerTimes.size)
        PrayerId.canonicalPrayers.forEach { prayerId ->
            val (h, m) = arctic.prayerTimes[prayerId]!!
            assertTrue(h in 0..23)
            assertTrue(m in 0..59)
        }
    }

    @Test
    fun alarmTriggerMatchesTargetCountryWallClockAcrossTimezones() {
        val newYorkTz = TimeZone.getTimeZone("America/New_York")
        val tokyoTz = TimeZone.getTimeZone("Asia/Tokyo")
        val refNow = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
            set(2026, Calendar.DECEMBER, 3, 10, 0, 0)
        }.timeInMillis

        val nySchedule = AgpeyaSolarCalculator.calculateForLocation(40.7128, -74.0060, newYorkTz, refNow)
        val (nyPrimeH, nyPrimeM) = nySchedule.prayerTimes[PrayerId.PRIME]!!

        val triggerUtc = AgpeyaAlarmScheduler.calculateNextTriggerTimeMillis(
            hour = nyPrimeH,
            minute = nyPrimeM,
            targetTimezone = newYorkTz,
            leadTimeMinutes = 0,
            referenceNowMillis = refNow
        )

        val calInNy = Calendar.getInstance(newYorkTz).apply { timeInMillis = triggerUtc }
        assertEquals(nyPrimeH, calInNy.get(Calendar.HOUR_OF_DAY))
        assertEquals(nyPrimeM, calInNy.get(Calendar.MINUTE))

        val tokyoSchedule = AgpeyaSolarCalculator.calculateForLocation(35.6762, 139.6503, tokyoTz, refNow)
        assertEquals("UTC+9", tokyoSchedule.gmtOffsetLabel)
        assertFalse(nySchedule.gmtOffsetLabel == tokyoSchedule.gmtOffsetLabel)
    }

    @Test
    fun worldCityCatalogSupportsArabicAndEnglishSearch() {
        assertTrue(WorldCityTimezones.globalCities.size >= 35)
        assertTrue(WorldCityTimezones.searchCities("القاهرة").any { it.id == "cairo" })
        assertTrue(WorldCityTimezones.searchCities("New York").any { it.id == "new_york" })
        assertTrue(WorldCityTimezones.searchCities("Sydney").any { it.id == "sydney" })

        val nearestToGiza = WorldCityTimezones.findNearestCity(30.0131, 31.2089)
        assertNotNull(nearestToGiza)
        assertEquals("Africa/Cairo", nearestToGiza.timezoneId)
    }
}
