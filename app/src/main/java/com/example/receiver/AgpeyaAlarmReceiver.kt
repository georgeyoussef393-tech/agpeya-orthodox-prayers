package com.example.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.example.alarm.AgpeyaAlarmScheduler
import com.example.data.db.AgpeyaDatabase
import com.example.data.model.PrayerId
import com.example.data.repository.AgpeyaRepository
import com.example.location.AgpeyaLocationManager
import com.example.service.AgpeyaNotificationHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.TimeZone

class AgpeyaAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val prayerCode = intent.getStringExtra("EXTRA_PRAYER_CODE") ?: return
        val prayerId = PrayerId.fromCode(prayerCode)
        val pendingResult = goAsync()

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val database = AgpeyaDatabase.getDatabase(context)
                val repository = AgpeyaRepository(database.prayerLogDao(), context)

                if (intent.action == AgpeyaAlarmScheduler.ACTION_MARK_PRAYED_FROM_NOTIFICATION) {
                    val todayString = AgpeyaRepository.getTodayString()
                    val already = repository.isPrayerPrayedOnDate(prayerId.code, todayString)
                    if (!already) {
                        repository.logPrayer(prayerId)
                    }
                    AgpeyaNotificationHelper.cancelPrayerNotification(context, prayerId)
                    Log.d("AgpeyaAlarmReceiver", "Logged prayer ${prayerId.code} directly from push notification action")
                    return@launch
                }

                val hour = intent.getIntExtra("EXTRA_HOUR", -1)
                val minute = intent.getIntExtra("EXTRA_MINUTE", -1)
                Log.d("AgpeyaAlarmReceiver", "Received alarm for prayer: $prayerCode")

                val setting = repository.getAlarmSetting(prayerId)
                val lang = repository.getSavedLanguage()

                if (setting.isEnabled) {
                    val todayString = AgpeyaRepository.getTodayString()
                    val isAlreadyPrayedToday = repository.isPrayerPrayedOnDate(prayerId.code, todayString)

                    val activeTzId = if (repository.isAutoTimezoneSyncEnabled()) {
                        TimeZone.getDefault().id
                    } else {
                        repository.getSelectedTimezoneId()
                    }
                    val activeTz = TimeZone.getTimeZone(activeTzId)

                    if (isAlreadyPrayedToday) {
                        Log.d("AgpeyaAlarmReceiver", "Skipping notification for ${prayerId.code} (already prayed on $todayString)")
                    } else {
                        val isQuiet = repository.isQuietHoursEnabled()
                        val currentHourInTargetTz = Calendar.getInstance(activeTz).get(Calendar.HOUR_OF_DAY)
                        val quietStart = repository.getQuietHoursStartHour()
                        val quietEnd = repository.getQuietHoursEndHour()

                        val inQuietWindow = if (isQuiet) {
                            if (quietStart > quietEnd) {
                                currentHourInTargetTz >= quietStart || currentHourInTargetTz < quietEnd
                            } else {
                                currentHourInTargetTz in quietStart until quietEnd
                            }
                        } else {
                            false
                        }

                        val effectiveSound = if (inQuietWindow) false else setting.soundEnabled
                        val effectiveVibrate = if (inQuietWindow) false else setting.vibrateEnabled

                        val isArabic = lang == com.example.localization.AppLanguage.ARABIC ||
                            lang == com.example.localization.AppLanguage.SYRIAN_ARABIC ||
                            lang == com.example.localization.AppLanguage.SYRIAC
                        val locState = AgpeyaLocationManager.getSavedLocationState(context)
                        val subText = "📍 ${locState.getLocationLabel(isArabic)} • ${locState.gmtOffsetLabel}"

                        AgpeyaNotificationHelper.showPrayerNotification(
                            context = context,
                            prayerId = prayerId,
                            lang = lang,
                            soundEnabled = effectiveSound,
                            vibrateEnabled = effectiveVibrate,
                            soundId = setting.soundId,
                            locationSubText = subText
                        )
                    }

                    // Reschedule for next day (recalculating tomorrow's solar time if Location Auto is active)
                    val targetHour = if (hour >= 0) hour else setting.hour
                    val targetMinute = if (minute >= 0) minute else setting.minute
                    AgpeyaAlarmScheduler.scheduleAlarm(
                        context = context,
                        prayerId = prayerId,
                        hour = targetHour,
                        minute = targetMinute,
                        recalculateForTomorrowIfNeeded = true
                    )
                }
            } finally {
                pendingResult.finish()
            }
        }
    }
}
