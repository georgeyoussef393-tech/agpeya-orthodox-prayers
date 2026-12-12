package com.example.location

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

@JsonClass(generateAdapter = true)
data class OpenMeteoDailySolar(
    val time: List<String> = emptyList(),
    val sunrise: List<String> = emptyList(),
    val sunset: List<String> = emptyList()
)

@JsonClass(generateAdapter = true)
data class OpenMeteoSolarResponse(
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    @Json(name = "utc_offset_seconds")
    val utcOffsetSeconds: Int = 0,
    val timezone: String = "",
    @Json(name = "timezone_abbreviation")
    val timezoneAbbreviation: String = "",
    val daily: OpenMeteoDailySolar? = null
)

interface OpenMeteoSolarApi {
    @GET("v1/forecast")
    suspend fun getSolarTimes(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("daily") daily: String = "sunrise,sunset",
        @Query("timezone") timezone: String = "auto",
        @Query("forecast_days") forecastDays: Int = 2
    ): OpenMeteoSolarResponse
}

/**
 * Fetches authoritative IANA timezone, UTC offset, and solar sunrise/sunset times
 * for any geographic coordinates on Earth using Open-Meteo (zero API key required),
 * with seamless offline fallback to [AgpeyaSolarCalculator].
 */
object LocationPrayerApiService {
    private const val BASE_URL = "https://api.open-meteo.com/"

    private val api: OpenMeteoSolarApi by lazy {
        val client = OkHttpClient.Builder()
            .connectTimeout(5, TimeUnit.SECONDS)
            .readTimeout(5, TimeUnit.SECONDS)
            .build()

        val moshi = Moshi.Builder().build()

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(OpenMeteoSolarApi::class.java)
    }

    suspend fun fetchSolarTimesForCoordinates(
        latitude: Double,
        longitude: Double
    ): OpenMeteoSolarResponse? {
        return try {
            val response = api.getSolarTimes(latitude = latitude, longitude = longitude)
            if (response.timezone.isNotBlank() && response.daily?.sunrise?.isNotEmpty() == true) {
                response
            } else {
                null
            }
        } catch (_: Exception) {
            null
        }
    }
}
