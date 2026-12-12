package com.example.location

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Address
import android.location.Geocoder
import android.location.Location
import android.location.LocationManager
import android.os.Build
import android.util.Log
import androidx.core.content.ContextCompat
import com.example.alarm.AgpeyaAlarmScheduler
import com.example.data.db.AgpeyaDatabase
import com.example.data.model.PrayerAlarmSetting
import com.example.data.model.PrayerId
import com.example.data.repository.AgpeyaRepository
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.coroutines.resume

data class LocationPrayerState(
    val isLocationBasedEnabled: Boolean,
    val latitude: Double,
    val longitude: Double,
    val cityNameAr: String,
    val cityNameEn: String,
    val countryNameAr: String,
    val countryNameEn: String,
    val timezoneId: String,
    val gmtOffsetLabel: String,
    val isDaylightSaving: Boolean,
    val sunriseFormatted: String,
    val sunsetFormatted: String,
    val solarNoonFormatted: String,
    val locationSource: String,
    val lastSyncedMillis: Long
) {
    fun getLocationLabel(isArabic: Boolean): String {
        val city = if (isArabic) cityNameAr else cityNameEn
        val country = if (isArabic) countryNameAr else countryNameEn
        return if (country.isNotBlank() && country != city) "$city، $country" else city
    }
}

/**
 * Coordinates real GPS/network location acquisition, reverse geocoding,
 * API/NOAA solar prayer time calculation, global IANA timezone resolution,
 * and automatic rescheduling of Agpeya push notifications.
 */
object AgpeyaLocationManager {
    private const val TAG = "AgpeyaLocationManager"
    private const val PREFS_NAME = "agpeya_location_prefs"

    private const val KEY_LOCATION_ENABLED = "location_based_timing_enabled"
    private const val KEY_LAT = "last_latitude"
    private const val KEY_LON = "last_longitude"
    private const val KEY_CITY_AR = "city_name_ar"
    private const val KEY_CITY_EN = "city_name_en"
    private const val KEY_COUNTRY_AR = "country_name_ar"
    private const val KEY_COUNTRY_EN = "country_name_en"
    private const val KEY_TZ_ID = "resolved_timezone_id"
    private const val KEY_GMT_OFFSET = "gmt_offset_label"
    private const val KEY_DST = "is_dst"
    private const val KEY_SUNRISE = "sunrise_formatted"
    private const val KEY_SUNSET = "sunset_formatted"
    private const val KEY_NOON = "noon_formatted"
    private const val KEY_SOURCE = "location_source"
    private const val KEY_LAST_SYNC = "last_synced_millis"

    fun hasLocationPermission(context: Context): Boolean {
        val coarse = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        val fine = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        return coarse || fine
    }

    fun isLocationBasedTimingEnabled(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_LOCATION_ENABLED, true)
    }

    fun setLocationBasedTimingEnabled(context: Context, enabled: Boolean) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_LOCATION_ENABLED, enabled).apply()
    }

    fun getSavedLocationState(context: Context): LocationPrayerState {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val defaultCity = WorldCityTimezones.findByTimezoneOrOffset(TimeZone.getDefault().id)
        val tzId = prefs.getString(KEY_TZ_ID, TimeZone.getDefault().id) ?: TimeZone.getDefault().id
        val tz = TimeZone.getTimeZone(tzId)
        val now = Date()
        val defaultGmt = AgpeyaSolarCalculator.formatUtcOffset(tz.getOffset(now.time))

        return LocationPrayerState(
            isLocationBasedEnabled = prefs.getBoolean(KEY_LOCATION_ENABLED, true),
            latitude = java.lang.Double.longBitsToDouble(
                prefs.getLong(KEY_LAT, java.lang.Double.doubleToRawLongBits(defaultCity.latitude))
            ),
            longitude = java.lang.Double.longBitsToDouble(
                prefs.getLong(KEY_LON, java.lang.Double.doubleToRawLongBits(defaultCity.longitude))
            ),
            cityNameAr = prefs.getString(KEY_CITY_AR, defaultCity.nameAr) ?: defaultCity.nameAr,
            cityNameEn = prefs.getString(KEY_CITY_EN, defaultCity.nameEn) ?: defaultCity.nameEn,
            countryNameAr = prefs.getString(KEY_COUNTRY_AR, defaultCity.countryAr) ?: defaultCity.countryAr,
            countryNameEn = prefs.getString(KEY_COUNTRY_EN, defaultCity.countryEn) ?: defaultCity.countryEn,
            timezoneId = tzId,
            gmtOffsetLabel = prefs.getString(KEY_GMT_OFFSET, defaultGmt) ?: defaultGmt,
            isDaylightSaving = prefs.getBoolean(KEY_DST, tz.inDaylightTime(now)),
            sunriseFormatted = prefs.getString(KEY_SUNRISE, "06:00") ?: "06:00",
            sunsetFormatted = prefs.getString(KEY_SUNSET, "18:00") ?: "18:00",
            solarNoonFormatted = prefs.getString(KEY_NOON, "12:00") ?: "12:00",
            locationSource = prefs.getString(KEY_SOURCE, "TIMEZONE_SOLAR") ?: "TIMEZONE_SOLAR",
            lastSyncedMillis = prefs.getLong(KEY_LAST_SYNC, 0L)
        )
    }

    private fun saveLocationState(context: Context, state: LocationPrayerState) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit()
            .putBoolean(KEY_LOCATION_ENABLED, state.isLocationBasedEnabled)
            .putLong(KEY_LAT, java.lang.Double.doubleToRawLongBits(state.latitude))
            .putLong(KEY_LON, java.lang.Double.doubleToRawLongBits(state.longitude))
            .putString(KEY_CITY_AR, state.cityNameAr)
            .putString(KEY_CITY_EN, state.cityNameEn)
            .putString(KEY_COUNTRY_AR, state.countryNameAr)
            .putString(KEY_COUNTRY_EN, state.countryNameEn)
            .putString(KEY_TZ_ID, state.timezoneId)
            .putString(KEY_GMT_OFFSET, state.gmtOffsetLabel)
            .putBoolean(KEY_DST, state.isDaylightSaving)
            .putString(KEY_SUNRISE, state.sunriseFormatted)
            .putString(KEY_SUNSET, state.sunsetFormatted)
            .putString(KEY_NOON, state.solarNoonFormatted)
            .putString(KEY_SOURCE, state.locationSource)
            .putLong(KEY_LAST_SYNC, state.lastSyncedMillis)
            .apply()
    }

    /**
     * Fetches the user's real geographic coordinates (if permission granted), resolves
     * city/country & authoritative IANA timezone, calculates exact local prayer hours
     * via Open-Meteo + NOAA astronomical equations, and reschedules all push notifications.
     */
    suspend fun syncLocationAndPrayerTimes(
        context: Context,
        useDeviceGps: Boolean = true
    ): LocationPrayerState = withContext(Dispatchers.IO) {
        val existing = getSavedLocationState(context)
        var targetLat = existing.latitude
        var targetLon = existing.longitude
        var cityAr = existing.cityNameAr
        var cityEn = existing.cityNameEn
        var countryAr = existing.countryNameAr
        var countryEn = existing.countryNameEn
        var fallbackSource = "TIMEZONE_SOLAR"

        if (useDeviceGps && hasLocationPermission(context)) {
            val deviceLocation = fetchBestDeviceLocation(context)
            if (deviceLocation != null) {
                targetLat = deviceLocation.latitude
                targetLon = deviceLocation.longitude
                fallbackSource = "GPS_SOLAR"

                val geo = reverseGeocodeCity(context, targetLat, targetLon)
                if (geo != null) {
                    cityAr = geo.first
                    countryAr = geo.second
                    cityEn = geo.third
                    countryEn = geo.fourth
                } else {
                    val nearest = WorldCityTimezones.findNearestCity(targetLat, targetLon)
                    cityAr = nearest.nameAr
                    countryAr = nearest.countryAr
                    cityEn = nearest.nameEn
                    countryEn = nearest.countryEn
                }
            }
        } else if (existing.lastSyncedMillis == 0L) {
            val cityFromTz = WorldCityTimezones.findByTimezoneOrOffset(TimeZone.getDefault().id)
            targetLat = cityFromTz.latitude
            targetLon = cityFromTz.longitude
            cityAr = cityFromTz.nameAr
            cityEn = cityFromTz.nameEn
            countryAr = cityFromTz.countryAr
            countryEn = cityFromTz.countryEn
        }

        val apiResponse = LocationPrayerApiService.fetchSolarTimesForCoordinates(targetLat, targetLon)
        val resolvedTzId = apiResponse?.timezone?.takeIf { it.isNotBlank() }
            ?: if (useDeviceGps && hasLocationPermission(context)) TimeZone.getDefault().id else existing.timezoneId
        val targetTz = TimeZone.getTimeZone(resolvedTzId)

        val schedule = buildScheduleForDate(
            latitude = targetLat,
            longitude = targetLon,
            timeZone = targetTz,
            apiResponse = apiResponse,
            fallbackSource = fallbackSource
        )

        val newState = LocationPrayerState(
            isLocationBasedEnabled = true,
            latitude = targetLat,
            longitude = targetLon,
            cityNameAr = cityAr,
            cityNameEn = cityEn,
            countryNameAr = countryAr,
            countryNameEn = countryEn,
            timezoneId = targetTz.id,
            gmtOffsetLabel = schedule.gmtOffsetLabel,
            isDaylightSaving = schedule.isDaylightSaving,
            sunriseFormatted = schedule.formattedSunrise(),
            sunsetFormatted = schedule.formattedSunset(),
            solarNoonFormatted = String.format("%02d:%02d", schedule.solarNoonHour, schedule.solarNoonMinute),
            locationSource = schedule.source,
            lastSyncedMillis = System.currentTimeMillis()
        )

        applyScheduleAndReschedule(context, newState, schedule)
        newState
    }

    /**
     * Switches active prayer schedule to a chosen global city/country,
     * recalculating exact solar times & IANA timezone for that country.
     */
    suspend fun applyWorldCity(
        context: Context,
        city: WorldCityPreset
    ): LocationPrayerState = withContext(Dispatchers.IO) {
        val apiResponse = LocationPrayerApiService.fetchSolarTimesForCoordinates(city.latitude, city.longitude)
        val resolvedTzId = apiResponse?.timezone?.takeIf { it.isNotBlank() } ?: city.timezoneId
        val targetTz = TimeZone.getTimeZone(resolvedTzId)

        val schedule = buildScheduleForDate(
            latitude = city.latitude,
            longitude = city.longitude,
            timeZone = targetTz,
            apiResponse = apiResponse,
            fallbackSource = "CITY_SOLAR"
        )

        val newState = LocationPrayerState(
            isLocationBasedEnabled = true,
            latitude = city.latitude,
            longitude = city.longitude,
            cityNameAr = city.nameAr,
            cityNameEn = city.nameEn,
            countryNameAr = city.countryAr,
            countryNameEn = city.countryEn,
            timezoneId = targetTz.id,
            gmtOffsetLabel = schedule.gmtOffsetLabel,
            isDaylightSaving = schedule.isDaylightSaving,
            sunriseFormatted = schedule.formattedSunrise(),
            sunsetFormatted = schedule.formattedSunset(),
            solarNoonFormatted = String.format("%02d:%02d", schedule.solarNoonHour, schedule.solarNoonMinute),
            locationSource = if (apiResponse != null) "CITY_API" else "CITY_SOLAR",
            lastSyncedMillis = System.currentTimeMillis()
        )

        applyScheduleAndReschedule(context, newState, schedule)
        newState
    }

    /**
     * Pure offline recalculation for today or tomorrow (e.g. from BroadcastReceiver on DATE_CHANGED
     * or TIMEZONE_CHANGED without blocking on network).
     */
    fun recalculateOfflineForTimezone(
        context: Context,
        overrideTimezoneId: String? = null
    ): LocationPrayerState {
        val existing = getSavedLocationState(context)
        val tzId = overrideTimezoneId ?: if (existing.locationSource.startsWith("CITY")) {
            existing.timezoneId
        } else {
            TimeZone.getDefault().id
        }
        val targetTz = TimeZone.getTimeZone(tzId)

        val city = if (existing.locationSource.startsWith("GPS")) {
            null
        } else if (existing.locationSource.startsWith("CITY")) {
            null
        } else {
            WorldCityTimezones.findByTimezoneOrOffset(tzId)
        }

        val lat = city?.latitude ?: existing.latitude
        val lon = city?.longitude ?: existing.longitude

        val schedule = AgpeyaSolarCalculator.calculateForLocation(
            latitude = lat,
            longitude = lon,
            timeZone = targetTz,
            dateMillis = System.currentTimeMillis(),
            source = "OFFLINE_SOLAR"
        )

        val updatedState = existing.copy(
            latitude = lat,
            longitude = lon,
            cityNameAr = city?.nameAr ?: existing.cityNameAr,
            cityNameEn = city?.nameEn ?: existing.cityNameEn,
            countryNameAr = city?.countryAr ?: existing.countryNameAr,
            countryNameEn = city?.countryEn ?: existing.countryNameEn,
            timezoneId = targetTz.id,
            gmtOffsetLabel = schedule.gmtOffsetLabel,
            isDaylightSaving = schedule.isDaylightSaving,
            sunriseFormatted = schedule.formattedSunrise(),
            sunsetFormatted = schedule.formattedSunset(),
            solarNoonFormatted = String.format("%02d:%02d", schedule.solarNoonHour, schedule.solarNoonMinute),
            locationSource = schedule.source,
            lastSyncedMillis = System.currentTimeMillis()
        )

        applyScheduleAndReschedule(context, updatedState, schedule)
        return updatedState
    }

    /**
     * Computes exact (hour, minute) for a specific prayer on a specific date offset
     * (e.g. tomorrow when rescheduling after today's notification fired) in the target timezone.
     */
    fun getPrayerHourMinuteForDate(
        context: Context,
        prayerId: PrayerId,
        targetTimezone: TimeZone,
        dateMillis: Long
    ): Pair<Int, Int>? {
        if (!isLocationBasedTimingEnabled(context)) return null
        val state = getSavedLocationState(context)
        val schedule = AgpeyaSolarCalculator.calculateForLocation(
            latitude = state.latitude,
            longitude = state.longitude,
            timeZone = targetTimezone,
            dateMillis = dateMillis,
            source = "NOAA_SOLAR"
        )
        return schedule.prayerTimes[prayerId]
    }

    private fun buildScheduleForDate(
        latitude: Double,
        longitude: Double,
        timeZone: TimeZone,
        apiResponse: OpenMeteoSolarResponse?,
        fallbackSource: String
    ): SolarPrayerSchedule {
        val srIso = apiResponse?.daily?.sunrise?.firstOrNull()
        val ssIso = apiResponse?.daily?.sunset?.firstOrNull()
        val srMin = srIso?.let { AgpeyaSolarCalculator.parseIsoLocalTimeMinutes(it) }
        val ssMin = ssIso?.let { AgpeyaSolarCalculator.parseIsoLocalTimeMinutes(it) }

        return if (srMin != null && ssMin != null) {
            val nowMs = System.currentTimeMillis()
            val offsetMs = timeZone.getOffset(nowMs)
            AgpeyaSolarCalculator.computeScheduleFromSunriseSunsetMinutes(
                latitude = latitude,
                longitude = longitude,
                timezoneId = timeZone.id,
                gmtOffsetLabel = AgpeyaSolarCalculator.formatUtcOffset(offsetMs),
                isDst = timeZone.inDaylightTime(Date(nowMs)),
                sunriseLocalMinutes = srMin,
                sunsetLocalMinutes = ssMin,
                source = if (fallbackSource.startsWith("GPS")) "GPS_API" else "CITY_API"
            )
        } else {
            AgpeyaSolarCalculator.calculateForLocation(
                latitude = latitude,
                longitude = longitude,
                timeZone = timeZone,
                dateMillis = System.currentTimeMillis(),
                source = fallbackSource
            )
        }
    }

    private fun applyScheduleAndReschedule(
        context: Context,
        state: LocationPrayerState,
        schedule: SolarPrayerSchedule
    ) {
        saveLocationState(context, state)

        val db = AgpeyaDatabase.getDatabase(context)
        val repository = AgpeyaRepository(db.prayerLogDao(), context)

        if (state.isLocationBasedEnabled) {
            repository.saveSelectedTimezoneId(state.timezoneId)
            // Keep auto timezone sync aligned with whether location uses a remote city or local GPS
            val isRemoteCity = state.locationSource.startsWith("CITY")
            if (isRemoteCity) {
                repository.setAutoTimezoneSyncEnabled(false)
            }

            PrayerId.canonicalPrayers.forEach { prayerId ->
                val current = repository.getAlarmSetting(prayerId)
                val (newH, newM) = schedule.prayerTimes[prayerId] ?: (prayerId.defaultHour to prayerId.defaultMinute)
                repository.saveAlarmSettingLocally(
                    PrayerAlarmSetting(
                        prayerCode = prayerId.code,
                        hour = newH,
                        minute = newM,
                        isEnabled = current.isEnabled,
                        soundEnabled = current.soundEnabled,
                        vibrateEnabled = current.vibrateEnabled,
                        soundId = current.soundId
                    )
                )
            }
        }

        AgpeyaAlarmScheduler.rescheduleAllActiveAlarms(context, overrideTimezoneId = state.timezoneId)
    }

    @SuppressLint("MissingPermission")
    private suspend fun fetchBestDeviceLocation(context: Context): Location? {
        if (!hasLocationPermission(context)) return null

        val fusedResult = withTimeoutOrNull(6000L) {
            try {
                val client = LocationServices.getFusedLocationProviderClient(context)
                val current = suspendCancellableCoroutine<Location?> { cont ->
                    val cts = CancellationTokenSource()
                    cont.invokeOnCancellation { cts.cancel() }
                    client.getCurrentLocation(Priority.PRIORITY_BALANCED_POWER_ACCURACY, cts.token)
                        .addOnSuccessListener { loc -> if (cont.isActive) cont.resume(loc) }
                        .addOnFailureListener { if (cont.isActive) cont.resume(null) }
                }
                if (current != null) return@withTimeoutOrNull current

                suspendCancellableCoroutine<Location?> { cont ->
                    client.lastLocation
                        .addOnSuccessListener { loc -> if (cont.isActive) cont.resume(loc) }
                        .addOnFailureListener { if (cont.isActive) cont.resume(null) }
                }
            } catch (e: Exception) {
                Log.w(TAG, "FusedLocationProvider unavailable: ${e.message}")
                null
            }
        }

        if (fusedResult != null) return fusedResult

        // Graceful fallback to Android LocationManager (Network / Passive provider)
        return try {
            val lm = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager ?: return null
            val providers = listOf(LocationManager.NETWORK_PROVIDER, LocationManager.GPS_PROVIDER, LocationManager.PASSIVE_PROVIDER)
            providers.firstNotNullOfOrNull { provider ->
                try {
                    if (lm.isProviderEnabled(provider)) lm.getLastKnownLocation(provider) else null
                } catch (_: SecurityException) {
                    null
                }
            }
        } catch (e: Exception) {
            Log.w(TAG, "LocationManager fallback error: ${e.message}")
            null
        }
    }

    private data class Quad(val first: String, val second: String, val third: String, val fourth: String)

    private suspend fun reverseGeocodeCity(
        context: Context,
        latitude: Double,
        longitude: Double
    ): Quad? {
        if (!Geocoder.isPresent()) return null
        return try {
            val addrAr = lookupAddress(context, latitude, longitude, Locale("ar"))
            val addrEn = lookupAddress(context, latitude, longitude, Locale.ENGLISH)

            val cityAr = addrAr?.locality ?: addrAr?.subAdminArea ?: addrAr?.adminArea
            val countryAr = addrAr?.countryName ?: ""
            val cityEn = addrEn?.locality ?: addrEn?.subAdminArea ?: addrEn?.adminArea ?: cityAr
            val countryEn = addrEn?.countryName ?: countryAr

            if (!cityAr.isNullOrBlank() && !cityEn.isNullOrBlank()) {
                Quad(cityAr, countryAr, cityEn, countryEn)
            } else {
                null
            }
        } catch (e: Exception) {
            Log.w(TAG, "Geocoder lookup failed: ${e.message}")
            null
        }
    }

    @Suppress("DEPRECATION")
    private suspend fun lookupAddress(
        context: Context,
        latitude: Double,
        longitude: Double,
        locale: Locale
    ): Address? {
        val geocoder = Geocoder(context, locale)
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            withTimeoutOrNull(3000L) {
                suspendCancellableCoroutine { cont ->
                    geocoder.getFromLocation(latitude, longitude, 1) { addresses ->
                        if (cont.isActive) cont.resume(addresses.firstOrNull())
                    }
                }
            }
        } else {
            try {
                geocoder.getFromLocation(latitude, longitude, 1)?.firstOrNull()
            } catch (_: Exception) {
                null
            }
        }
    }
}
