package com.example.ui.components

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import com.example.ui.animation.AgpeyaMotion
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.outlined.Bedtime
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.alarm.AgpeyaAlarmScheduler
import com.example.location.AgpeyaLocationManager
import com.example.location.WorldCityTimezones
import com.example.localization.AgpeyaStrings
import com.example.localization.AppLanguage
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.viewmodel.AgpeyaViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MultilingualAndNotificationSettings(
    viewModel: AgpeyaViewModel,
    modifier: Modifier = Modifier
) {
    val lang by viewModel.currentLanguage.collectAsState()
    val isBilingual by viewModel.isBilingualEnabled.collectAsState()
    val secondaryLang by viewModel.secondaryLanguage.collectAsState()
    val isPhoneticGuide by viewModel.isPhoneticGuideEnabled.collectAsState()

    val isAutoTimezone by viewModel.isAutoTimezoneSyncEnabled.collectAsState()
    val selectedTzId by viewModel.selectedTimezoneId.collectAsState()
    val tzSyncResult by viewModel.timezoneSyncResult.collectAsState()
    val leadTimeMins by viewModel.notificationLeadTimeMinutes.collectAsState()
    val isQuietHours by viewModel.isQuietHoursEnabled.collectAsState()
    val quietStart by viewModel.quietHoursStartHour.collectAsState()
    val quietEnd by viewModel.quietHoursEndHour.collectAsState()
    val context = LocalContext.current
    val scheduledAlarms by viewModel.scheduledAlarmsList.collectAsState()
    val upcomingAlarm by viewModel.upcomingAlarm.collectAsState()
    val locationState by viewModel.locationPrayerState.collectAsState()
    val isLocationSyncing by viewModel.isLocationSyncing.collectAsState()

    val scope = rememberCoroutineScope()
    var isSyncingAlarms by remember { mutableStateOf(false) }
    var syncSuccessMessage by remember { mutableStateOf<String?>(null) }
    var showTimezoneMenu by remember { mutableStateOf(false) }
    var showCityPickerDialog by remember { mutableStateOf(false) }

    val isArabic = lang == AppLanguage.ARABIC || lang == AppLanguage.SYRIAN_ARABIC || lang == AppLanguage.SYRIAC

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        viewModel.syncLocationAndPrayerTimes(useDeviceGps = granted) { updated ->
            scope.launch {
                syncSuccessMessage = if (isArabic) {
                    "✓ تم ضبط المواقيت حسب ${updated.getLocationLabel(true)} (${updated.gmtOffsetLabel})"
                } else {
                    "✓ Prayer times synced for ${updated.getLocationLabel(false)} (${updated.gmtOffsetLabel})"
                }
                delay(3500)
                syncSuccessMessage = null
            }
        }
    }

    // Worldwide Timezone presets across continents
    val timezonesList = remember(isArabic) {
        val localEntry = TimeZone.getDefault().id to (if (isArabic) "التوقيت المحلي التلقائي للجهاز" else "Local Device Default Timezone")
        val worldEntries = WorldCityTimezones.globalCities
            .distinctBy { it.timezoneId }
            .map { city ->
                val tz = TimeZone.getTimeZone(city.timezoneId)
                val offset = com.example.location.AgpeyaSolarCalculator.formatUtcOffset(tz.getOffset(Date().time))
                city.timezoneId to "${city.displayCityCountry(isArabic)} ($offset)"
            }
        listOf(localEntry) + worldEntries
    }

    Column(modifier = modifier.fillMaxWidth()) {

        // ==========================================
        // 1. MULTILINGUAL SUPPORT & DUAL-LANGUAGE CARD
        // ==========================================
        Text(
            text = if (isArabic) "التحكم في لغة التطبيق بالكامل والدعم متعدد اللغات" else "Global App Language & Multilingual Control",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = GoldPrimary,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = if (isArabic) "التحكم في لغة البرنامج بالكامل: الواجهات، نصوص الصلوات، المزامير، القراءات الإنجيلية، والتبويبات. اختر اللغة الأساسية وعرض النصوص بلغتين متوازيتين" else "Control language for the entire app: UI, prayers, psalms, gospels, and tabs. Choose primary language and configure parallel dual-language reading",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("multilingual_support_card")
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                // Primary App Language Picker Grid / Flow
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Language,
                        contentDescription = null,
                        tint = GoldPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = if (isArabic) "اللغة الرئيسية للتطبيق بالكامل" else "Primary App-Wide Language",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    AppLanguage.entries.forEach { appLang ->
                        val isSelected = appLang == lang
                        val chipBg = if (isSelected) GoldPrimary.copy(alpha = 0.18f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                        val chipBorderColor = if (isSelected) GoldPrimary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(chipBg)
                                .border(1.dp, chipBorderColor, RoundedCornerShape(12.dp))
                                .clickable { viewModel.setLanguage(appLang) }
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                                .testTag("lang_chip_${appLang.code}")
                        ) {
                            Text(
                                text = "${appLang.flagEmoji}  ${appLang.nativeName}",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) GoldPrimary else MaterialTheme.colorScheme.onSurface
                            )
                            if (isSelected) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Selected",
                                    tint = GoldPrimary,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                Spacer(modifier = Modifier.height(12.dp))

                // Bilingual Reading Switch
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { viewModel.setBilingualEnabled(!isBilingual) }
                        .padding(vertical = 6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Translate,
                            contentDescription = null,
                            tint = if (isBilingual) GoldPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (isArabic) "عرض القراءة بلغتين متوازيتين" else "Parallel Bilingual Reading Mode",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isArabic) "إظهار النص القبطي أو الإنجليزي بجانب اللغة الرئيسية أثناء الصلاة" else "Display Coptic or English text alongside primary language during prayer",
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Switch(
                        checked = isBilingual,
                        onCheckedChange = { viewModel.setBilingualEnabled(it) },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.Black,
                            checkedTrackColor = GoldPrimary
                        ),
                        modifier = Modifier.testTag("bilingual_switch")
                    )
                }

                // Secondary Language Dropdown when Bilingual is Enabled
                AnimatedVisibility(
                    visible = isBilingual,
                    enter = AgpeyaMotion.expandSpring(),
                    exit = AgpeyaMotion.shrinkSpring()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                            .padding(12.dp)
                    ) {
                        Text(
                            text = if (isArabic) "اللغة الثانوية الموازية للنص" else "Secondary Parallel Language",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = GoldPrimary
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            AppLanguage.entries.forEach { secLang ->
                                val isSecSelected = secLang == secondaryLang
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (isSecSelected) GoldPrimary else MaterialTheme.colorScheme.surface)
                                        .border(
                                            width = if (isSecSelected) 1.5.dp else 1.dp,
                                            color = if (isSecSelected) GoldPrimary else MaterialTheme.colorScheme.outlineVariant,
                                            shape = RoundedCornerShape(10.dp)
                                        )
                                        .clickable { viewModel.setSecondaryLanguage(secLang) }
                                        .padding(horizontal = 12.dp, vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${secLang.flagEmoji}  ${secLang.nativeName}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSecSelected) Color.Black else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Phonetic Pronunciation Guide Switch
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { viewModel.setPhoneticGuideEnabled(!isPhoneticGuide) }
                        .padding(vertical = 6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Public,
                            contentDescription = null,
                            tint = if (isPhoneticGuide) GoldPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (isArabic) "دليل النطق الصوتي للألحان القبطية" else "Coptic Phonetic Pronunciation Guide",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isArabic) "كتابة الألحان بالحروف العربية/الإنجليزية لتسهيل المتابعة" else "Show phonetic transliteration for Coptic chants and responses",
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Switch(
                        checked = isPhoneticGuide,
                        onCheckedChange = { viewModel.setPhoneticGuideEnabled(it) },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.Black,
                            checkedTrackColor = GoldPrimary
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ==========================================
        // 2. LOCAL TIMEZONE & NOTIFICATION PREFERENCES CARD
        // ==========================================
        Text(
            text = if (isArabic) "تخصيص التوقيت المحلي والتنبيهات الذكية" else "Local Timezone & Notification Preferences",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = GoldPrimary,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = if (isArabic) "ضبط مواعيد صلوات السواعي المحددة حسب منطقتك الزمنية بدقة وتعديل تنبيهاتها" else "Custom time offset, lead-time alerts, and quiet hours for your local timezone",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("timezone_notification_card")
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                // Current Detected Local Timezone Header Banner
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(GoldPrimary.copy(alpha = 0.12f))
                        .padding(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = null,
                        tint = GoldPrimary,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isArabic) "التوقيت المحلي المكتشف للجهاز" else "Detected Local Device Timezone",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = viewModel.getCurrentTimezoneInfo(),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = GoldLight
                        )
                        val currentTimeFormatted = remember {
                            val sdf = SimpleDateFormat("hh:mm a z", Locale.getDefault())
                            sdf.format(Date())
                        }
                        Text(
                            text = "${if (isArabic) "الساعة الآن:" else "Local Time:"} $currentTimeFormatted",
                            style = MaterialTheme.typography.labelSmall,
                            color = GoldPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Location-Based Automatic Prayer Times & Push Notifications Section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))
                        .border(
                            width = 1.dp,
                            color = if (locationState.isLocationBasedEnabled) GoldPrimary.copy(alpha = 0.45f)
                            else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f),
                            shape = RoundedCornerShape(14.dp)
                        )
                        .padding(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                viewModel.setLocationBasedTimingEnabled(!locationState.isLocationBasedEnabled)
                            }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = if (locationState.isLocationBasedEnabled) GoldPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = if (isArabic) "مواقيت الصلوات حسب الموقع الجغرافي" else "Location-Based Solar Prayer Times",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (isArabic) "جلب مواقيت الشروق والظهر والغروب لموقعك وضبط الإشعارات تلقائياً"
                                    else "Fetch sunrise, solar noon & sunset for your coordinates worldwide",
                                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Switch(
                            checked = locationState.isLocationBasedEnabled,
                            onCheckedChange = { viewModel.setLocationBasedTimingEnabled(it) },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.Black,
                                checkedTrackColor = GoldPrimary
                            ),
                            modifier = Modifier.testTag("location_based_timing_switch")
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Location Summary Strip
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.8f))
                            .padding(horizontal = 10.dp, vertical = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.WbSunny,
                            contentDescription = null,
                            tint = GoldPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "📍 ${locationState.getLocationLabel(isArabic)} (${locationState.gmtOffsetLabel})",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            val dstTag = if (locationState.isDaylightSaving) {
                                if (isArabic) " • توقيت صيفي (DST)" else " • DST Active"
                            } else ""
                            Text(
                                text = if (isArabic) {
                                    "الشروق ${locationState.sunriseFormatted} • الظهر ${locationState.solarNoonFormatted} • الغروب ${locationState.sunsetFormatted}$dstTag"
                                } else {
                                    "Sunrise ${locationState.sunriseFormatted} • Noon ${locationState.solarNoonFormatted} • Sunset ${locationState.sunsetFormatted}$dstTag"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.5.sp),
                                color = GoldLight
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = {
                                if (AgpeyaLocationManager.hasLocationPermission(context)) {
                                    viewModel.syncLocationAndPrayerTimes(useDeviceGps = true) { updated ->
                                        scope.launch {
                                            syncSuccessMessage = if (isArabic) {
                                                "✓ تم تحديث الموقع إلى ${updated.getLocationLabel(true)} (${updated.gmtOffsetLabel})"
                                            } else {
                                                "✓ Location updated to ${updated.getLocationLabel(false)} (${updated.gmtOffsetLabel})"
                                            }
                                            delay(3500)
                                            syncSuccessMessage = null
                                        }
                                    }
                                } else {
                                    locationPermissionLauncher.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
                                }
                            },
                            enabled = !isLocationSyncing,
                            colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("gps_refresh_location_btn")
                        ) {
                            if (isLocationSyncing) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(16.dp),
                                    strokeWidth = 2.dp,
                                    color = Color.Black
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.MyLocation,
                                    contentDescription = null,
                                    tint = Color.Black,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isArabic) "تحديد موقعي (GPS)" else "Detect GPS Location",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black,
                                maxLines = 1
                            )
                        }

                        OutlinedButton(
                            onClick = { showCityPickerDialog = true },
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("choose_world_city_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Public,
                                contentDescription = null,
                                tint = GoldPrimary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isArabic) "اختيار دولة / مدينة" else "Choose World City",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )
                        }
                    }

                    // Exact Alarm Permission notice on Android 12+ if disabled by OS
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && !AgpeyaAlarmScheduler.canScheduleExactAlarms(context)) {
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = {
                                val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM).apply {
                                    data = Uri.parse("package:${context.packageName}")
                                    flags = Intent.FLAG_ACTIVITY_NEW_TASK
                                }
                                runCatching { context.startActivity(intent) }
                            },
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("grant_exact_alarm_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.NotificationsActive,
                                contentDescription = null,
                                tint = GoldPrimary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isArabic) "تفعيل دقة التنبيهات الفورية في النظام" else "Allow Exact Prayer Alerts in System",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Auto-Detect Local Timezone Switch
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { viewModel.setAutoTimezoneSyncEnabled(!isAutoTimezone) }
                        .padding(vertical = 6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Sync,
                            contentDescription = null,
                            tint = if (isAutoTimezone) GoldPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (isArabic) "مزامنة التوقيت المحلي التلقائي" else "Auto-Sync with Local Device Timezone",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isArabic) "تعديل مواعيد التنبيهات تلقائياً عند السفر أو تغيير المنطقة الزمنية" else "Recalibrate alarm schedules automatically when travelling across timezones",
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Switch(
                        checked = isAutoTimezone,
                        onCheckedChange = { viewModel.setAutoTimezoneSyncEnabled(it) },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.Black,
                            checkedTrackColor = GoldPrimary
                        ),
                        modifier = Modifier.testTag("auto_timezone_switch")
                    )
                }

                // Custom Timezone Override Selector Dropdown
                AnimatedVisibility(
                    visible = !isAutoTimezone,
                    enter = AgpeyaMotion.expandSpring(),
                    exit = AgpeyaMotion.shrinkSpring()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showTimezoneMenu = true },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Default.Public,
                                contentDescription = null,
                                tint = GoldPrimary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            val currentTzName = timezonesList.find { it.first == selectedTzId }?.second ?: selectedTzId
                            Text(
                                text = currentTzName,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = GoldLight,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        DropdownMenu(
                            expanded = showTimezoneMenu,
                            onDismissRequest = { showTimezoneMenu = false }
                        ) {
                            timezonesList.forEach { (tzId, label) ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = label,
                                            fontWeight = if (selectedTzId == tzId) FontWeight.Bold else FontWeight.Normal,
                                            color = if (selectedTzId == tzId) GoldPrimary else MaterialTheme.colorScheme.onSurface
                                        )
                                    },
                                    onClick = {
                                        viewModel.setSelectedTimezoneId(tzId)
                                        showTimezoneMenu = false
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                Spacer(modifier = Modifier.height(14.dp))

                // Lead-Time Reminder Customization
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Timer,
                        contentDescription = null,
                        tint = GoldPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isArabic) "التنبيه المسبق قبل موعد الساعة" else "Lead-Time Prayer Reminder",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (isArabic) "إرسال إشعار تذكير مسبق للاستعداد للصلاة" else "Receive an advance alert before the exact canonical hour",
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    listOf(
                        0 to (if (isArabic) "في الموعد" else "At Hour"),
                        5 to (if (isArabic) "قبل ٥ د" else "5 min prior"),
                        10 to (if (isArabic) "قبل ١٠ د" else "10 min prior"),
                        15 to (if (isArabic) "قبل ١٥ د" else "15 min prior")
                    ).forEach { (mins, label) ->
                        val isLeadSelected = leadTimeMins == mins
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (isLeadSelected) GoldPrimary else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                                .border(
                                    width = if (isLeadSelected) 1.5.dp else 1.dp,
                                    color = if (isLeadSelected) GoldPrimary else MaterialTheme.colorScheme.outlineVariant,
                                    shape = RoundedCornerShape(10.dp)
                                )
                                .clickable { viewModel.setNotificationLeadTimeMinutes(mins) }
                                .padding(vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (isLeadSelected) Color.Black else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                Spacer(modifier = Modifier.height(14.dp))

                // Quiet Hours / Do Not Disturb Window
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { viewModel.setQuietHoursEnabled(!isQuietHours) }
                        .padding(vertical = 4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Bedtime,
                            contentDescription = null,
                            tint = if (isQuietHours) GoldPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (isArabic) "ساعات الهدوء والسكينة (أثناء النوم)" else "Quiet Sleep Hours (Do Not Disturb)",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isArabic) "كتم صوت الاهتزاز والتنبيهات المرتفعة من $quietStart:00 إلى $quietEnd:00" else "Mute loud alerts between $quietStart:00 and $quietEnd:00",
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Switch(
                        checked = isQuietHours,
                        onCheckedChange = { viewModel.setQuietHoursEnabled(it) },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.Black,
                            checkedTrackColor = GoldPrimary
                        ),
                        modifier = Modifier.testTag("quiet_hours_switch")
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Action Buttons: Sync Alarms with Local Timezone & Test Notification
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            scope.launch {
                                isSyncingAlarms = true
                                val result = viewModel.syncAlarmsWithLocalTimezone()
                                delay(500)
                                isSyncingAlarms = false
                                syncSuccessMessage = if (isArabic) {
                                    "✓ تم الكشف عن ${result.currentTimezoneDisplayName} (${result.gmtOffsetString}) وتعديل تنبيهات الصلوات تلقائياً"
                                } else {
                                    "✓ Detected ${result.currentTimezoneDisplayName} (${result.gmtOffsetString}) and adjusted all prayer alarms"
                                }
                                delay(3500)
                                syncSuccessMessage = null
                            }
                        },
                        enabled = !isSyncingAlarms,
                        colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1.3f)
                            .testTag("sync_timezone_alarms_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Sync,
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isArabic) "إعادة كشف وضبط التوقيت" else "Auto Detect & Sync Alarms",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }

                    OutlinedButton(
                        onClick = { viewModel.testNotificationNow() },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("test_timezone_notification_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.NotificationsActive,
                            contentDescription = null,
                            tint = GoldPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isArabic) "تنبيه تجريبي" else "Test Alert",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Toast/Status feedback banner
                syncSuccessMessage?.let { msg ->
                    Spacer(modifier = Modifier.height(10.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFF1E3A2F))
                            .padding(vertical = 8.dp, horizontal = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = Color(0xFF4CAF50),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = msg,
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFF4CAF50),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ==========================================
        // 3. SCHEDULED PRAYER ALARMS STATUS CARD
        // ==========================================
        Text(
            text = if (isArabic) "حالة تنبيهات صلوات السواعي المجدولة" else "Scheduled Prayer Alarms Status",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = GoldPrimary,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = if (isArabic) "مواعيد تنبيهات صلوات الأجبية القادمة المحسوبة بدقة حسب منطقتك الزمنية المحددة" else "Upcoming prayer notifications computed in your chosen timezone",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("scheduled_alarms_status_card")
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Spotlight next upcoming alarm
                upcomingAlarm?.let { nextAlert ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(GoldPrimary.copy(alpha = 0.15f))
                            .border(1.dp, GoldPrimary.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
                            .padding(12.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(GoldPrimary.copy(alpha = 0.25f))
                        ) {
                            Icon(
                                imageVector = Icons.Default.NotificationsActive,
                                contentDescription = null,
                                tint = GoldPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isArabic) "التنبيه القادم: ${nextAlert.prayerDisplayName}" else "Next Alert: ${nextAlert.prayerDisplayName}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${nextAlert.formattedTimeInTargetTimezone} (${nextAlert.targetTimezoneDisplayName})",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = GoldLight
                            )
                            if (nextAlert.isDeviceTimezoneDifferent) {
                                Text(
                                    text = if (isArabic) "يعادل ${nextAlert.formattedTimeInDeviceTimezone} بتوقيت جهازك" else "Equivalent to ${nextAlert.formattedTimeInDeviceTimezone} on your device",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(GoldPrimary)
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = nextAlert.formattedTimeRemaining,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                }

                if (scheduledAlarms.isEmpty()) {
                    Text(
                        text = if (isArabic) "لا توجد تنبيهات صلوات مفعلة حالياً. يمكنك تفعيل تنبيهات السواعي من صفحة الصلوات أو الإعدادات." else "No prayer alarms are currently enabled.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    Text(
                        text = if (isArabic) "الصلوات المجدولة (${scheduledAlarms.size}):" else "Active Alarms (${scheduledAlarms.size}):",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    scheduledAlarms.forEach { alert ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Schedule,
                                contentDescription = null,
                                tint = GoldPrimary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = alert.prayerDisplayName,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${alert.formattedTimeInTargetTimezone}${if (alert.isDeviceTimezoneDifferent) " (${alert.formattedTimeInDeviceTimezone} محلياً)" else ""}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = alert.formattedTimeRemaining,
                                style = MaterialTheme.typography.labelSmall,
                                color = GoldLight,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 6.dp)
                            )
                            IconButton(
                                onClick = { viewModel.testPrayerAlarm(alert.prayerId) },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.VolumeUp,
                                    contentDescription = "Test Sound",
                                    tint = GoldPrimary,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showCityPickerDialog) {
        GlobalCityPickerDialog(
            isArabic = isArabic,
            currentTimezoneId = locationState.timezoneId,
            currentCityName = if (isArabic) locationState.cityNameAr else locationState.cityNameEn,
            onCitySelected = { city ->
                showCityPickerDialog = false
                viewModel.selectWorldCity(city) { updated ->
                    scope.launch {
                        syncSuccessMessage = if (isArabic) {
                            "✓ تم ضبط مواقيت ${updated.getLocationLabel(true)} (${updated.gmtOffsetLabel})"
                        } else {
                            "✓ Prayer times set for ${updated.getLocationLabel(false)} (${updated.gmtOffsetLabel})"
                        }
                        delay(3500)
                        syncSuccessMessage = null
                    }
                }
            },
            onDismiss = { showCityPickerDialog = false }
        )
    }
}
