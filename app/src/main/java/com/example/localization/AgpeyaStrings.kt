package com.example.localization

object AgpeyaStrings {
    fun appTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "صلوات الأجبية"
        AppLanguage.COPTIC -> "Ϯⲁϫⲡⲓⲁ ⲉⲑⲟⲩⲁⲃ"
        AppLanguage.ENGLISH -> "Agpeya Prayers"
        AppLanguage.FRENCH -> "Prières de l'Agpeya"
        AppLanguage.SPANISH -> "Oraciones del Agpeya"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Agpeya Gebete"
        AppLanguage.ITALIAN -> "Preghiere dell'Agpeya"
        AppLanguage.CHINESE -> "日课经祷文 (Agpeya)"
        AppLanguage.JAPANESE -> "アグペヤの祈り (時課の祈り)"
        AppLanguage.KOREAN -> "아그페야 기도서 (성무일도)"
        AppLanguage.HINDI -> "अग्पेया प्रार्थनाएँ (Agpeya Prayers)"
    }

    fun appSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "كتاب صلوات السواعي الأرثوذكسي"
        AppLanguage.COPTIC -> "Ⲡⲓϫⲱⲙ ⲛ̀ⲧⲉ ⲛⲓⲁϫⲡ ⲉⲑⲟⲩⲁⲃ"
        AppLanguage.ENGLISH -> "The Coptic Book of Canonical Hours"
        AppLanguage.FRENCH -> "Livre des Heures Canoniques Coptes"
        AppLanguage.SPANISH -> "Libro de las Horas Canónicas Copto"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Koptisches Stundengebetbuch"
        AppLanguage.ITALIAN -> "Libro delle Ore Canoniche Copte"
        AppLanguage.CHINESE -> "科普特正教会日课经 (Canonical Hours)"
        AppLanguage.JAPANESE -> "コプト正教会 時課の祈りの書"
        AppLanguage.KOREAN -> "콥트 정교회 시간경 기도서"
        AppLanguage.HINDI -> "कॉप्टिक रूढ़िवादी घंटों की प्रार्थना पुस्तक (Canonical Hours)"
    }

    // Navigation Tabs
    fun tabPrayers(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الصلوات"
        AppLanguage.COPTIC -> "Ⲛⲓⲉⲩⲭⲏ"
        AppLanguage.ENGLISH -> "Prayers"
        AppLanguage.FRENCH -> "Prières"
        AppLanguage.SPANISH -> "Oraciones"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Gebete"
        AppLanguage.ITALIAN -> "Preghiere"
        AppLanguage.CHINESE -> "祷文"
        AppLanguage.JAPANESE -> "祈り"
        AppLanguage.KOREAN -> "기도"
        AppLanguage.HINDI -> "प्रार्थनाएँ"
    }

    fun tabReports(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "التقارير"
        AppLanguage.COPTIC -> "Ⲛⲓⲗⲟⲅⲟⲥ"
        AppLanguage.ENGLISH -> "Reports"
        AppLanguage.FRENCH -> "Rapports"
        AppLanguage.SPANISH -> "Informes"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Berichte"
        AppLanguage.ITALIAN -> "Rapporti"
        AppLanguage.CHINESE -> "报告"
        AppLanguage.JAPANESE -> "記録と統計"
        AppLanguage.KOREAN -> "보고서"
        AppLanguage.HINDI -> "सांख्यिकी व रिपोर्ट"
    }

    fun tabSettings(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "التنبيهات واللغة"
        AppLanguage.COPTIC -> "Ⲛⲓⲥⲩⲛⲑⲏⲕⲏ"
        AppLanguage.ENGLISH -> "Alarms & Settings"
        AppLanguage.FRENCH -> "Alarmes & Paramètres"
        AppLanguage.SPANISH -> "Alarmas y Ajustes"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Alarme & Einstellungen"
        AppLanguage.ITALIAN -> "Allarmi e Impostazioni"
        AppLanguage.CHINESE -> "闹钟与设置"
        AppLanguage.JAPANESE -> "通知と設定"
        AppLanguage.KOREAN -> "알람 및 설정"
        AppLanguage.HINDI -> "अलार्म व सेटिंग्स"
    }

    fun tabCalendar(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "التقويم"
        AppLanguage.COPTIC -> "Ⲡⲓⲙⲏⲛⲟⲗⲟⲅⲓⲟⲛ"
        AppLanguage.ENGLISH -> "Calendar"
        AppLanguage.FRENCH -> "Calendrier"
        AppLanguage.SPANISH -> "Calendario"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Kalender"
        AppLanguage.ITALIAN -> "Calendario"
        AppLanguage.CHINESE -> "科普特历"
        AppLanguage.JAPANESE -> "カレンダー"
        AppLanguage.KOREAN -> "달력"
        AppLanguage.HINDI -> "कैलेंडर"
    }

    fun tabAmbient(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الخلوة"
        AppLanguage.COPTIC -> "Ϯϩⲏⲥⲩⲭⲓⲁ"
        AppLanguage.ENGLISH -> "Retreat"
        AppLanguage.FRENCH -> "Retraite"
        AppLanguage.SPANISH -> "Retiro"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Stille"
        AppLanguage.ITALIAN -> "Ritiro"
        AppLanguage.CHINESE -> "静修蜡烛"
        AppLanguage.JAPANESE -> "黙想"
        AppLanguage.KOREAN -> "피정"
        AppLanguage.HINDI -> "خلوة"
    }

    fun tabJournal(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "المفكرة"
        AppLanguage.COPTIC -> "Ⲡⲓϫⲱⲙ ⲛ̀ⲥϧⲁⲓ"
        AppLanguage.ENGLISH -> "Journal"
        AppLanguage.FRENCH -> "Journal"
        AppLanguage.SPANISH -> "Diario"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Tagebuch"
        AppLanguage.ITALIAN -> "Diario"
        AppLanguage.CHINESE -> "灵修日志"
        AppLanguage.JAPANESE -> "霊性日記"
        AppLanguage.KOREAN -> "영성 일기"
        AppLanguage.HINDI -> "المفكرة"
    }

    fun tabReportsAndSettings(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "التقارير والإعدادات"
        AppLanguage.COPTIC -> "Ⲛⲓⲗⲟⲅⲟⲥ ⲛⲉⲙ ⲛⲓⲥⲩⲛⲑⲏⲕⲏ"
        AppLanguage.ENGLISH -> "Reports & Settings"
        AppLanguage.FRENCH -> "Rapports & Paramètres"
        AppLanguage.SPANISH -> "Informes y Ajustes"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Berichte & Einstellungen"
        AppLanguage.ITALIAN -> "Rapporti e Impostazioni"
        AppLanguage.CHINESE -> "报告与设置"
        AppLanguage.JAPANESE -> "記録と設定"
        AppLanguage.KOREAN -> "보고서 및 설정"
        AppLanguage.HINDI -> "التقارير والإعدادات"
    }

    // Daily / Monthly / Quarterly / Semi-Annual / Yearly
    fun reportDaily(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "يومي"
        AppLanguage.COPTIC -> "Ⲙ̀ⲙⲏⲛⲓ"
        AppLanguage.ENGLISH -> "Daily"
        AppLanguage.FRENCH -> "Quotidien"
        AppLanguage.SPANISH -> "Diario"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Täglich"
        AppLanguage.ITALIAN -> "Giornaliero"
        AppLanguage.CHINESE -> "日视图"
        AppLanguage.JAPANESE -> "日別"
        AppLanguage.KOREAN -> "일간"
        AppLanguage.HINDI -> "दैनिक"
    }

    fun reportMonthly(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "شهري"
        AppLanguage.COPTIC -> "Ⲛ̀ⲁⲃⲟⲧ"
        AppLanguage.ENGLISH -> "Monthly"
        AppLanguage.FRENCH -> "Mensuel"
        AppLanguage.SPANISH -> "Mensual"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Monatlich"
        AppLanguage.ITALIAN -> "Mensile"
        AppLanguage.CHINESE -> "月视图"
        AppLanguage.JAPANESE -> "月別"
        AppLanguage.KOREAN -> "월간"
        AppLanguage.HINDI -> "मासिक"
    }

    fun reportQuarterly(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "ربع سنوي"
        AppLanguage.COPTIC -> "Ϧⲉⲛ ⲅ̅ ⲛ̀ⲁⲃⲟⲧ"
        AppLanguage.ENGLISH -> "Quarterly"
        AppLanguage.FRENCH -> "Trimestriel"
        AppLanguage.SPANISH -> "Trimestral"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Vierteljährlich"
        AppLanguage.ITALIAN -> "Trimestrale"
        AppLanguage.CHINESE -> "季度视图"
        AppLanguage.JAPANESE -> "四半期"
        AppLanguage.KOREAN -> "분기별"
        AppLanguage.HINDI -> "त्रैमासिक"
    }

    fun reportSemiAnnual(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "نصف سنوي"
        AppLanguage.COPTIC -> "Ⲫⲁϣⲓ ⲛ̀ⲣⲟⲙⲡⲓ"
        AppLanguage.ENGLISH -> "Semi-Annual"
        AppLanguage.FRENCH -> "Semestriel"
        AppLanguage.SPANISH -> "Semestral"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Halbjährlich"
        AppLanguage.ITALIAN -> "Semestrale"
        AppLanguage.CHINESE -> "半年度"
        AppLanguage.JAPANESE -> "半期"
        AppLanguage.KOREAN -> "반기별"
        AppLanguage.HINDI -> "अर्धवार्षिक"
    }

    fun reportYearly(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "سنوي"
        AppLanguage.COPTIC -> "Ⲛ̀ⲣⲟⲙⲡⲓ"
        AppLanguage.ENGLISH -> "Yearly"
        AppLanguage.FRENCH -> "Annuel"
        AppLanguage.SPANISH -> "Anual"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Jährlich"
        AppLanguage.ITALIAN -> "Annuale"
        AppLanguage.CHINESE -> "年视图"
        AppLanguage.JAPANESE -> "年別"
        AppLanguage.KOREAN -> "연간"
        AppLanguage.HINDI -> "वार्षिक"
    }

    fun arrowPrayersTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الصلوات السهمية وصلاة يسوع"
        AppLanguage.COPTIC -> "Ⲛⲓⲉⲩⲭⲏ ⲛ̀ⲥⲟⲑⲛⲉϥ"
        AppLanguage.ENGLISH -> "Arrow Prayers & Jesus Prayer"
        AppLanguage.FRENCH -> "Prières Jaculatoires & Prière de Jésus"
        AppLanguage.SPANISH -> "Oraciones Jaculatorias y Oración de Jesús"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Stoßgebete & Jesusgebet"
        AppLanguage.ITALIAN -> "Giaculatorie e Preghiera di Gesù"
        AppLanguage.CHINESE -> "短祷与耶稣祷文"
        AppLanguage.JAPANESE -> "射祷とイエスの祈り"
        AppLanguage.KOREAN -> "화살 기도 및 예수 기도"
        AppLanguage.HINDI -> "लघु प्रार्थनाएँ व यीशु प्रार्थना"
    }

    fun dailyArrowTargetTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الهدف اليومي للصلوات السهمية"
        AppLanguage.COPTIC -> "Ⲡⲓⲥⲱⲛⲧ ⲙ̀ⲙⲏⲛⲓ ⲛ̀ⲛⲓⲉⲩⲭⲏ ⲛ̀ⲥⲟⲑⲛⲉϥ"
        AppLanguage.ENGLISH -> "Daily Arrow Prayers Target"
        AppLanguage.FRENCH -> "Objectif quotidien de prières jaculatoires"
        AppLanguage.SPANISH -> "Meta diaria de oraciones jaculatorias"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Tagesziel für Stoßgebete"
        AppLanguage.ITALIAN -> "Obiettivo giornaliero giaculatorie"
        AppLanguage.CHINESE -> "每日短祷目标"
        AppLanguage.JAPANESE -> "毎日の射祷目標"
        AppLanguage.KOREAN -> "일일 화살기도 목표"
        AppLanguage.HINDI -> "दैनिक लघु प्रार्थना लक्ष्य"
    }

    fun dailyArrowTargetSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "حدد عدد الصلوات السهمية المستهدفة كل يوم لمتابعة إنجازك الروحي"
        AppLanguage.COPTIC -> "Ⲕⲱ ⲙ̀ⲡⲓⲏⲡ ⲛ̀ⲛⲓⲉⲩⲭⲏ ⲙ̀ⲫⲟⲟⲩ ⲉ̀ⲡⲓⲧⲁϫⲣⲟ"
        AppLanguage.ENGLISH -> "Set a daily target count of ejaculatory prayers to track your spiritual consistency"
        AppLanguage.FRENCH -> "Définissez un objectif quotidien de prières jaculatoires"
        AppLanguage.SPANISH -> "Establece un objetivo diario de oraciones breves para tu devoción"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Legen Sie ein tägliches Ziel für Stoßgebete fest"
        AppLanguage.ITALIAN -> "Imposta un obiettivo giornaliero di giaculatorie per la tua vita spirituale"
        AppLanguage.CHINESE -> "设定每日短祷目标数量，追踪灵修长进"
        AppLanguage.JAPANESE -> "毎日の射祷目標数を設定して霊的成長を記録"
        AppLanguage.KOREAN -> "매일 화살기도 목표 횟수를 설정하여 영적 훈련을 기록하세요"
        AppLanguage.HINDI -> "प्रतिदिन लघु प्रार्थना लक्ष्य निर्धारित करें"
    }

    fun dailyArrowTargetAchieved(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "🎉 مبارك! اكتمل الهدف اليومي للصلوات السهمية"
        AppLanguage.COPTIC -> "🎉 Ⲁϥϫⲱⲕ ⲉ̀ⲃⲟⲗ ⲡⲓⲥⲱⲛⲧ ⲙ̀ⲙⲏⲛⲓ!"
        AppLanguage.ENGLISH -> "🎉 Blessed! Daily Arrow Prayers Target Achieved!"
        AppLanguage.FRENCH -> "🎉 Béni ! Objectif quotidien de prières atteint !"
        AppLanguage.SPANISH -> "🎉 ¡Bendición! ¡Meta diaria de oraciones alcanzada!"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "🎉 Gesegnet! Tagesziel für Stoßgebete erreicht!"
        AppLanguage.ITALIAN -> "🎉 Benedetto! Obiettivo giornaliero raggiunto!"
        AppLanguage.CHINESE -> "🎉 赞美神！今日短祷目标已圆满达成！"
        AppLanguage.JAPANESE -> "🎉 感謝！本日の射祷目標を達成しました！"
        AppLanguage.KOREAN -> "🎉 은혜롭습니다! 오늘 화살기도 목표를 달성했습니다!"
        AppLanguage.HINDI -> "🎉 बधाई! आज का दैनिक प्रार्थना लक्ष्य पूरा हुआ!"
    }

    fun setTargetLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تعديل الهدف"
        AppLanguage.COPTIC -> "Ϣⲓⲃϯ ⲡⲓⲥⲱⲛⲧ"
        AppLanguage.ENGLISH -> "Set Target"
        AppLanguage.FRENCH -> "Définir l'objectif"
        AppLanguage.SPANISH -> "Ajustar meta"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Ziel festlegen"
        AppLanguage.ITALIAN -> "Imposta obiettivo"
        AppLanguage.CHINESE -> "调整目标"
        AppLanguage.JAPANESE -> "目標を設定"
        AppLanguage.KOREAN -> "목표 설정"
        AppLanguage.HINDI -> "लक्ष्य निर्धारित करें"
    }

    fun remainingTowardsTarget(remaining: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "متبقي $remaining سهمية للوصول للهدف"
        AppLanguage.COPTIC -> "Ⲥⲱϫⲡ $remaining ⲛ̀ⲉⲩⲭⲏ ⲉ̀ⲡⲓⲥⲱⲛⲧ"
        AppLanguage.ENGLISH -> "$remaining prayers remaining to goal"
        AppLanguage.FRENCH -> "Plus que $remaining prières pour atteindre l'objectif"
        AppLanguage.SPANISH -> "Faltan $remaining oraciones para la meta"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Noch $remaining Gebete bis zum Ziel"
        AppLanguage.ITALIAN -> "Mancano $remaining preghiere all'obiettivo"
        AppLanguage.CHINESE -> "距离达成目标还剩 $remaining 遍短祷"
        AppLanguage.JAPANESE -> "目標達成まであと $remaining 回"
        AppLanguage.KOREAN -> "목표까지 $remaining 회 남음"
        AppLanguage.HINDI -> "लक्ष्य तक पहुँचने के लिए $remaining प्रार्थनाएँ शेष हैं"
    }

    fun thirtyDayTrendsTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "اتجاهات ومعدل إتمام الصلوات خلال الـ 30 يوماً الماضية"
        AppLanguage.COPTIC -> "Ⲡⲓⲧⲁϫⲣⲟ ⲛ̀ⲛⲓⲉⲩⲭⲏ Ϧⲉⲛ ⲗ̅ ⲛ̀ⲉϩⲟⲟⲩ"
        AppLanguage.ENGLISH -> "30-Day Prayer Completion Trends"
        AppLanguage.FRENCH -> "Tendances d'achèvement des prières sur 30 jours"
        AppLanguage.SPANISH -> "Tendencias de oración en los últimos 30 días"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Gebetsabschluss-Trends der letzten 30 Tage"
        AppLanguage.ITALIAN -> "Tendenze di preghiera negli ultimi 30 giorni"
        AppLanguage.CHINESE -> "近30天祷告完成趋势分析"
        AppLanguage.JAPANESE -> "過去30日間の祈り達成傾向"
        AppLanguage.KOREAN -> "최근 30일 기도 완수 트렌드"
        AppLanguage.HINDI -> "पिछले 30 दिनों में प्रार्थना पूर्णता रुझान"
    }

    fun thirtyDayTrendsSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "رسم بياني تفاعلي يوضح وتيرة الصلوات، المتوسط المتحرك، ونسبة الالتزام الروحي"
        AppLanguage.COPTIC -> "Ⲟⲩⲥⲙⲟⲧ ⲉϥⲟⲛϩ ⲉ̀ⲡⲓϫⲱⲕ ⲙ̀ⲙⲏⲛⲓ ⲛ̀ⲛⲓⲉⲩⲭⲏ"
        AppLanguage.ENGLISH -> "Interactive visual analytics with smooth curves, 7-day moving average, and commitment metrics"
        AppLanguage.FRENCH -> "Graphique interactif montrant le rythme des prières, moyenne mobile et régularité"
        AppLanguage.SPANISH -> "Gráfico interactivo con curvas suaves, promedio móvil y métricas de devoción"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Interaktive grafische Auswertung mit gleitendem Durchschnitt und Konsistenz"
        AppLanguage.ITALIAN -> "Grafico interattivo con andamento continuo, media mobile e fedeltà di preghiera"
        AppLanguage.CHINESE -> "交互式可视化分析，包含平滑趋势线、7日移动平均线与属灵打卡率"
        AppLanguage.JAPANESE -> "7日間移動平均線と継続率を備えたインタラクティブな視覚分析"
        AppLanguage.KOREAN -> "7일 이동 평균선 및 영적 헌신 지표가 포함된 인터랙티브 시각 분석"
        AppLanguage.HINDI -> "स्मूथ कर्व्स, 7-दिवसीय मूविंग एवरेज और निरंतरता के साथ इंटरैक्टिव चार्ट"
    }

    fun metricCanonicalPrayers(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "صلوات السواعي"
        AppLanguage.COPTIC -> "Ⲛⲓⲉⲩⲭⲏ ⲛ̀ⲁϫⲡ"
        AppLanguage.ENGLISH -> "Canonical Hours"
        AppLanguage.FRENCH -> "Heures Canoniques"
        AppLanguage.SPANISH -> "Horas Canónicas"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Stundengebete"
        AppLanguage.ITALIAN -> "Ore Canoniche"
        AppLanguage.CHINESE -> "时辰祷文"
        AppLanguage.JAPANESE -> "時課の祈り"
        AppLanguage.KOREAN -> "성무일도"
        AppLanguage.HINDI -> "प्रार्थना के घंटे"
    }

    fun metricCompletionRate(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "نسبة الإتمام %"
        AppLanguage.COPTIC -> "Ⲡⲓⲏⲡ ⲛ̀ϫⲱⲕ %"
        AppLanguage.ENGLISH -> "Completion %"
        AppLanguage.FRENCH -> "Taux de complétion %"
        AppLanguage.SPANISH -> "Tasa de compleción %"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Abschlussrate %"
        AppLanguage.ITALIAN -> "Completamento %"
        AppLanguage.CHINESE -> "达成率 %"
        AppLanguage.JAPANESE -> "達成率 %"
        AppLanguage.KOREAN -> "완수율 %"
        AppLanguage.HINDI -> "पूर्णता दर %"
    }

    fun metricMovingAverage(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "متوسط 7 أيام"
        AppLanguage.COPTIC -> "Ⲡⲓⲙⲏϯ ⲛ̀ⲍ̅ ⲛ̀ⲉϩⲟⲟⲩ"
        AppLanguage.ENGLISH -> "7-Day Moving Avg"
        AppLanguage.FRENCH -> "Moyenne mobile 7 jours"
        AppLanguage.SPANISH -> "Promedio móvil 7 días"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Gleitender 7-Tage-Schnitt"
        AppLanguage.ITALIAN -> "Media mobile 7 giorni"
        AppLanguage.CHINESE -> "7日移动均线"
        AppLanguage.JAPANESE -> "7日間移動平均"
        AppLanguage.KOREAN -> "7일 이동 평균"
        AppLanguage.HINDI -> "7-दिवसीय औसत"
    }

    fun timezoneAutoAdjustedTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "✝️ تحديث التوقيت المحلي لصلوات الأجبية"
        AppLanguage.COPTIC -> "✝️ Ⲧⲁϩⲟ ⲙ̀ⲡⲓⲥⲏⲟⲩ ⲛ̀ⲧⲟⲡⲟⲥ ⲛ̀ⲛⲓⲉⲩⲭⲏ"
        AppLanguage.ENGLISH -> "✝️ Local Timezone Updated for Agpeya"
        AppLanguage.FRENCH -> "✝️ Fuseau horaire mis à jour pour l'Agpeya"
        AppLanguage.SPANISH -> "✝️ Zona horaria actualizada para la Agpeya"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "✝️ Lokale Zeitzone für Agpeya aktualisiert"
        AppLanguage.ITALIAN -> "✝️ Fuso orario aggiornato per l'Agpeya"
        AppLanguage.CHINESE -> "✝️ 日课经祈祷提醒时区已自动同步"
        AppLanguage.JAPANESE -> "✝️ アグペヤ祈りの現地タイムゾーンを自動更新しました"
        AppLanguage.KOREAN -> "✝️ 아그페야 기도 알람 현지 표준시 자동 업데이트"
        AppLanguage.HINDI -> "✝️ अग्पेया स्थानीय समय क्षेत्र अद्यतित"
    }

    fun timezoneAutoAdjustedBody(tzName: String, gmtOffset: String, lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تم اكتشاف المنطقة الزمنية الجديدة ($tzName • $gmtOffset) وضبط مواعيد صلوات الأجبية تلقائياً بحسب التوقيت المحلي."
        AppLanguage.COPTIC -> "Ⲁⲩϫⲓ ⲡⲓⲥⲏⲟⲩ ⲛ̀ⲃⲉⲣⲓ ($tzName • $gmtOffset) ⲉ̀ⲧⲁϩⲟ ⲛⲓⲉⲩⲭⲏ ⲧⲏⲣⲟⲩ."
        AppLanguage.ENGLISH -> "Detected new timezone ($tzName • $gmtOffset). All Agpeya prayer reminders were automatically recalibrated to local time."
        AppLanguage.FRENCH -> "Nouveau fuseau horaire détecté ($tzName • $gmtOffset). Les rappels de prière ont été ajustés à l'heure locale."
        AppLanguage.SPANISH -> "Se detectó una nueva zona horaria ($tzName • $gmtOffset). Los recordatorios de oración se ajustaron a la hora local."
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Neue Zeitzone erkannt ($tzName • $gmtOffset). Alle Agpeya-Gebetserinnerungen wurden an die Ortszeit angepasst."
        AppLanguage.ITALIAN -> "Rilevato nuovo fuso orario ($tzName • $gmtOffset). I promemoria di preghiera sono stati aggiornati all'ora locale."
        AppLanguage.CHINESE -> "已检测到新时区（$tzName • $gmtOffset）。所有日课经祈祷提醒已自动校准至当地时间。"
        AppLanguage.JAPANESE -> "新しいタイムゾーン（$tzName • $gmtOffset）を検出しました。アグペヤの祈祷アラームが現地時刻に自動調整されました。"
        AppLanguage.KOREAN -> "새로운 표준시($tzName • $gmtOffset)를 감지했습니다. 모든 아그페야 기도 알람이 현지 시간에 맞춰 자동 재조정되었습니다."
        AppLanguage.HINDI -> "नया समय क्षेत्र ($tzName • $gmtOffset) पहचाना गया। सभी प्रार्थना अलार्म स्वचालित रूप से स्थानीय समय अनुसार समायोजित किए गए।"
    }

    fun timezoneDetectSuccess(tzName: String, lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تم الكشف وضبط جميع تنبيهات صلوات الأجبية بنجاح على $tzName"
        AppLanguage.COPTIC -> "Ⲁⲩⲧⲁϩⲟ ⲛⲓⲥⲟϩⲓ ⲧⲏⲣⲟⲩ ⲉ̀ϫⲉⲛ $tzName"
        AppLanguage.ENGLISH -> "Successfully detected and aligned all Agpeya alarms to $tzName"
        AppLanguage.FRENCH -> "Détection réussie et alarmes synchronisées sur $tzName"
        AppLanguage.SPANISH -> "Detección exitosa y alarmas sincronizadas con $tzName"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Erfolgreich erkannt und alle Alarme auf $tzName ausgerichtet"
        AppLanguage.ITALIAN -> "Rilevamento completato e allarmi sincronizzati su $tzName"
        AppLanguage.CHINESE -> "已成功检测并同步所有祈祷提醒至 $tzName"
        AppLanguage.JAPANESE -> "$tzName を正常に検出し、すべての祈祷アラームを同期しました"
        AppLanguage.KOREAN -> "$tzName 감지 완료 및 모든 기도 알람 동기화 성공"
        AppLanguage.HINDI -> "सफलतापूर्वक $tzName पर सभी अलार्म संरेखित किए गए"
    }

    fun customTargetBeads(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "هدف مخصص (أدخل العدد)"
        AppLanguage.COPTIC -> "Ⲡⲓⲏⲡ ⲛ̀ⲧⲁⲕ"
        AppLanguage.ENGLISH -> "Custom Target Count"
        AppLanguage.FRENCH -> "Objectif personnalisé"
        AppLanguage.SPANISH -> "Meta personalizada"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Benutzerdefiniertes Ziel"
        AppLanguage.ITALIAN -> "Obiettivo personalizzato"
        AppLanguage.CHINESE -> "自定义目标数量"
        AppLanguage.JAPANESE -> "カスタム目標数"
        AppLanguage.KOREAN -> "사용자 지정 목표 수"
        AppLanguage.HINDI -> "कस्टम लक्ष्य"
    }

    fun crossDeviceSyncTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "المزامنة عبر الهواتف والأجهزة اللوحية (التابلت)"
        AppLanguage.COPTIC -> "Ⲡⲓⲧⲱⲙⲧ ⲉ̀ϫⲉⲛ ⲛⲓⲥⲩⲥⲕⲉⲩⲏ ⲧⲏⲣⲟⲩ"
        AppLanguage.ENGLISH -> "Cross-Device Sync (Phones & Tablets)"
        AppLanguage.FRENCH -> "Synchronisation multi-appareils (Téléphones & Tablettes)"
        AppLanguage.SPANISH -> "Sincronización multidispositivo (Teléfonos y Tabletas)"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Geräteübergreifende Synchronisierung (Handys & Tablets)"
        AppLanguage.ITALIAN -> "Sincronizzazione tra dispositivi (Telefoni e Tablet)"
        AppLanguage.CHINESE -> "多设备云端同步（手机与平板）"
        AppLanguage.JAPANESE -> "端末間同期（スマートフォン・タブレット）"
        AppLanguage.KOREAN -> "기기 간 동기화 (스마트폰 & 태블릿)"
        AppLanguage.HINDI -> "क्रॉस-डिवाइस सिंक (फोन और टैबलेट)"
    }

    fun crossDeviceSyncSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "سجل الدخول بحسابك لمزامنة تقدم قراءة الصلوات وتفضيلات التنبيهات والأجراس فورياً عبر كافة هواتفك وأجهزتك اللوحية."
        AppLanguage.COPTIC -> "Ϣⲱⲡ ⲉ̀ϧⲟⲩⲛ ⲉ̀ⲡⲉⲕⲗⲟⲅⲟⲥ ⲉ̀ⲧⲁϩⲟ ⲛⲓⲉⲩⲭⲏ ⲛⲉⲙ ⲛⲓⲥⲟϩⲓ ϧⲉⲛ ⲛⲉⲕⲥⲩⲥⲕⲉⲩⲏ."
        AppLanguage.ENGLISH -> "Sign in to synchronize your prayer reading progress and alarm preferences seamlessly across all your phones and tablets."
        AppLanguage.FRENCH -> "Connectez-vous pour synchroniser votre progression de prière et vos alertes sur tous vos téléphones et tablettes."
        AppLanguage.SPANISH -> "Inicie sesión para sincronizar su progreso de oración y preferencias de alarma en todos sus teléfonos y tabletas."
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Melden Sie sich an, um Gebetsfortschritt und Weckereinstellungen auf all Ihren Handys und Tablets zu synchronisieren."
        AppLanguage.ITALIAN -> "Accedi per sincronizzare i progressi di preghiera e le sveglie su tutti i tuoi telefoni e tablet."
        AppLanguage.CHINESE -> "登录您的账户，在所有手机和平板电脑间无缝同步您的祈祷阅读进度与时课提醒偏好。"
        AppLanguage.JAPANESE -> "アカウントでログインすると、お持ちのスマホやタブレット間で祈りの読経進捗とアラーム設定がシームレスに同期されます。"
        AppLanguage.KOREAN -> "계정으로 로그인하여 모든 휴대폰과 태블릿에서 기도 진행 상황과 알람 설정을 실시간 동기화하세요."
        AppLanguage.HINDI -> "अपने सभी फोन और टैबलेट पर प्रार्थना की प्रगति और अलार्म प्राथमिकताओं को सिंक करने के लिए साइन इन करें।"
    }

    fun syncCategoryPrayers(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "قراءات وسجل السواعي"
        AppLanguage.COPTIC -> "Ⲛⲓⲉⲩⲭⲏ ⲛ̀ⲁϫⲡ"
        AppLanguage.ENGLISH -> "Canonical Prayer Logs"
        AppLanguage.FRENCH -> "Lectures des Heures"
        AppLanguage.SPANISH -> "Lecturas Canónicas"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Stundengebete-Verlauf"
        AppLanguage.ITALIAN -> "Letture delle Ore"
        AppLanguage.CHINESE -> "时课经阅读进度"
        AppLanguage.JAPANESE -> "時課の祈り履歴"
        AppLanguage.KOREAN -> "시간경 기도 기록"
        AppLanguage.HINDI -> "प्रार्थना पाठ इतिहास"
    }

    fun syncCategoryAlarms(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تفضيلات ومواعيد التنبيه"
        AppLanguage.COPTIC -> "Ⲛⲓⲥⲟϩⲓ ⲛⲉⲙ ⲛⲓⲥⲏⲟⲩ"
        AppLanguage.ENGLISH -> "Alarm Preferences & Times"
        AppLanguage.FRENCH -> "Préférences d'alarmes"
        AppLanguage.SPANISH -> "Preferencias de alarmas"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Alarmeinstellungen & Zeiten"
        AppLanguage.ITALIAN -> "Preferenze e orari sveglie"
        AppLanguage.CHINESE -> "提醒时间与铃声偏好"
        AppLanguage.JAPANESE -> "アラーム時刻と設定"
        AppLanguage.KOREAN -> "알람 시간 및 설정"
        AppLanguage.HINDI -> "अलार्म प्राथमिकताएं"
    }

    fun syncCategoryArrows(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الصلوات السهمية والمسبحة"
        AppLanguage.COPTIC -> "Ⲛⲓⲉⲩⲭⲏ ⲛ̀ⲥⲟⲑⲛⲉϥ"
        AppLanguage.ENGLISH -> "Arrow Prayers & Beads"
        AppLanguage.FRENCH -> "Prières jaculatoires"
        AppLanguage.SPANISH -> "Oraciones jaculatorias"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Stoßgebete & Gebetskette"
        AppLanguage.ITALIAN -> "Giaculatorie e rosario"
        AppLanguage.CHINESE -> "短祷与耶稣祷文念珠"
        AppLanguage.JAPANESE -> "射祷とロザリオ"
        AppLanguage.KOREAN -> "화살기도 및 묵주"
        AppLanguage.HINDI -> "लघु प्रार्थनाएँ व माला"
    }

    fun syncNowSuccess(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تمت المزامنة بنجاح وتحديث كافة الصلوات والتنبيهات!"
        AppLanguage.COPTIC -> "Ⲁⲩϫⲱⲕ ⲙ̀ⲡⲓⲧⲱⲙⲧ ϧⲉⲛ ⲟⲩϩⲓⲣⲏⲛⲏ!"
        AppLanguage.ENGLISH -> "Sync completed! All prayer history and alarm schedules updated."
        AppLanguage.FRENCH -> "Synchronisation terminée ! Prières et alarmes à jour."
        AppLanguage.SPANISH -> "¡Sincronización completada! Oraciones y alarmas actualizadas."
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Synchronisation abgeschlossen! Alle Gebete und Alarme aktualisiert."
        AppLanguage.ITALIAN -> "Sincronizzazione completata! Preghiere e sveglie aggiornate."
        AppLanguage.CHINESE -> "同步完成！所有祈祷记录与提醒设置已更新。"
        AppLanguage.JAPANESE -> "同期完了！すべての祈りの記録とアラームが更新されました。"
        AppLanguage.KOREAN -> "동기화 완료! 모든 기도 기록과 알람 설정이 업데이트되었습니다."
        AppLanguage.HINDI -> "सिंक संपन्न! सभी प्रार्थनाएं और अलार्म अपडेट हो गए।"
    }

    fun accountStatusLoggedIn(email: String, lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "متصل بحساب: $email"
        AppLanguage.COPTIC -> "Ϣⲟⲡ ⲉ̀ϧⲟⲩⲛ: $email"
        AppLanguage.ENGLISH -> "Connected Account: $email"
        AppLanguage.FRENCH -> "Compte connecté : $email"
        AppLanguage.SPANISH -> "Cuenta conectada: $email"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Verbundenes Konto: $email"
        AppLanguage.ITALIAN -> "Account connesso: $email"
        AppLanguage.CHINESE -> "已登录账户：$email"
        AppLanguage.JAPANESE -> "接続中のアカウント：$email"
        AppLanguage.KOREAN -> "연결된 계정: $email"
        AppLanguage.HINDI -> "जुड़ा हुआ खाता: $email"
    }

    fun accountStatusGuest(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "وضع محلي (غير مسجل للمزامنة)"
        AppLanguage.COPTIC -> "Ⲙⲟϣⲓ ⲙ̀ⲫⲣⲏϯ ⲛ̀ⲟⲩϣⲉⲙⲙⲟ"
        AppLanguage.ENGLISH -> "Local Mode (Not signed in for sync)"
        AppLanguage.FRENCH -> "Mode local (Non connecté pour la synchro)"
        AppLanguage.SPANISH -> "Modo local (No conectado)"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Lokaler Modus (Nicht angemeldet)"
        AppLanguage.ITALIAN -> "Modalità locale (Non connesso)"
        AppLanguage.CHINESE -> "本地离线模式（未登录云同步）"
        AppLanguage.JAPANESE -> "ローカルモード（未ログイン）"
        AppLanguage.KOREAN -> "로컬 모드 (동기화 미연결)"
        AppLanguage.HINDI -> "स्थानीय मोड (लॉग इन नहीं)"
    }

    fun canonicalPrayersLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "صلوات السواعي بالأجبية"
        AppLanguage.COPTIC -> "Ⲛⲓⲁϫⲡ ⲛ̀ⲧⲉ ϯⲁϫⲡⲓⲁ"
        AppLanguage.ENGLISH -> "Agpeya Canonical Hours"
        AppLanguage.FRENCH -> "Heures Canoniques de l'Agpeya"
        AppLanguage.SPANISH -> "Horas Canónicas de la Agpeya"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Agpeya-Stundengebete"
        AppLanguage.ITALIAN -> "Ore Canoniche dell'Agpeya"
        AppLanguage.CHINESE -> "日课经时课祷告"
        AppLanguage.JAPANESE -> "アグペヤ時課の祈り"
        AppLanguage.KOREAN -> "아그페야 정시 기도"
        AppLanguage.HINDI -> "अग्पेया विहित प्रार्थनाएँ"
    }

    fun arrowPrayersLoggedLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "سهمية مسجلة"
        AppLanguage.COPTIC -> "ⲉⲩⲭⲏ ⲉ̀ⲧⲁⲩⲥϧⲏⲧ"
        AppLanguage.ENGLISH -> "arrow prayers logged"
        AppLanguage.FRENCH -> "prières jaculatoires enregistrées"
        AppLanguage.SPANISH -> "jaculatorias registradas"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Stoßgebete erfasst"
        AppLanguage.ITALIAN -> "giaculatorie registrate"
        AppLanguage.CHINESE -> "已记录短祷"
        AppLanguage.JAPANESE -> "記録された射祷"
        AppLanguage.KOREAN -> "기록된 화살기도"
        AppLanguage.HINDI -> "दर्ज लघु प्रार्थनाएँ"
    }

    fun saveArrowPrayers(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تسجيل الصلوات السهمية في التقرير"
        AppLanguage.COPTIC -> "Ⲥϧⲁⲓ ⲛⲓⲉⲩⲭⲏ ϧⲉⲛ ⲡⲓⲗⲟⲅⲟⲥ"
        AppLanguage.ENGLISH -> "Save Arrow Prayers to Report"
        AppLanguage.FRENCH -> "Enregistrer les prières dans le rapport"
        AppLanguage.SPANISH -> "Guardar oraciones en el informe"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Stoßgebete im Bericht speichern"
        AppLanguage.ITALIAN -> "Salva giaculatorie nel report"
        AppLanguage.CHINESE -> "将短祷保存至统计报告"
        AppLanguage.JAPANESE -> "祈祷をレポートに記録"
        AppLanguage.KOREAN -> "보고서에 화살기도 기록 저장"
        AppLanguage.HINDI -> "रिपोर्ट में प्रार्थनाएँ सहेजें"
    }

    fun arrowPrayerSavedSuccess(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "✓ تم تسجيل الصلوات السهمية في التقرير بنجاح"
        AppLanguage.COPTIC -> "✓ Ⲁⲩⲥϧⲁⲓ ⲛⲓⲉⲩⲭⲏ ⲕⲁⲗⲱⲥ"
        AppLanguage.ENGLISH -> "✓ Arrow Prayers Successfully Saved to Report"
        AppLanguage.FRENCH -> "✓ Prières jaculatoires enregistrées avec succès"
        AppLanguage.SPANISH -> "✓ Oraciones guardadas con éxito en el informe"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "✓ Stoßgebete erfolgreich im Bericht gespeichert"
        AppLanguage.ITALIAN -> "✓ Giaculatorie salvate con successo"
        AppLanguage.CHINESE -> "✓ 短祷已成功保存至报表"
        AppLanguage.JAPANESE -> "✓ 祈祷がレポートに正常に保存されました"
        AppLanguage.KOREAN -> "✓ 화살기도가 보고서에 성공적으로 저장되었습니다"
        AppLanguage.HINDI -> "✓ प्रार्थनाएँ सफलतापूर्वक सहेजी गईं"
    }

    fun quarterLabel(quarter: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> when (quarter) {
            1 -> "الربع الأول (يناير - مارس)"
            2 -> "الربع الثاني (أبريل - يونيو)"
            3 -> "الربع الثالث (يوليو - سبتمبر)"
            else -> "الربع الرابع (أكتوبر - ديسمبر)"
        }
        AppLanguage.COPTIC -> "Ⲡⲓⲟⲩⲁ ⲅ̅ ⲛ̀ⲁⲃⲟⲧ: $quarter"
        AppLanguage.ENGLISH -> when (quarter) {
            1 -> "Q1 (Jan - Mar)"
            2 -> "Q2 (Apr - Jun)"
            3 -> "Q3 (Jul - Sep)"
            else -> "Q4 (Oct - Dec)"
        }
        AppLanguage.FRENCH -> when (quarter) {
            1 -> "T1 (Jan - Mar)"
            2 -> "T2 (Avr - Juin)"
            3 -> "T3 (Juil - Sep)"
            else -> "T4 (Oct - Déc)"
        }
        AppLanguage.SPANISH -> when (quarter) {
            1 -> "T1 (Ene - Mar)"
            2 -> "T2 (Abr - Jun)"
            3 -> "T3 (Jul - Sep)"
            else -> "T4 (Oct - Dic)"
        }
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Q$quarter"
        else -> "Q$quarter"
    }

    fun halfYearLabel(half: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> when (half) {
            1 -> "النصف الأول (يناير - يونيو)"
            else -> "النصف الثاني (يوليو - ديسمبر)"
        }
        AppLanguage.COPTIC -> "Ⲫⲁϣⲓ ⲛ̀ⲣⲟⲙⲡⲓ: $half"
        AppLanguage.ENGLISH -> when (half) {
            1 -> "H1 (Jan - Jun)"
            else -> "H2 (Jul - Dec)"
        }
        AppLanguage.FRENCH -> when (half) {
            1 -> "S1 (Jan - Juin)"
            else -> "S2 (Juil - Déc)"
        }
        AppLanguage.SPANISH -> when (half) {
            1 -> "S1 (Ene - Jun)"
            else -> "S2 (Jul - Dic)"
        }
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Halbjahr $half"
        else -> "H$half"
    }

    // Action strings
    fun markPrayed(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "صليت هذه الساعة"
        AppLanguage.COPTIC -> "Ⲁⲓⲧⲱⲃϩ ϧⲉⲛ ⲧⲁⲓⲁϫⲡ"
        AppLanguage.ENGLISH -> "Mark as Prayed"
        AppLanguage.FRENCH -> "Marquer comme prié"
        AppLanguage.SPANISH -> "Marcar como orado"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Als gebetet markieren"
        AppLanguage.ITALIAN -> "Segna come pregato"
        AppLanguage.CHINESE -> "已完成此时课祈祷"
        AppLanguage.JAPANESE -> "この時課を祈りました"
        AppLanguage.KOREAN -> "이 시간 기도 완료"
        AppLanguage.HINDI -> "प्रार्थना पूर्ण दर्ज करें"
    }

    fun alreadyPrayed(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تمت الصلاة اليوم"
        AppLanguage.COPTIC -> "Ⲁⲓⲧⲱⲃϩ ⲙ̀ⲫⲟⲟⲩ"
        AppLanguage.ENGLISH -> "Prayed Today"
        AppLanguage.FRENCH -> "Prié aujourd'hui"
        AppLanguage.SPANISH -> "Orado hoy"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Heute gebetet"
        AppLanguage.ITALIAN -> "Pregato oggi"
        AppLanguage.CHINESE -> "今日已祈祷"
        AppLanguage.JAPANESE -> "本日祈祷済み"
        AppLanguage.KOREAN -> "오늘 기도함"
        AppLanguage.HINDI -> "✓ प्रार्थना संपन्न"
    }

    fun readPrayer(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "قراءة الصلاة والتأمل"
        AppLanguage.COPTIC -> "Ⲱϣ ⲛ̀ϯⲉⲩⲭⲏ"
        AppLanguage.ENGLISH -> "Read Prayer & Meditation"
        AppLanguage.FRENCH -> "Lire la prière & méditation"
        AppLanguage.SPANISH -> "Leer oración y meditación"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Gebet lesen & Meditation"
        AppLanguage.ITALIAN -> "Leggi la preghiera e meditazione"
        AppLanguage.CHINESE -> "阅读祷文与默想"
        AppLanguage.JAPANESE -> "祈りと黙想を読む"
        AppLanguage.KOREAN -> "기도문 읽기 및 묵상"
        AppLanguage.HINDI -> "प्रार्थना पढ़ें"
    }

    fun testAlert(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تجربة تنبيه الآن"
        AppLanguage.COPTIC -> "Ϫⲱⲛⲧ ⲙ̀ⲡⲓⲥⲟϩⲓ"
        AppLanguage.ENGLISH -> "Test Notification Now"
        AppLanguage.FRENCH -> "Tester l'alerte"
        AppLanguage.SPANISH -> "Probar alerta ahora"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Jetzt Benachrichtigung testen"
        AppLanguage.ITALIAN -> "Prova notifica ora"
        AppLanguage.CHINESE -> "测试提示音与振动"
        AppLanguage.JAPANESE -> "通知と振動をテスト"
        AppLanguage.KOREAN -> "지금 알림 테스트"
        AppLanguage.HINDI -> "परीक्षण अलर्ट"
    }

    fun timezoneWorldwide(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "توقيتك المحلي الحالي"
        AppLanguage.COPTIC -> "Ⲡⲉⲕⲥⲏⲟⲩ ⲛ̀ⲧⲟⲡⲟⲥ"
        AppLanguage.ENGLISH -> "Current Local Timezone"
        AppLanguage.FRENCH -> "Fuseau horaire local"
        AppLanguage.SPANISH -> "Zona horaria local"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Aktuelle lokale Zeitzone"
        AppLanguage.ITALIAN -> "Fuso orario locale"
        AppLanguage.CHINESE -> "当前本地时区"
        AppLanguage.JAPANESE -> "現在の現地タイムゾーン"
        AppLanguage.KOREAN -> "현재 현지 표준시"
        AppLanguage.HINDI -> "विश्वव्यापी समय क्षेत्र"
    }

    fun alarmNotificationTitle(prayerName: String, lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "حان موعد صلاة $prayerName"
        AppLanguage.COPTIC -> "Ⲁϥⲓ̀ ⲉ̀ⲡⲓⲥⲏⲟⲩ ⲛ̀ϯⲉⲩⲭⲏ: $prayerName"
        AppLanguage.ENGLISH -> "Time for $prayerName Prayer"
        AppLanguage.FRENCH -> "L'heure de la prière de $prayerName"
        AppLanguage.SPANISH -> "Hora de la oración de $prayerName"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Zeit für das $prayerName Gebet"
        AppLanguage.ITALIAN -> "È l'ora della preghiera di $prayerName"
        AppLanguage.CHINESE -> "已到${prayerName}祷告时间"
        AppLanguage.JAPANESE -> "${prayerName}の祈りの時間です"
        AppLanguage.KOREAN -> "${prayerName} 기도 시간입니다"
        AppLanguage.HINDI -> "حان وقت صلاة  / प्रार्थना समय: "
    }

    fun alarmNotificationBody(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "«سبع مرات في النهار سبحتك على أحكام عدلك» - هلُم نسجد ونركع للمسيح ملكنا وإلهنا"
        AppLanguage.COPTIC -> "«Ϣⲁϣϥ ⲛ̀ⲥⲟⲡ ϧⲉⲛ ⲡⲓⲉϩⲟⲟⲩ ⲁⲓⲥⲙⲟⲩ ⲉ̀ⲣⲟⲕ» - Ⲁⲙⲱⲓⲛⲓ ⲙⲁⲣⲉⲛⲟⲩⲱϣⲧ ⲙ̀Ⲡⲭ̅ⲥ̅ Ⲡⲉⲛⲟⲩⲣⲟ"
        AppLanguage.ENGLISH -> "\"Seven times a day I praise You, because of Your righteous judgments.\" - Come let us worship Christ our King."
        AppLanguage.FRENCH -> "« Sept fois par jour je te célèbre, à cause des lois de ta justice. » Venez, adorons le Christ notre Roi."
        AppLanguage.SPANISH -> "«Siete veces al día te alabo a causa de tus justos juicios.» - Venid, adoremos a Cristo nuestro Rey."
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "„Siebenmal am Tag lobe ich dich wegen deiner gerechten Urteile.“ - Kommt, lasst uns Christus, unseren König, anbeten."
        AppLanguage.ITALIAN -> "«Sette volte al giorno ti ho lodato per i tuoi giusti giudizi.» - Venite, adoriamo Cristo nostro Re."
        AppLanguage.CHINESE -> "“我因你公义的典章一天七次赞美你。” —— 来吧，让我们向我们的君王基督敬拜跪拜。"
        AppLanguage.JAPANESE -> "「私はあなたの一日に七度、あなたの正しい裁きのためにあなたを賛美します。」— 来たりて王なるキリストを拝みましょう。"
        AppLanguage.KOREAN -> "“내가 주의 의로운 규례들로 말미암아 하루 일곱 번씩 주를 찬양하나이다.” — 오라 우리가 우리 왕이신 그리스도께 엎드려 경배하자."
        AppLanguage.HINDI -> "«हे प्रभु, अपने दास की प्रार्थना सुन» - अब प्रार्थना का समय है।"
    }

    // Reports Headers & Stats
    fun totalPrayersCount(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "إجمالي الصلوات المكتملة"
        AppLanguage.COPTIC -> "Ⲡⲓⲧⲏⲣϥ ⲛ̀ⲛⲓⲉⲩⲭⲏ ⲉⲧϫⲏⲕ ⲉ̀ⲃⲟⲗ"
        AppLanguage.ENGLISH -> "Total Completed Prayers"
        AppLanguage.FRENCH -> "Total des prières accomplies"
        AppLanguage.SPANISH -> "Total de oraciones rezadas"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Gesamtzahl gebeteter Gebete"
        AppLanguage.ITALIAN -> "Totale preghiere completate"
        AppLanguage.CHINESE -> "已完成祷告总数"
        AppLanguage.JAPANESE -> "完了した祈りの総数"
        AppLanguage.KOREAN -> "총 완료된 기도"
        AppLanguage.HINDI -> "कुल प्रार्थनाएँ"
    }

    fun prayersTodayLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "صلوات اليوم"
        AppLanguage.COPTIC -> "Ⲛⲓⲉⲩⲭⲏ ⲙ̀ⲫⲟⲟⲩ"
        AppLanguage.ENGLISH -> "Today's Prayers"
        AppLanguage.FRENCH -> "Prières d'aujourd'hui"
        AppLanguage.SPANISH -> "Oraciones de hoy"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Heutige Gebete"
        AppLanguage.ITALIAN -> "Preghiere di oggi"
        AppLanguage.CHINESE -> "今日祷告"
        AppLanguage.JAPANESE -> "今日の祈り"
        AppLanguage.KOREAN -> "오늘의 기도"
        AppLanguage.HINDI -> "आज की प्रार्थनाएँ"
    }

    fun monthlyBreakdown(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "توزيع الصلوات خلال الشهر"
        AppLanguage.COPTIC -> "Ⲡⲓⲫⲱϣ ⲛ̀ⲧⲉ ⲡⲓⲁⲃⲟⲧ"
        AppLanguage.ENGLISH -> "Monthly Prayer Breakdown"
        AppLanguage.FRENCH -> "Répartition mensuelle des prières"
        AppLanguage.SPANISH -> "Desglose mensual de oraciones"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Monatliche Gebetsaufteilung"
        AppLanguage.ITALIAN -> "Dettaglio mensile delle preghiere"
        AppLanguage.CHINESE -> "当月祷告分布"
        AppLanguage.JAPANESE -> "月間祈祷内訳"
        AppLanguage.KOREAN -> "월별 기도 분석"
        AppLanguage.HINDI -> "मासिक विवरण"
    }

    fun yearlySummary(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "التقرير السنوي والمعدل الشهري"
        AppLanguage.COPTIC -> "Ⲡⲓϫⲱⲕ ⲛ̀ⲧⲉ ϯⲣⲟⲙⲡⲓ"
        AppLanguage.ENGLISH -> "Yearly Summary & Monthly Trend"
        AppLanguage.FRENCH -> "Bilan annuel et évolution mensuelle"
        AppLanguage.SPANISH -> "Resumen anual y tendencia mensual"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Jahresübersicht und Monatstrends"
        AppLanguage.ITALIAN -> "Riepilogo annuale e andamento mensile"
        AppLanguage.CHINESE -> "年度总结与月度走势"
        AppLanguage.JAPANESE -> "年間総括と月別推移"
        AppLanguage.KOREAN -> "연간 요약 및 월간 추이"
        AppLanguage.HINDI -> "वार्षिक सारांश"
    }

    fun prayersLogHistory(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "سجل الصلوات بالتواريخ والأوقات"
        AppLanguage.COPTIC -> "Ⲡⲓⲥϧⲁⲓ ⲛ̀ⲧⲉ ⲛⲓⲥⲏⲟⲩ"
        AppLanguage.ENGLISH -> "Prayer Log History with Dates & Times"
        AppLanguage.FRENCH -> "Historique des prières avec dates et heures"
        AppLanguage.SPANISH -> "Historial de oraciones con fechas y horas"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Gebetsprotokoll mit Datum und Uhrzeit"
        AppLanguage.ITALIAN -> "Cronologia preghiere con date e orari"
        AppLanguage.CHINESE -> "带日期时间的祷告记录历史"
        AppLanguage.JAPANESE -> "日時付き祈祷履歴ログ"
        AppLanguage.KOREAN -> "일시별 기도 기록 히스토리"
        AppLanguage.HINDI -> "प्रार्थना इतिहास"
    }

    fun noLogsYet(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "لا توجد صلوات مسجلة في هذه الفترة حتى الآن. اضغط على أيقونة الصلاة لتسجيلها."
        AppLanguage.COPTIC -> "Ⲙ̀ⲙⲟⲛ ⲉⲩⲭⲏ ⲉⲥⲥϧⲏⲟⲩⲧ ϣⲁ ϯⲛⲟⲩ."
        AppLanguage.ENGLISH -> "No prayers recorded in this period yet. Tap any prayer card to log it."
        AppLanguage.FRENCH -> "Aucune prière enregistrée pour cette période. Appuyez sur une prière pour l'enregistrer."
        AppLanguage.SPANISH -> "No hay oraciones registradas en este período. Toca una oración para registrarla."
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Noch keine Gebete in diesem Zeitraum erfasst. Tippen Sie auf ein Gebet, um es zu protokollieren."
        AppLanguage.ITALIAN -> "Nessuna preghiera registrata in questo periodo. Tocca una preghiera per registrarla."
        AppLanguage.CHINESE -> "此期间尚无祈祷记录。点击任一时课卡片即可记录。"
        AppLanguage.JAPANESE -> "この期間の祈りの記録はまだありません。祈りカードをタップして記録できます。"
        AppLanguage.KOREAN -> "이 기간에 기록된 기도가 아직 없습니다. 기도 카드를 눌러 기록하세요."
        AppLanguage.HINDI -> "अभी तक कोई प्रार्थना दर्ज नहीं हुई"
    }

    fun verseSevenTimes(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "«سَبْعَ مَرَّاتٍ فِي النَّهَارِ سَبَّحْتُكَ عَلَى أَحْكَامِ عَدْلِكَ» (مزمور 119: 164)"
        AppLanguage.COPTIC -> "«Ϣⲁϣϥ ⲛ̀ⲥⲟⲡ ϧⲉⲛ ⲡⲓⲉϩⲟⲟⲩ ⲁⲓⲥⲙⲟⲩ ⲉ̀ⲣⲟⲕ ⲉ̀ϫⲉⲛ ⲛⲓϩⲁⲡ ⲛ̀ⲧⲉ ⲧⲉⲕⲙⲉⲑⲙⲏⲓ» (ⲯⲁⲗⲙⲟⲥ ⲣ̅ⲓ̅ⲏ̅)"
        AppLanguage.ENGLISH -> "\"Seven times a day I praise You, because of Your righteous judgments.\" (Psalm 119:164)"
        AppLanguage.FRENCH -> "« Sept fois par jour je te célèbre, à cause des lois de ta justice. » (Psaume 119:164)"
        AppLanguage.SPANISH -> "«Siete veces al día te alabo a causa de tus justos juicios.» (Salmo 119:164)"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "„Siebenmal am Tag lobe ich dich wegen deiner gerechten Urteile.“ (Psalm 119:164)"
        AppLanguage.ITALIAN -> "«Sette volte al giorno ti ho lodato per i tuoi giusti giudizi.» (Salmo 119:164)"
        AppLanguage.CHINESE -> "“我因你公义的典章一天七次赞美你。”（诗篇 119:164）"
        AppLanguage.JAPANESE -> "「私はあなたの一日に七度、あなたの正しい裁きのためにあなたを賛美します。」(詩篇 119:164)"
        AppLanguage.KOREAN -> "“내가 주의 의로운 규례들로 말미암아 하루 일곱 번씩 주를 찬양하나이다” (시편 119:164)"
        AppLanguage.HINDI -> "«मैं दिन में सात बार तेरी स्तुति करता हूँ» (भजन 119:164)"
    }

    fun languageSelection(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "لغة التطبيق"
        AppLanguage.COPTIC -> "Ϯⲁⲥⲡⲓ ⲛ̀ⲣⲉⲙⲛ̀ⲭⲏⲙⲓ"
        AppLanguage.ENGLISH -> "App Language"
        AppLanguage.FRENCH -> "Langue de l'application"
        AppLanguage.SPANISH -> "Idioma de la aplicación"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "App-Sprache"
        AppLanguage.ITALIAN -> "Lingua dell'applicazione"
        AppLanguage.CHINESE -> "应用语言"
        AppLanguage.JAPANESE -> "言語設定"
        AppLanguage.KOREAN -> "앱 언어"
        AppLanguage.HINDI -> "اختر اللغة / भाषा चुनें (Language)"
    }

    fun alarmTime(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "توقيت التنبيه"
        AppLanguage.COPTIC -> "Ⲡⲓⲥⲏⲟⲩ ⲙ̀ⲡⲓⲥⲟϩⲓ"
        AppLanguage.ENGLISH -> "Alarm Time"
        AppLanguage.FRENCH -> "Heure de l'alarme"
        AppLanguage.SPANISH -> "Hora de la alarma"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Alarmzeit"
        AppLanguage.ITALIAN -> "Orario sveglia"
        AppLanguage.CHINESE -> "提醒时间"
        AppLanguage.JAPANESE -> "アラーム時刻"
        AppLanguage.KOREAN -> "알람 시간"
        AppLanguage.HINDI -> "अलार्म समय"
    }

    fun soundAlert(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الصوت والاهتزاز"
        AppLanguage.COPTIC -> "Ⲡⲓϧⲣⲱⲟⲩ ⲛⲉⲙ ⲡⲓⲙⲟⲛⲙⲉⲛ"
        AppLanguage.ENGLISH -> "Sound & Vibration"
        AppLanguage.FRENCH -> "Son et vibration"
        AppLanguage.SPANISH -> "Sonido y vibración"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Ton & Vibration"
        AppLanguage.ITALIAN -> "Suono e vibrazione"
        AppLanguage.CHINESE -> "声音与振动"
        AppLanguage.JAPANESE -> "音とバイブレーション"
        AppLanguage.KOREAN -> "소리 및 진동"
        AppLanguage.HINDI -> "ध्वनि चेतावनी"
    }

    fun worldwideNotice(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "يعمل التطبيق في جميع دول العالم بحسب التوقيت المحلي لهاتفك، ويمكنك تعديل موعد كل صلاة بدقة بحسب رغبتك."
        AppLanguage.COPTIC -> "Ϥⲉⲣϩⲱⲃ ϧⲉⲛ ⲡⲓⲕⲟⲥⲙⲟⲥ ⲧⲏⲣϥ ⲕⲁⲧⲁ ⲡⲉⲕⲥⲏⲟⲩ ⲛ̀ⲧⲟⲡⲟⲥ."
        AppLanguage.ENGLISH -> "Works in all countries worldwide based on your device's local timezone. You can adjust the alarm time for each prayer as you wish."
        AppLanguage.FRENCH -> "Fonctionne dans tous les pays selon votre fuseau horaire local. Vous pouvez ajuster l'heure de chaque prière."
        AppLanguage.SPANISH -> "Funciona en todos los países según la zona horaria de su dispositivo. Puede ajustar la hora de cada oración a su gusto."
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Funktioniert weltweit in allen Ländern basierend auf der lokalen Zeitzone Ihres Geräts. Die Alarmzeiten können frei angepasst werden."
        AppLanguage.ITALIAN -> "Funziona in tutto il mondo in base al fuso orario locale. Puoi regolare l'orario di ogni preghiera liberamente."
        AppLanguage.CHINESE -> "基于您设备的本地时区，全球皆可使用。您可以随心调整每个时课的提醒时间。"
        AppLanguage.JAPANESE -> "端末の現地タイムゾーンに基づき世界中で機能します。各時課のアラーム時刻は自由に設定可能です。"
        AppLanguage.KOREAN -> "기기의 현지 표준시에 맞춰 전 세계 어디서나 동작합니다. 각 시간경 알람 시간을 자유롭게 설정할 수 있습니다."
        AppLanguage.HINDI -> "अंतरराष्ट्रीय समय क्षेत्र समर्थन"
    }

    fun close(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "إغلاق"
        AppLanguage.COPTIC -> "Ⲙⲁϣⲑⲁⲙ"
        AppLanguage.ENGLISH -> "Close"
        AppLanguage.FRENCH -> "Fermer"
        AppLanguage.SPANISH -> "Cerrar"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Schließen"
        AppLanguage.ITALIAN -> "Chiudi"
        AppLanguage.CHINESE -> "关闭"
        AppLanguage.JAPANESE -> "閉じる"
        AppLanguage.KOREAN -> "닫기"
        AppLanguage.HINDI -> "बंद करें"
    }

    fun save(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "حفظ"
        AppLanguage.COPTIC -> "Ⲁⲣⲉϩ"
        AppLanguage.ENGLISH -> "Save"
        AppLanguage.FRENCH -> "Enregistrer"
        AppLanguage.SPANISH -> "Guardar"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Speichern"
        AppLanguage.ITALIAN -> "Salva"
        AppLanguage.CHINESE -> "保存"
        AppLanguage.JAPANESE -> "保存"
        AppLanguage.KOREAN -> "저장"
        AppLanguage.HINDI -> "सहेजें"
    }

    fun deleteConfirm(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "حذف هذا السجل؟"
        AppLanguage.COPTIC -> "Ⲃⲱⲗ ⲉ̀ⲃⲟⲗ ⲙ̀ⲡⲁⲓⲥϧⲁⲓ?"
        AppLanguage.ENGLISH -> "Delete this log?"
        AppLanguage.FRENCH -> "Supprimer cet enregistrement ?"
        AppLanguage.SPANISH -> "¿Eliminar este registro?"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Diesen Eintrag löschen?"
        AppLanguage.ITALIAN -> "Eliminare questa voce?"
        AppLanguage.CHINESE -> "删除此记录？"
        AppLanguage.JAPANESE -> "この記録を削除しますか？"
        AppLanguage.KOREAN -> "이 기록을 삭제하시겠습니까?"
        AppLanguage.HINDI -> "क्या आप वाकई हटाना चाहते हैं?"
    }

    fun notificationPermissionRequired(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "يرجى السماح بالتنبيهات لكي يتمكن التطبيق من تذكيرك بمواعيد صلوات الأجبية."
        AppLanguage.COPTIC -> "Ⲁⲣⲓϩⲙⲟⲧ ⲙⲁ ϯⲉⲝⲟⲩⲥⲓⲁ ⲛ̀ⲛⲓⲥⲟϩⲓ."
        AppLanguage.ENGLISH -> "Please enable notification permissions so the app can alert you at prayer times."
        AppLanguage.FRENCH -> "Veuillez autoriser les notifications pour recevoir les alertes des heures de prière."
        AppLanguage.SPANISH -> "Por favor, active los permisos de notificación para recibir las alertas de oración."
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Bitte erlauben Sie Benachrichtigungen, damit die App Sie an die Gebetszeiten erinnern kann."
        AppLanguage.ITALIAN -> "Abilita i permessi di notifica per ricevere gli avvisi negli orari di preghiera."
        AppLanguage.CHINESE -> "请开启通知权限，以便应用在祷告时间提醒您。"
        AppLanguage.JAPANESE -> "祈りの時間に通知を受け取れるよう、通知権限を許可してください。"
        AppLanguage.KOREAN -> "기도 시간에 알림을 받을 수 있도록 알림 권한을 허용해 주세요."
        AppLanguage.HINDI -> "प्रार्थना अलर्ट के लिए सूचना अनुमति आवश्यक है"
    }

    fun allowPermission(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تفعيل التنبيهات"
        AppLanguage.COPTIC -> "Ⲧⲁϩⲟ ⲛⲓⲥⲟϩⲓ"
        AppLanguage.ENGLISH -> "Enable Notifications"
        AppLanguage.FRENCH -> "Activer les notifications"
        AppLanguage.SPANISH -> "Activar notificaciones"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Benachrichtigungen aktivieren"
        AppLanguage.ITALIAN -> "Attiva notifiche"
        AppLanguage.CHINESE -> "启用通知"
        AppLanguage.JAPANESE -> "通知を有効にする"
        AppLanguage.KOREAN -> "알림 활성화"
        AppLanguage.HINDI -> "अनुमति दें"
    }

    // Daily Verse & Meditation
    fun dailyVerseTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "آية اليوم والتأمل الروحي"
        AppLanguage.COPTIC -> "Ϯⲥⲙⲏ ⲙ̀ⲙⲏⲛⲓ ⲛⲉⲙ ⲡⲓⲙⲉⲩⲓ"
        AppLanguage.ENGLISH -> "Daily Verse & Meditation"
        AppLanguage.FRENCH -> "Verset Quotidien & Méditation"
        AppLanguage.SPANISH -> "Versículo Diario y Meditación"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Täglicher Vers & Meditation"
        AppLanguage.ITALIAN -> "Versetto del Giorno e Meditazione"
        AppLanguage.CHINESE -> "今日金句与灵修默想"
        AppLanguage.JAPANESE -> "今日のみ言葉と黙想"
        AppLanguage.KOREAN -> "오늘의 말씀과 묵상"
        AppLanguage.HINDI -> "दैनिक पवित्र वचन"
    }

    fun orthodoxBibleEgypt(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الكتاب المقدس الأرثوذكسي المعتمد في مصر"
        AppLanguage.COPTIC -> "Ⲡⲓϫⲱⲙ ⲉⲑⲟⲩⲁⲃ ⲛ̀Ⲟⲣⲑⲟⲇⲟⲝⲟⲥ"
        AppLanguage.ENGLISH -> "Orthodox Holy Scripture (Egypt)"
        AppLanguage.FRENCH -> "Sainte Écriture Orthodoxe (Égypte)"
        AppLanguage.SPANISH -> "Santa Escritura Ortodoxa (Egipto)"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Orthodoxe Heilige Schrift (Ägypten)"
        AppLanguage.ITALIAN -> "Sacra Scrittura Ortodossa (Egitto)"
        AppLanguage.CHINESE -> "正教圣经权威译本"
        AppLanguage.JAPANESE -> "正教会公認聖書"
        AppLanguage.KOREAN -> "정교회 성경 권위역"
        AppLanguage.HINDI -> "कॉप्टिक रूढ़िवादी चर्च"
    }

    fun spiritualExplanation(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الشرح والتأمل الآبائي الموجز"
        AppLanguage.COPTIC -> "Ⲡⲓⲃⲱⲗ ⲛ̀ⲧⲉ ⲛⲓⲓⲟϯ ⲉⲑⲟⲩⲁⲃ"
        AppLanguage.ENGLISH -> "Patristic Commentary & Reflection"
        AppLanguage.FRENCH -> "Commentaire et réflexion patristique"
        AppLanguage.SPANISH -> "Comentario y reflexión patrística"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Patristischer Kommentar & Betrachtung"
        AppLanguage.ITALIAN -> "Commento e riflessione patristica"
        AppLanguage.CHINESE -> "教父注疏与灵修启发"
        AppLanguage.JAPANESE -> "教父の註解と省察"
        AppLanguage.KOREAN -> "교부 주석 및 묵상"
        AppLanguage.HINDI -> "आध्यात्मिक मनन"
    }

    fun spiritualSoundsTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الأصوات الروحية والألحان الكنسية للتنبيه"
        AppLanguage.COPTIC -> "Ⲛⲓϧⲣⲱⲟⲩ ⲉⲑⲟⲩⲁⲃ ⲛⲉⲙ ⲛⲓϩⲱⲥ"
        AppLanguage.ENGLISH -> "Spiritual Sounds & Hymns for Alarms"
        AppLanguage.FRENCH -> "Sons spirituels et hymnes pour alarmes"
        AppLanguage.SPANISH -> "Sonidos espirituales e himnos para alarmas"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Geistliche Klänge & Hymnen für Alarme"
        AppLanguage.ITALIAN -> "Suoni spirituali e inni per allarmi"
        AppLanguage.CHINESE -> "传统教会圣乐与灵修提示音"
        AppLanguage.JAPANESE -> "教会の聖なる音色とアラーム"
        AppLanguage.KOREAN -> "영적 성음 및 교회 성가 알람"
        AppLanguage.HINDI -> "पवित्र ध्वनियाँ व घंटियाँ"
    }

    fun previewSound(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "معاينة الصوت"
        AppLanguage.COPTIC -> "Ⲥⲱⲧⲉⲙ ⲉ̀ⲡⲓϧⲣⲱⲟⲩ"
        AppLanguage.ENGLISH -> "Preview Sound"
        AppLanguage.FRENCH -> "Écouter"
        AppLanguage.SPANISH -> "Escuchar"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Anhören"
        AppLanguage.ITALIAN -> "Ascolta"
        AppLanguage.CHINESE -> "试听音效"
        AppLanguage.JAPANESE -> "音をプレビュー"
        AppLanguage.KOREAN -> "소리 미리듣기"
        AppLanguage.HINDI -> "सुनें"
    }

    fun stopSound(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "إيقاف"
        AppLanguage.COPTIC -> "Ⲙⲟⲛⲓ"
        AppLanguage.ENGLISH -> "Stop"
        AppLanguage.FRENCH -> "Arrêter"
        AppLanguage.SPANISH -> "Detener"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Stoppen"
        AppLanguage.ITALIAN -> "Ferma"
        AppLanguage.CHINESE -> "停止"
        AppLanguage.JAPANESE -> "停止"
        AppLanguage.KOREAN -> "정지"
        AppLanguage.HINDI -> "रोकें"
    }

    fun selectAlarmTone(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "اختر نغمة التنبيه الروحية"
        AppLanguage.COPTIC -> "Ⲥⲱⲧⲡ ⲙ̀ⲡⲓϧⲣⲱⲟⲩ ⲙ̀ⲡⲓⲥⲟϩⲓ"
        AppLanguage.ENGLISH -> "Select Spiritual Alarm Tone"
        AppLanguage.FRENCH -> "Choisir la sonnerie spirituelle"
        AppLanguage.SPANISH -> "Seleccionar tono espiritual"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Geistlichen Alarmton wählen"
        AppLanguage.ITALIAN -> "Seleziona tono spirituale"
        AppLanguage.CHINESE -> "选择圣乐提醒铃声"
        AppLanguage.JAPANESE -> "アラーム音を選択"
        AppLanguage.KOREAN -> "영적 알람음 선택"
        AppLanguage.HINDI -> "अलार्म टोन चुनें"
    }

    fun spiritualSoundsSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "استمع لمعاينة نغمات الأجراس القبطية والدُف والمثلث والناقوس الكنسي لتحديدها لكل صلاة:"
        AppLanguage.COPTIC -> "Ⲥⲱⲧⲉⲙ ⲉ̀ⲛⲓϧⲣⲱⲟⲩ ⲛ̀ⲧⲉ Ϯⲉⲕⲕⲗⲏⲥⲓⲁ ⲛ̀ⲣⲉⲙⲛ̀ⲭⲏⲙⲓ:"
        AppLanguage.ENGLISH -> "Preview authentic Coptic bells, cymbals, triangle, and monastic wood chimes for your prayer reminders:"
        AppLanguage.FRENCH -> "Écoutez et choisissez parmi les cloches coptes, cymbales et carillons monastiques :"
        AppLanguage.SPANISH -> "Escucha y selecciona entre campanas coptas, címbalos y campanillas monásticas:"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Hören Sie sich koptische Glocken, Zimbeln und klösterliche Glockenspiele an:"
        AppLanguage.ITALIAN -> "Ascolta e seleziona campane copte, cembali e campane monastiche:"
        AppLanguage.CHINESE -> "试听科普特钟声、钹、三角铁与修道院木板声，为各时课选择铃声："
        AppLanguage.JAPANESE -> "コプト教会の鐘、シンバル、トライアングル、修道院の木板音を試聴して祈りごとに設定できます："
        AppLanguage.KOREAN -> "콥트 교회 종소리, 심벌즈, 트라이앵글, 수도원 목제 타종음을 미리듣고 설정하세요:"
        AppLanguage.HINDI -> "कॉप्टिक घंटियाँ और पवित्र धुनें"
    }

    fun cancel(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "إلغاء"
        AppLanguage.COPTIC -> "Ⲭⲱ ⲉ̀ⲃⲟⲗ"
        AppLanguage.ENGLISH -> "Cancel"
        AppLanguage.FRENCH -> "Annuler"
        AppLanguage.SPANISH -> "Cancelar"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Abbrechen"
        AppLanguage.ITALIAN -> "Annulla"
        AppLanguage.CHINESE -> "取消"
        AppLanguage.JAPANESE -> "キャンセル"
        AppLanguage.KOREAN -> "취소"
        AppLanguage.HINDI -> "रद्द करें"
    }

    fun holyGospel(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الإنجيل المقدس"
        AppLanguage.COPTIC -> "Ⲡⲓⲉⲩⲁⲅⲅⲉⲗⲓⲟⲛ ⲉⲑⲟⲩⲁⲃ"
        AppLanguage.ENGLISH -> "The Holy Gospel"
        AppLanguage.FRENCH -> "Le Saint Évangile"
        AppLanguage.SPANISH -> "El Santo Evangelio"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Das Heilige Evangelium"
        AppLanguage.ITALIAN -> "Il Santo Vangelo"
        AppLanguage.CHINESE -> "神圣福音"
        AppLanguage.JAPANESE -> "聖福音"
        AppLanguage.KOREAN -> "거룩한 복음"
        AppLanguage.HINDI -> "पवित्र सुसमाचार"
    }

    fun holyGospelStand(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "قفوا بخوف أمام الله لسماع الإنجيل المقدس"
        AppLanguage.COPTIC -> "Ⲟⲩⲁⲛⲁⲅⲛⲱⲥⲓⲥ ⲉ̀ⲃⲟⲗ ϧⲉⲛ ⲡⲓⲉⲩⲁⲅⲅⲉⲗⲓⲟⲛ ⲉⲑⲟⲩⲁⲃ"
        AppLanguage.ENGLISH -> "Stand in the fear of God, let us hear the Holy Gospel"
        AppLanguage.FRENCH -> "Levons-nous avec crainte de Dieu pour écouter le Saint Évangile"
        AppLanguage.SPANISH -> "De pie con temor de Dios para escuchar el Santo Evangelio"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Steht in Gottesfurcht auf, um das Heilige Evangelium zu hören"
        AppLanguage.ITALIAN -> "In piedi con timore di Dio per ascoltare il Santo Vangelo"
        AppLanguage.CHINESE -> "以敬畏神的心站立，恭听神圣福音"
        AppLanguage.JAPANESE -> "神を畏れ敬いて立ち、聖福音を聴きましょう"
        AppLanguage.KOREAN -> "하나님을 경외함으로 일어서서 거룩한 복음을 들읍시다"
        AppLanguage.HINDI -> "✝ परमेश्वर के भय में खड़े हों, पवित्र सुसमाचार सुनें"
    }

    fun gloryToGodForever(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "والمجد لله دائماً أبدياً، آمين."
        AppLanguage.COPTIC -> "Ⲇⲟⲝⲁ ⲥⲓ Ⲕⲩⲣⲓⲉ ⲇⲟⲝⲁ ⲥⲓ. Ⲁ̀ⲙⲏⲛ."
        AppLanguage.ENGLISH -> "Glory to God forever. Amen."
        AppLanguage.FRENCH -> "Gloire à Dieu pour toujours. Amen."
        AppLanguage.SPANISH -> "Gloria a Dios por siempre. Amén."
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Ehre sei Gott in Ewigkeit. Amen."
        AppLanguage.ITALIAN -> "Gloria a Dio per sempre. Amen."
        AppLanguage.CHINESE -> "荣耀归于上帝，直到永远。阿们。"
        AppLanguage.JAPANESE -> "神に栄光あれ、世々限りなく。アーメン。"
        AppLanguage.KOREAN -> "영원토록 하나님께 영광을. 아멘."
        AppLanguage.HINDI -> "परमेश्वर की महिमा सदा सर्वदा हो, आमीन।"
    }

    fun gospelFinishedPrompt(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "أتممت قراءة الإنجيل المقدس"
        AppLanguage.COPTIC -> "Ⲁⲓϫⲱⲕ ⲉ̀ⲃⲟⲗ ⲙ̀ⲡⲓⲉⲩⲁⲅⲅⲉⲗⲓⲟⲛ"
        AppLanguage.ENGLISH -> "I finished reading the Holy Gospel"
        AppLanguage.FRENCH -> "J'ai terminé la lecture du Saint Évangile"
        AppLanguage.SPANISH -> "He terminado la lectura del Santo Evangelio"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Ich habe das Heilige Evangelium gelesen"
        AppLanguage.ITALIAN -> "Ho completato la lettura del Santo Vangelo"
        AppLanguage.CHINESE -> "我已读完神圣福音"
        AppLanguage.JAPANESE -> "聖福音の朗読を終えました"
        AppLanguage.KOREAN -> "거룩한 복음 읽기를 마쳤습니다"
        AppLanguage.HINDI -> "क्या आपने प्रार्थना पूरी कर ली है?"
    }

    fun recordPrayerNow(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "سجّل الصلاة الآن تلقائياً"
        AppLanguage.COPTIC -> "Ⲥϧⲁⲓ ϯⲉⲩⲭⲏ ϯⲛⲟⲩ"
        AppLanguage.ENGLISH -> "Record Prayer Automatically Now"
        AppLanguage.FRENCH -> "Enregistrer la prière automatiquement maintenant"
        AppLanguage.SPANISH -> "Registrar la oración automáticamente ahora"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Gebet jetzt automatisch aufzeichnen"
        AppLanguage.ITALIAN -> "Registra la preghiera automaticamente ora"
        AppLanguage.CHINESE -> "立即自动记录此祈祷"
        AppLanguage.JAPANESE -> "今すぐ祈りを自動記録する"
        AppLanguage.KOREAN -> "지금 자동으로 기도 기록하기"
        AppLanguage.HINDI -> "प्रार्थना दर्ज करें"
    }

    fun autoRecordedNotice(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "يتعرف التطبيق تلقائياً على إتمامك للصلاة في موعدها بمجرد الوصول لقراءة الإنجيل المقدس وتسجيلها بالتاريخ والوقت الفعليين."
        AppLanguage.COPTIC -> "Ⲥⲛⲁⲥϧⲁⲓ ⲉ̀ⲡⲓⲥⲁϫⲓ ⲙ̀ⲡⲓⲉϩⲟⲟⲩ ⲛⲉⲙ ϯⲁϫⲡ ϧⲉⲛ ⲡϫⲱⲕ ⲉ̀ⲃⲟⲗ ⲙ̀ⲡⲓⲉⲩⲁⲅⲅⲉⲗⲓⲟⲛ."
        AppLanguage.ENGLISH -> "The app automatically detects that you prayed on time upon reading the Holy Gospel, logging the exact date & time."
        AppLanguage.FRENCH -> "L'application reconnaît automatiquement que vous avez prié à l'heure dès la lecture du Saint Évangile."
        AppLanguage.SPANISH -> "La aplicación reconoce automáticamente que oraste a tiempo al leer el Santo Evangelio."
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Die App erkennt automatisch, dass Sie rechtzeitig gebetet haben, sobald Sie das Evangelium lesen."
        AppLanguage.ITALIAN -> "L'app riconosce automaticamente che hai pregato in tempo leggendo il Santo Vangelo."
        AppLanguage.CHINESE -> "当您阅读完神圣福音时，应用会自动记录您已准时完成祷告，并记录确切的日期和时间。"
        AppLanguage.JAPANESE -> "聖福音を朗読すると、アプリが時間通りの祈祷を自動認識し、正確な日時を記録します。"
        AppLanguage.KOREAN -> "거룩한 복음을 읽으면 앱이 정시 기도를 자동으로 인식하여 정확한 날짜와 시간을 기록합니다."
        AppLanguage.HINDI -> "प्रार्थना सफलतापूर्वक दर्ज हो गई"
    }

    fun prayerRecordedSuccess(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "✓ تم تسجيل الصلاة تلقائياً في موعدها بمجرد قراءة الإنجيل"
        AppLanguage.COPTIC -> "✓ Ⲁⲩⲥϧⲁⲓ ϯⲉⲩⲭⲏ ϧⲉⲛ ⲡⲉⲥⲥⲏⲟⲩ"
        AppLanguage.ENGLISH -> "✓ Prayer Automatically Logged Upon Reading Gospel"
        AppLanguage.FRENCH -> "✓ Prière automatiquement enregistrée dès la lecture de l'Évangile"
        AppLanguage.SPANISH -> "✓ Oración registrada automáticamente al leer el Evangelio"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "✓ Gebet beim Lesen des Evangeliums automatisch erfasst"
        AppLanguage.ITALIAN -> "✓ Preghiera registrata automaticamente leggendo il Vangelo"
        AppLanguage.CHINESE -> "✓ 阅读福音后已自动记录祈祷"
        AppLanguage.JAPANESE -> "✓ 福音朗読により祈りが自動記録されました"
        AppLanguage.KOREAN -> "✓ 복음 묵상 후 기도가 자동으로 기록되었습니다"
        AppLanguage.HINDI -> "प्रार्थना सहेजी गई"
    }

    fun unmarkPrayerPrompt(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "إلغاء التسجيل (لم أصلِّ)"
        AppLanguage.COPTIC -> "Ⲃⲱⲗ ⲉ̀ⲃⲟⲗ ⲙ̀ⲡⲓⲥϧⲁⲓ"
        AppLanguage.ENGLISH -> "Unmark (Did not pray)"
        AppLanguage.FRENCH -> "Annuler l'enregistrement (pas prié)"
        AppLanguage.SPANISH -> "Desmarcar (no oré)"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Markierung aufheben (nicht gebetet)"
        AppLanguage.ITALIAN -> "Annulla registrazione (non ho pregato)"
        AppLanguage.CHINESE -> "取消标记（未祈祷）"
        AppLanguage.JAPANESE -> "取り消す（祈っていません）"
        AppLanguage.KOREAN -> "기록 취소 (기도하지 않음)"
        AppLanguage.HINDI -> "चिह्न हटाएँ"
    }

    fun soundLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "صوت"
        AppLanguage.COPTIC -> "Ⲧⲥⲙⲏ"
        AppLanguage.ENGLISH -> "Sound"
        AppLanguage.FRENCH -> "Son"
        AppLanguage.SPANISH -> "Sonido"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Ton"
        AppLanguage.ITALIAN -> "Suono"
        AppLanguage.CHINESE -> "声音"
        AppLanguage.JAPANESE -> "音声"
        AppLanguage.KOREAN -> "소리"
        AppLanguage.HINDI -> "ध्वनि"
    }

    fun vibrateLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "اهتزاز"
        AppLanguage.COPTIC -> "Ⲡⲓⲙⲟⲛⲙⲉⲛ"
        AppLanguage.ENGLISH -> "Vibrate"
        AppLanguage.FRENCH -> "Vibration"
        AppLanguage.SPANISH -> "Vibración"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Vibration"
        AppLanguage.ITALIAN -> "Vibrazione"
        AppLanguage.CHINESE -> "震动"
        AppLanguage.JAPANESE -> "バイブ"
        AppLanguage.KOREAN -> "진동"
        AppLanguage.HINDI -> "कंपन"
    }

    fun peaceAndDiscipline(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "السلام والمواظبة"
        AppLanguage.COPTIC -> "Ϯϩⲓⲣⲏⲛⲏ ⲛⲉⲙ ϯϩⲩⲡⲟⲙⲟⲛⲏ"
        AppLanguage.ENGLISH -> "Peace & Discipline"
        AppLanguage.FRENCH -> "Paix et Discipline"
        AppLanguage.SPANISH -> "Paz y Disciplina"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Frieden & Beständigkeit"
        AppLanguage.ITALIAN -> "Pace e Disciplina"
        AppLanguage.CHINESE -> "平安与坚持"
        AppLanguage.JAPANESE -> "平和と規律"
        AppLanguage.KOREAN -> "평화와 절제"
        AppLanguage.HINDI -> "शांति और अनुशासन"
    }

    fun completedPrayersTodaySuffix(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "صلوات مكتملة اليوم"
        AppLanguage.COPTIC -> "ⲛⲓⲉⲩⲭⲏ ⲉ̀ⲧⲁⲩϫⲱⲕ ⲙ̀ⲫⲟⲟⲩ"
        AppLanguage.ENGLISH -> "canonical prayers prayed today"
        AppLanguage.FRENCH -> "prières canoniques accomplies aujourd'hui"
        AppLanguage.SPANISH -> "oraciones canónicas completadas hoy"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "abgeschlossene Horen heute"
        AppLanguage.ITALIAN -> "preghiere canoniche completate oggi"
        AppLanguage.CHINESE -> "今日已完成的时课"
        AppLanguage.JAPANESE -> "本日完了した時課"
        AppLanguage.KOREAN -> "오늘 완료된 시간경"
        AppLanguage.HINDI -> "आज पूरी की गई प्रार्थनाएँ"
    }

    fun groundedSearchTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "بحث أرثوذكسي موثق عبر Google Search Grounding"
        AppLanguage.COPTIC -> "Ⲕⲱϯ ⲛ̀ⲟⲣⲑⲟⲇⲟⲝⲟⲥ ⲉ̀ⲃⲟⲗ ϩⲓⲧⲉⲛ Google"
        AppLanguage.ENGLISH -> "Orthodox Grounded Search with Google"
        AppLanguage.FRENCH -> "Recherche orthodoxe ancrée avec Google"
        AppLanguage.SPANISH -> "Búsqueda ortodoxa fundamentada con Google"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Orthodoxe Suche mit Google-Verankerung"
        AppLanguage.ITALIAN -> "Ricerca ortodossa verificata con Google"
        AppLanguage.CHINESE -> "基于Google搜索的正统教会文献检索"
        AppLanguage.JAPANESE -> "Google検索に基づく正教会文献検索"
        AppLanguage.KOREAN -> "Google 검색 기반 정교회 지식 검색"
        AppLanguage.HINDI -> "Google आधारित रूढ़िवादी खोज"
    }

    fun groundedSearchSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "استفسر عن أي طقس، مناسبة، أو تفسير مزمور بدقة حية"
        AppLanguage.COPTIC -> "Ϣⲉⲛ ⲉ̀ⲑⲃⲉ ⲛⲓⲧⲁⲝⲓⲥ ⲛⲉⲙ ⲛⲓϣⲁⲓ ⲛⲉⲙ ⲛⲓⲯⲁⲗⲙⲟⲥ"
        AppLanguage.ENGLISH -> "Verify saints, liturgical feasts, and psalm interpretations"
        AppLanguage.FRENCH -> "Vérifiez les saints, fêtes liturgiques et psaumes"
        AppLanguage.SPANISH -> "Consulte santos, fiestas litúrgicas e interpretaciones"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Heilige, liturgische Feste und Psalmenauslegungen abfragen"
        AppLanguage.ITALIAN -> "Verifica santi, feste liturgiche e spiegazioni dei salmi"
        AppLanguage.CHINESE -> "实时查询圣徒、礼仪节期与诗篇注解"
        AppLanguage.JAPANESE -> "聖人、典礼の祝日、詩篇の注釈を検索"
        AppLanguage.KOREAN -> "성인, 전례 축일, 시편 해설 실시간 검색"
        AppLanguage.HINDI -> "संतों, पर्वों व भजनों की व्याख्या खोजें"
    }

    fun groundedSearchAction(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "بحث ↵"
        AppLanguage.COPTIC -> "Ⲕⲱϯ ↵"
        AppLanguage.ENGLISH -> "Search ↵"
        AppLanguage.FRENCH -> "Rechercher ↵"
        AppLanguage.SPANISH -> "Buscar ↵"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Suchen ↵"
        AppLanguage.ITALIAN -> "Cerca ↵"
        AppLanguage.CHINESE -> "搜索 ↵"
        AppLanguage.JAPANESE -> "検索 ↵"
        AppLanguage.KOREAN -> "검색 ↵"
        AppLanguage.HINDI -> "खोजें ↵"
    }

    fun closeButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "إغلاق"
        AppLanguage.COPTIC -> "Ⲙⲁϣⲑⲁⲙ"
        AppLanguage.ENGLISH -> "Close"
        AppLanguage.FRENCH -> "Fermer"
        AppLanguage.SPANISH -> "Cerrar"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Schließen"
        AppLanguage.ITALIAN -> "Chiudi"
        AppLanguage.CHINESE -> "关闭"
        AppLanguage.JAPANESE -> "閉じる"
        AppLanguage.KOREAN -> "닫기"
        AppLanguage.HINDI -> "बंद करें"
    }

    fun cancelButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "إلغاء"
        AppLanguage.COPTIC -> "Ⲃⲱⲗ ⲉ̀ⲃⲟⲗ"
        AppLanguage.ENGLISH -> "Cancel"
        AppLanguage.FRENCH -> "Annuler"
        AppLanguage.SPANISH -> "Cancelar"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Abbrechen"
        AppLanguage.ITALIAN -> "Annulla"
        AppLanguage.CHINESE -> "取消"
        AppLanguage.JAPANESE -> "キャンセル"
        AppLanguage.KOREAN -> "취소"
        AppLanguage.HINDI -> "रद्द करें"
    }

    // Visual Reports & Interactive Charts
    fun visualDashboard(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "لوحة التقارير والرسوم البيانية"
        AppLanguage.COPTIC -> "Ⲡⲓⲡⲓⲛⲁⲝ ⲛ̀ⲧⲉ ⲛⲓⲉⲩⲭⲏ"
        AppLanguage.ENGLISH -> "Visual Dashboard & Charts"
        AppLanguage.FRENCH -> "Tableau de bord visuel & graphiques"
        AppLanguage.SPANISH -> "Panel visual y gráficos"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Visuelles Dashboard & Diagramme"
        AppLanguage.ITALIAN -> "Dashboard visivo e grafici"
        AppLanguage.CHINESE -> "视觉报表与图表"
        AppLanguage.JAPANESE -> "ビジュアル統計ダッシュボード"
        AppLanguage.KOREAN -> "시각적 대시보드 및 차트"
        AppLanguage.HINDI -> "आध्यात्मिक डैशबोर्ड"
    }

    fun prayerFrequency(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "معدل تكرار الصلوات"
        AppLanguage.COPTIC -> "Ⲡⲓⲁⲥⲡⲁⲥⲙⲟⲥ ⲛ̀ⲧⲉ ⲛⲓⲉⲩⲭⲏ"
        AppLanguage.ENGLISH -> "Prayer Frequency"
        AppLanguage.FRENCH -> "Fréquence des prières"
        AppLanguage.SPANISH -> "Frecuencia de oraciones"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Gebetshäufigkeit"
        AppLanguage.ITALIAN -> "Frequenza delle preghiere"
        AppLanguage.CHINESE -> "祷告频次"
        AppLanguage.JAPANESE -> "祈祷頻度"
        AppLanguage.KOREAN -> "기도 빈도"
        AppLanguage.HINDI -> "प्रार्थना आवृत्ति"
    }

    fun dailyProgressChart(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "مخطط السواعي وتوزيع الـ 24 ساعة"
        AppLanguage.COPTIC -> "Ⲡⲓⲕⲩⲕⲗⲟⲥ ⲛ̀ⲛⲓⲁϫⲡ"
        AppLanguage.ENGLISH -> "Daily Canonical Hours & 24h Timeline"
        AppLanguage.FRENCH -> "Heures canoniques quotidiennes & ligne de 24h"
        AppLanguage.SPANISH -> "Horas canónicas diarias y cronología de 24h"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Tägliche Horen & 24h-Zeitachse"
        AppLanguage.ITALIAN -> "Ore canoniche quotidiane e timeline 24h"
        AppLanguage.CHINESE -> "每日时课与24小时时间轴"
        AppLanguage.JAPANESE -> "時課と24時間タイムライン"
        AppLanguage.KOREAN -> "일일 시간경 및 24시간 타임라인"
        AppLanguage.HINDI -> "दैनिक प्रगति चार्ट"
    }

    fun monthlyProgressChart(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "رسم بياني لتكرار الصلوات اليومي"
        AppLanguage.COPTIC -> "Ⲡⲓⲥⲱⲛⲧ ⲛ̀ⲧⲉ ⲡⲓⲁⲃⲟⲧ"
        AppLanguage.ENGLISH -> "Daily Prayer Frequency Bar Chart"
        AppLanguage.FRENCH -> "Graphique à barres de fréquence quotidienne"
        AppLanguage.SPANISH -> "Gráfico de barras de frecuencia diaria"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Balkendiagramm der täglichen Gebetshäufigkeit"
        AppLanguage.ITALIAN -> "Grafico a barre della frequenza giornaliera"
        AppLanguage.CHINESE -> "每日祷告频率柱状图"
        AppLanguage.JAPANESE -> "日別祈祷頻度バーチャート"
        AppLanguage.KOREAN -> "일일 기도 빈도 막대 그래프"
        AppLanguage.HINDI -> "मासिक प्रगति चार्ट"
    }

    fun yearlyProgressChart(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "منحنى التقدم الشهري عبر العام (12 شهراً)"
        AppLanguage.COPTIC -> "Ⲡⲓϫⲱⲕ ⲛ̀ϯⲣⲟⲙⲡⲓ"
        AppLanguage.ENGLISH -> "12-Month Annual Prayer Trajectory"
        AppLanguage.FRENCH -> "Courbe annuelle de progression sur 12 mois"
        AppLanguage.SPANISH -> "Curva anual de progreso de 12 meses"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "12-Monats-Jahrestrendkurve"
        AppLanguage.ITALIAN -> "Curva di progressione annuale a 12 mesi"
        AppLanguage.CHINESE -> "12个月年度祈祷趋势走势图"
        AppLanguage.JAPANESE -> "12ヶ月の年間祈祷推移グラフ"
        AppLanguage.KOREAN -> "12개월 연간 기도 진행 추이"
        AppLanguage.HINDI -> "वार्षिक प्रगति चार्ट"
    }

    fun calendarActivityHeatmap(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "خريطة الالتزام الشهري (Activity Heatmap)"
        AppLanguage.COPTIC -> "Ⲡⲓⲙⲏⲏϣ ⲛ̀ⲛⲓⲉϩⲟⲟⲩ"
        AppLanguage.ENGLISH -> "Monthly Activity Heatmap"
        AppLanguage.FRENCH -> "Carte d'activité mensuelle"
        AppLanguage.SPANISH -> "Mapa de actividad mensual"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Monatliche Aktivitätskarte"
        AppLanguage.ITALIAN -> "Mappa delle attività mensili"
        AppLanguage.CHINESE -> "月度活跃度热力图"
        AppLanguage.JAPANESE -> "月間活動ヒートマップ"
        AppLanguage.KOREAN -> "월간 활동 히트맵"
        AppLanguage.HINDI -> "प्रार्थना गतिविधि हीटमैप"
    }

    fun prayerDistribution(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "توزيع نسب الصلوات (Donut Chart)"
        AppLanguage.COPTIC -> "Ⲡⲓⲫⲱϣ ⲛ̀ⲧⲉ ⲛⲓⲁϫⲡ"
        AppLanguage.ENGLISH -> "Prayer Distribution Breakdown"
        AppLanguage.FRENCH -> "Répartition des heures de prière"
        AppLanguage.SPANISH -> "Distribución de las horas de oración"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Verteilung der Gebetszeiten"
        AppLanguage.ITALIAN -> "Distribuzione delle ore di preghiera"
        AppLanguage.CHINESE -> "各时课祷告比例分布"
        AppLanguage.JAPANESE -> "時課ごとの祈り分布"
        AppLanguage.KOREAN -> "기도별 비율 분포도"
        AppLanguage.HINDI -> "प्रार्थना वितरण"
    }

    fun consistencyScore(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "نسبة الالتزام"
        AppLanguage.COPTIC -> "Ⲡⲓⲧⲁϫⲣⲟ"
        AppLanguage.ENGLISH -> "Consistency"
        AppLanguage.FRENCH -> "Régularité"
        AppLanguage.SPANISH -> "Constancia"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Beständigkeit"
        AppLanguage.ITALIAN -> "Costanza"
        AppLanguage.CHINESE -> "坚持度评分"
        AppLanguage.JAPANESE -> "継続達成度"
        AppLanguage.KOREAN -> "꾸준함 지수"
        AppLanguage.HINDI -> "निरंतरता स्कोर"
    }

    fun dailyAverage(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "المعدل اليومي"
        AppLanguage.COPTIC -> "Ⲡⲓⲙⲏⲧⲣⲟⲛ ⲙ̀ⲙⲏⲛⲓ"
        AppLanguage.ENGLISH -> "Daily Average"
        AppLanguage.FRENCH -> "Moyenne quotidienne"
        AppLanguage.SPANISH -> "Promedio diario"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Tagesdurchschnitt"
        AppLanguage.ITALIAN -> "Media giornaliera"
        AppLanguage.CHINESE -> "日均祈祷次数"
        AppLanguage.JAPANESE -> "1日の平均祈祷回数"
        AppLanguage.KOREAN -> "일일 평균"
        AppLanguage.HINDI -> "दैनिक औसत"
    }

    // Cloud Sync & Firestore
    fun cloudSyncTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "المزامنة السحابية عبر الأجهزة (Cloud Sync)"
        AppLanguage.COPTIC -> "Ⲡⲓⲧⲱⲙⲧ ⲛ̀ⲛⲓⲉⲩⲭⲏ ⲉ̀ⲧ̀ⲫⲉ (Cloud Sync)"
        AppLanguage.ENGLISH -> "Cross-Device Cloud Sync"
        AppLanguage.FRENCH -> "Synchronisation Cloud multi-appareils"
        AppLanguage.SPANISH -> "Sincronización en la nube multidispositivo"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Geräteübergreifende Cloud-Synchronisierung"
        AppLanguage.ITALIAN -> "Sincronizzazione cloud multidispositivo"
        AppLanguage.CHINESE -> "跨设备云端同步 (Cloud Sync)"
        AppLanguage.JAPANESE -> "マルチデバイス・クラウド同期"
        AppLanguage.KOREAN -> "기기 간 클라우드 동기화"
        AppLanguage.HINDI -> "क्लाउड बैकअप व सिंक"
    }

    fun cloudSyncSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "مزامنة سجل الصلوات والإعدادات تلقائياً عبر جميع أجهزتك بواسطة Firestore"
        AppLanguage.COPTIC -> "Ⲧⲱⲙⲧ ⲛ̀ⲛⲉⲕⲉⲩⲭⲏ ⲛⲉⲙ ⲛⲉⲕⲥⲩⲛⲑⲏⲕⲏ ϧⲉⲛ ⲛⲉⲕⲥⲩⲥⲕⲉⲩⲏ ⲧⲏⲣⲟⲩ."
        AppLanguage.ENGLISH -> "Sync prayer history and settings across all your devices with Firestore"
        AppLanguage.FRENCH -> "Synchronisez l'historique des prières et les paramètres sur tous vos appareils"
        AppLanguage.SPANISH -> "Sincroniza el historial de oraciones y configuraciones en todos tus dispositivos"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Synchronisieren Sie Gebetsverlauf und Einstellungen auf allen Ihren Geräten"
        AppLanguage.ITALIAN -> "Sincronizza la cronologia delle preghiere e le impostazioni su tutti i dispositivi"
        AppLanguage.CHINESE -> "通过 Firestore 自动在您的所有设备间同步祷告历史和个性化设置"
        AppLanguage.JAPANESE -> "Firestoreにより、すべての端末で祈りの履歴と設定を自動同期します"
        AppLanguage.KOREAN -> "Firestore를 통해 모든 기기에서 기도 기록 및 설정을 자동으로 동기화합니다"
        AppLanguage.HINDI -> "सभी उपकरणों पर प्रार्थना डेटा सुरक्षित रखें"
    }

    fun syncStatusSynced(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "متزامن سحابياً بالكامل (Firestore)"
        AppLanguage.COPTIC -> "Ⲁⲩⲧⲱⲙⲧ ⲉ̀ⲃⲟⲗ"
        AppLanguage.ENGLISH -> "All Synced via Firestore"
        AppLanguage.FRENCH -> "Entièrement synchronisé (Firestore)"
        AppLanguage.SPANISH -> "Completamente sincronizado (Firestore)"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Vollständig synchronisiert (Firestore)"
        AppLanguage.ITALIAN -> "Completamente sincronizzato (Firestore)"
        AppLanguage.CHINESE -> "已全部云同步 (Firestore)"
        AppLanguage.JAPANESE -> "クラウド同期完了 (Firestore)"
        AppLanguage.KOREAN -> "클라우드 동기화 완료 (Firestore)"
        AppLanguage.HINDI -> "सिंक पूर्ण (समकालिक)"
    }

    fun syncStatusSyncing(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "جارٍ المزامنة السحابية..."
        AppLanguage.COPTIC -> "Ⲉϥⲧⲱⲙⲧ..."
        AppLanguage.ENGLISH -> "Syncing with Cloud..."
        AppLanguage.FRENCH -> "Synchronisation en cours..."
        AppLanguage.SPANISH -> "Sincronizando con la nube..."
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Wird synchronisiert..."
        AppLanguage.ITALIAN -> "Sincronizzazione in corso..."
        AppLanguage.CHINESE -> "正在同步至云端..."
        AppLanguage.JAPANESE -> "クラウドと同期中..."
        AppLanguage.KOREAN -> "클라우드 동기화 중..."
        AppLanguage.HINDI -> "सिंक हो रहा है..."
    }

    fun syncStatusOffline(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الوضع المحلي (حفظ على هذا الجهاز)"
        AppLanguage.COPTIC -> "Ϧⲉⲛ ⲧⲁⲓⲥⲩⲥⲕⲉⲩⲏ ⲙ̀ⲙⲁⲩⲁⲧⲥ"
        AppLanguage.ENGLISH -> "Local Storage Mode"
        AppLanguage.FRENCH -> "Mode stockage local"
        AppLanguage.SPANISH -> "Modo de almacenamiento local"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Lokaler Speichermodus"
        AppLanguage.ITALIAN -> "Modalità memoria locale"
        AppLanguage.CHINESE -> "本地存储模式（保存在本机）"
        AppLanguage.JAPANESE -> "ローカル保存モード"
        AppLanguage.KOREAN -> "로컬 저장 모드 (이 기기에 저장)"
        AppLanguage.HINDI -> "ऑफ़लाइन मोड"
    }

    fun syncNow(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "مزامنة الآن"
        AppLanguage.COPTIC -> "Ⲧⲱⲙⲧ ϯⲛⲟⲩ"
        AppLanguage.ENGLISH -> "Sync Now"
        AppLanguage.FRENCH -> "Synchroniser"
        AppLanguage.SPANISH -> "Sincronizar ahora"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Jetzt synchronisieren"
        AppLanguage.ITALIAN -> "Sincronizza ora"
        AppLanguage.CHINESE -> "立即同步"
        AppLanguage.JAPANESE -> "今すぐ同期"
        AppLanguage.KOREAN -> "지금 동기화"
        AppLanguage.HINDI -> "अभी सिंक करें"
    }

    fun deviceSyncKey(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "مفتاح المزامنة (Sync Key)"
        AppLanguage.COPTIC -> "Ⲡⲓϣⲟϣⲧ ⲛ̀ⲧⲉ ⲡⲓⲧⲱⲙⲧ"
        AppLanguage.ENGLISH -> "Device Sync Key"
        AppLanguage.FRENCH -> "Clé de synchronisation"
        AppLanguage.SPANISH -> "Clave de sincronización"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Sync-Schlüssel"
        AppLanguage.ITALIAN -> "Chiave di sincronizzazione"
        AppLanguage.CHINESE -> "设备同步密钥 (Sync Key)"
        AppLanguage.JAPANESE -> "デバイス同期キー"
        AppLanguage.KOREAN -> "기기 동기화 키 (Sync Key)"
        AppLanguage.HINDI -> "डिवाइस सिंक कुंजी"
    }

    fun syncKeyDescription(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "استخدم نفس هذا المفتاح في هاتفك الآخر أو جهاز التابلت لربط السجل والصلوات تلقائياً."
        AppLanguage.COPTIC -> "Ⲕⲱ ⲙ̀ⲡⲁⲓϣⲟϣⲧ ϧⲉⲛ ⲛⲉⲕⲕⲉⲥⲩⲥⲕⲉⲩⲏ ⲉ̀ⲑⲣⲉ ⲛⲉⲕⲉⲩⲭⲏ ⲧⲱⲙⲧ."
        AppLanguage.ENGLISH -> "Use this same key on your other phone or tablet to link your prayer history automatically."
        AppLanguage.FRENCH -> "Utilisez cette même clé sur vos autres appareils pour lier automatiquement votre historique."
        AppLanguage.SPANISH -> "Usa esta misma clave en tus otros dispositivos para vincular tu historial automáticamente."
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Verwenden Sie denselben Schlüssel auf Ihren anderen Geräten für die automatische Verknüpfung."
        AppLanguage.ITALIAN -> "Usa questa stessa chiave sui tuoi altri dispositivi per collegare automaticamente la cronologia."
        AppLanguage.CHINESE -> "在您的其他手机或平板电脑上使用此相同密钥，即可自动关联同步祈祷历史。"
        AppLanguage.JAPANESE -> "他のスマートフォンやタブレットで同じキーを使用すると、祈りの履歴が自動的に連携されます。"
        AppLanguage.KOREAN -> "다른 스마트폰이나 태블릿에서 이 키를 입력하면 기도 기록이 자동으로 연동됩니다."
        AppLanguage.HINDI -> "दूसरे डिवाइस को जोड़ने के लिए इस कुंजी का उपयोग करें"
    }

    fun linkAnotherDevice(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "ربط بجهاز آخر بواسطة مفتاح"
        AppLanguage.COPTIC -> "Ⲧⲱⲙⲧ ⲛⲉⲙ ⲕⲉⲥⲩⲥⲕⲉⲩⲏ"
        AppLanguage.ENGLISH -> "Link with another Device Key"
        AppLanguage.FRENCH -> "Lier avec une autre clé"
        AppLanguage.SPANISH -> "Vincular con otra clave"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Mit anderem Schlüssel verknüpfen"
        AppLanguage.ITALIAN -> "Collega con un'altra chiave"
        AppLanguage.CHINESE -> "通过密钥关联其他设备"
        AppLanguage.JAPANESE -> "別のデバイスキーと連携"
        AppLanguage.KOREAN -> "다른 기기 키와 연동하기"
        AppLanguage.HINDI -> "अन्य डिवाइस जोड़ें"
    }

    fun enterSyncKeyPrompt(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "أدخل مفتاح المزامنة الخاص بجهازك الآخر للربط ومشاركة السجل:"
        AppLanguage.COPTIC -> "Ⲕⲱ ⲙ̀ⲡⲓϣⲟϣⲧ ⲛ̀ⲧⲉ ⲕⲉⲥⲩⲥⲕⲉⲩⲏ:"
        AppLanguage.ENGLISH -> "Enter the Sync Key from your other device to link and share history:"
        AppLanguage.FRENCH -> "Entrez la clé de synchronisation de votre autre appareil :"
        AppLanguage.SPANISH -> "Ingresa la clave de sincronización de tu otro dispositivo:"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Geben Sie den Sync-Schlüssel Ihres anderen Geräts ein:"
        AppLanguage.ITALIAN -> "Inserisci la chiave di sincronizzazione dell'altro dispositivo:"
        AppLanguage.CHINESE -> "输入另一台设备的同步密钥以同步并共享祈祷历史："
        AppLanguage.JAPANESE -> "同期して履歴を共有するため、別の端末の同期キーを入力してください："
        AppLanguage.KOREAN -> "다른 기기의 동기화 키를 입력하여 기도 기록을 연결하고 공유하세요:"
        AppLanguage.HINDI -> "सिंक कुंजी दर्ज करें"
    }

    fun saveAndSync(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "حفظ ومزامنة"
        AppLanguage.COPTIC -> "Ⲁⲣⲉϩ ⲟⲩⲟϩ ⲧⲱⲙⲧ"
        AppLanguage.ENGLISH -> "Save & Sync"
        AppLanguage.FRENCH -> "Enregistrer et synchroniser"
        AppLanguage.SPANISH -> "Guardar y sincronizar"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Speichern & Synchronisieren"
        AppLanguage.ITALIAN -> "Salva e sincronizza"
        AppLanguage.CHINESE -> "保存并同步"
        AppLanguage.JAPANESE -> "保存して同期"
        AppLanguage.KOREAN -> "저장 및 동기화"
        AppLanguage.HINDI -> "सहेजें और सिंक करें"
    }

    fun vibrationAndSoundTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "التنبيه بالاهتزاز والصوت معاً"
        AppLanguage.COPTIC -> "Ⲡⲓⲙⲟⲛⲙⲉⲛ ⲛⲉⲙ ⲡⲓϧⲣⲱⲟⲩ ⲉⲩⲥⲟⲡ"
        AppLanguage.ENGLISH -> "Vibration & Sound Alert Together"
        AppLanguage.FRENCH -> "Vibration et sonnerie ensemble"
        AppLanguage.SPANISH -> "Alerta por vibración y sonido juntos"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Vibration und Ton zusammen"
        AppLanguage.ITALIAN -> "Vibrazione e suono insieme"
        AppLanguage.CHINESE -> "振动与声音同步提醒"
        AppLanguage.JAPANESE -> "バイブレーションと音による同時アラーム"
        AppLanguage.KOREAN -> "진동 및 소리 동시 알림"
        AppLanguage.HINDI -> "ध्वनि और कंपन"
    }

    fun vibrationAndSoundDescription(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "يعمل الاهتزاز الإيقاعي جنباً إلى جنب مع الصوت الروحاني لضمان تنبيهك لموعد الصلاة حتى في الأماكن الهادئة أو عند خفض الصوت."
        AppLanguage.COPTIC -> "Ⲡⲓⲙⲟⲛⲙⲉⲛ ϣⲁϥⲉⲣϩⲱⲃ ⲛⲉⲙ ⲡⲓϧⲣⲱⲟⲩ ⲉ̀ⲑⲣⲉⲕⲛⲁϩϣ ⲉ̀ϯⲡⲣⲟⲥⲉⲩⲭⲏ."
        AppLanguage.ENGLISH -> "Rhythmic vibration pulses alongside the sacred chime ensure you never miss your canonical prayer time, even in silent mode."
        AppLanguage.FRENCH -> "Les vibrations rythmiques associées au carillon spirituel vous assurent de ne jamais manquer l'heure de la prière."
        AppLanguage.SPANISH -> "La vibración rítmica junto con el sonido sagrado asegura que no te pierdas la hora de la oración canónica."
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Rhythmische Vibration zusammen mit dem geistlichen Ton erinnert Sie pünktlich an das Stundengebet."
        AppLanguage.ITALIAN -> "La vibrazione ritmica insieme al suono spirituale assicura di non perdere mai l'ora della preghiera."
        AppLanguage.CHINESE -> "富有韵律的振动脉冲与神圣铃声协同生效，确保您在静音或喧闹环境中都不会错过时课祷告。"
        AppLanguage.JAPANESE -> "聖なるチャイムとリズミカルな振動が連携し、マナーモード時でも祈りの時間を確実に通知します。"
        AppLanguage.KOREAN -> "영적인 성음과 리드미컬한 진동이 함께 작동하여 무음 모드에서도 시간경 기도를 놓치지 않도록 알려줍니다."
        AppLanguage.HINDI -> "अलार्म के समय ध्वनि और कंपन प्रबंधित करें"
    }

    fun enableVibrationAll(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تفعيل الاهتزاز للكل"
        AppLanguage.COPTIC -> "Ⲧⲁϩⲟ ⲡⲓⲙⲟⲛⲙⲉⲛ ⲉ̀ⲡⲧⲏⲣϥ"
        AppLanguage.ENGLISH -> "Enable Vibrate for All"
        AppLanguage.FRENCH -> "Activer vibration pour tous"
        AppLanguage.SPANISH -> "Activar vibración para todos"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Vibration für alle aktivieren"
        AppLanguage.ITALIAN -> "Attiva vibrazione per tutti"
        AppLanguage.CHINESE -> "一键开启所有时课振动"
        AppLanguage.JAPANESE -> "すべての時課で振動を有効化"
        AppLanguage.KOREAN -> "모든 기도에 진동 활성화"
        AppLanguage.HINDI -> "सभी के लिए कंपन सक्षम करें"
    }

    fun disableVibrationAll(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "إيقاف الاهتزاز للكل"
        AppLanguage.COPTIC -> "Ⲱϣⲉⲙ ⲡⲓⲙⲟⲛⲙⲉⲛ ⲉ̀ⲡⲧⲏⲣϥ"
        AppLanguage.ENGLISH -> "Mute Vibration for All"
        AppLanguage.FRENCH -> "Couper vibration pour tous"
        AppLanguage.SPANISH -> "Desactivar vibración para todos"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Vibration für alle stummschalten"
        AppLanguage.ITALIAN -> "Disattiva vibrazione per tutti"
        AppLanguage.CHINESE -> "一键关闭所有时课振动"
        AppLanguage.JAPANESE -> "すべての時課で振動を無効化"
        AppLanguage.KOREAN -> "모든 기도에 진동 비활성화"
        AppLanguage.HINDI -> "सभी के लिए कंपन अक्षम करें"
    }

    fun enableSoundAll(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تفعيل الصوت للكل"
        AppLanguage.COPTIC -> "Ⲧⲁϩⲟ ⲡⲓϧⲣⲱⲟⲩ ⲉ̀ⲡⲧⲏⲣϥ"
        AppLanguage.ENGLISH -> "Enable Sound for All"
        AppLanguage.FRENCH -> "Activer son pour tous"
        AppLanguage.SPANISH -> "Activar sonido para todos"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Ton für alle aktivieren"
        AppLanguage.ITALIAN -> "Attiva suono per tutti"
        AppLanguage.CHINESE -> "一键开启所有时课声音"
        AppLanguage.JAPANESE -> "すべての時課で音を有効化"
        AppLanguage.KOREAN -> "모든 기도에 소리 활성화"
        AppLanguage.HINDI -> "सभी ध्वनियाँ चालू करें"
    }

    fun disableSoundAll(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "إيقاف الصوت للكل"
        AppLanguage.COPTIC -> "Ⲱϣⲉⲙ ⲡⲓϧⲣⲱⲟⲩ ⲉ̀ⲡⲧⲏⲣϥ"
        AppLanguage.ENGLISH -> "Mute Sound for All"
        AppLanguage.FRENCH -> "Couper le son pour tous"
        AppLanguage.SPANISH -> "Desactivar sonido para todos"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Ton für alle stummschalten"
        AppLanguage.ITALIAN -> "Disattiva suono per tutti"
        AppLanguage.CHINESE -> "一键静音所有时课声音"
        AppLanguage.JAPANESE -> "すべての時課で音をミュート"
        AppLanguage.KOREAN -> "모든 기도에 소리 음소거"
        AppLanguage.HINDI -> "सभी ध्वनियाँ म्यूट करें"
    }

    fun soundAndVibrationMode(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "صوت واهتزاز"
        AppLanguage.COPTIC -> "Ϧⲣⲱⲟⲩ + Ⲙⲟⲛⲙⲉⲛ"
        AppLanguage.ENGLISH -> "Sound & Vibrate"
        AppLanguage.FRENCH -> "Son & Vibreur"
        AppLanguage.SPANISH -> "Sonido y Vibración"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Ton & Vibration"
        AppLanguage.ITALIAN -> "Suono e Vibrazione"
        AppLanguage.CHINESE -> "声音 + 振动"
        AppLanguage.JAPANESE -> "音と振動"
        AppLanguage.KOREAN -> "소리 및 진동"
        AppLanguage.HINDI -> "ध्वनि + कंपन"
    }

    fun vibrationOnlyMode(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "اهتزاز فقط (صامت)"
        AppLanguage.COPTIC -> "Ⲙⲟⲛⲙⲉⲛ ⲙ̀ⲙⲁⲩⲁⲧϥ"
        AppLanguage.ENGLISH -> "Vibrate Only (Silent)"
        AppLanguage.FRENCH -> "Vibreur seul (Silencieux)"
        AppLanguage.SPANISH -> "Solo vibración (Silencio)"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Nur Vibration (Stumm)"
        AppLanguage.ITALIAN -> "Solo vibrazione (Silenzioso)"
        AppLanguage.CHINESE -> "仅振动（静音模式）"
        AppLanguage.JAPANESE -> "バイブレーションのみ（マナー）"
        AppLanguage.KOREAN -> "진동만 (무음 모드)"
        AppLanguage.HINDI -> "केवल कंपन"
    }

    fun soundOnlyMode(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "صوت فقط"
        AppLanguage.COPTIC -> "Ϧⲣⲱⲟⲩ ⲙ̀ⲙⲁⲩⲁⲧϥ"
        AppLanguage.ENGLISH -> "Sound Only"
        AppLanguage.FRENCH -> "Son seul"
        AppLanguage.SPANISH -> "Solo sonido"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Nur Ton"
        AppLanguage.ITALIAN -> "Solo suono"
        AppLanguage.CHINESE -> "仅声音"
        AppLanguage.JAPANESE -> "音のみ"
        AppLanguage.KOREAN -> "소리만"
        AppLanguage.HINDI -> "केवल ध्वनि"
    }

    fun completelyMuteMode(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "إشعار صامت بدون صوت أو اهتزاز"
        AppLanguage.COPTIC -> "Ⲭⲁⲣⲱϥ ⲉ̀ⲡⲧⲏⲣϥ"
        AppLanguage.ENGLISH -> "Silent Notifications (No Sound/Vibration)"
        AppLanguage.FRENCH -> "Silencieux (Sans son ni vibration)"
        AppLanguage.SPANISH -> "Silencioso (Sin sonido ni vibración)"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Stumm (Kein Ton/Keine Vibration)"
        AppLanguage.ITALIAN -> "Silenzioso (Nessun suono né vibrazione)"
        AppLanguage.CHINESE -> "完全静音（无声音与振动）"
        AppLanguage.JAPANESE -> "完全サイレント（音・振動なし）"
        AppLanguage.KOREAN -> "완전 무음 (소리/진동 없음)"
        AppLanguage.HINDI -> "मूक (साइलेंट)"
    }

    fun authWelcomeTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الأجبية المقدسة - كتاب صلوات السواعي"
        AppLanguage.COPTIC -> "Ϯⲁϫⲡⲓⲁ ⲉⲑⲟⲩⲁⲃ - Ⲡⲓϫⲱⲙ ⲛ̀ⲧⲉ ⲛⲓⲁϫⲡ"
        AppLanguage.ENGLISH -> "Holy Agpeya - Book of Canonical Hours"
        AppLanguage.FRENCH -> "Sainte Agpeya - Livre des Heures Canoniales"
        AppLanguage.SPANISH -> "Santa Agpeya - Libro de las Horas Canónicas"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Heilige Agpeya - Stundengebetbuch"
        AppLanguage.ITALIAN -> "Santa Agpeya - Libro delle Ore Canoniche"
        AppLanguage.CHINESE -> "科普特东正教圣时课经 (Agpeya)"
        AppLanguage.JAPANESE -> "コプト正教会 時課の祈り (アグペヤ)"
        AppLanguage.KOREAN -> "콥트 정교회 아그페야 시간경 기도서"
        AppLanguage.HINDI -> "अग्पेया प्रार्थना ऐप में आपका स्वागत है"
    }

    fun authWelcomeSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "صلوات السواعي القبطية الأرثوذكسية والمزامنة السحابية الفورية"
        AppLanguage.COPTIC -> "Ⲛⲓⲉⲩⲭⲏ ⲉⲑⲟⲩⲁⲃ ⲛ̀ⲧⲉ ϯⲉⲕⲕⲗⲏⲥⲓⲁ ⲛ̀ⲣⲉⲙⲛ̀ⲭⲏⲙⲓ ⲛ̀ⲟⲣⲑⲟⲇⲟⲝⲟⲥ"
        AppLanguage.ENGLISH -> "Coptic Orthodox Canonical Hours & Instant Cloud Prayer Sync"
        AppLanguage.FRENCH -> "Prières canoniales coptes orthodoxes et synchronisation cloud instantanée"
        AppLanguage.SPANISH -> "Oraciones canónicas coptas ortodoxas y sincronización en la nube al instante"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Koptisch-orthodoxe Stundengebete und sofortige Cloud-Synchronisierung"
        AppLanguage.ITALIAN -> "Preghiere canoniche copte ortodosse e sincronizzazione cloud istantanea"
        AppLanguage.CHINESE -> "科普特东正教七次日课与多设备即时云端祈祷同步"
        AppLanguage.JAPANESE -> "コプト正教会の日課の祈りとマルチデバイス即時クラウド同期"
        AppLanguage.KOREAN -> "콥트 정교회 7대 시간경 기도 및 기기 간 실시간 클라우드 동기화"
        AppLanguage.HINDI -> "दैनिक प्रार्थनाओं का पवित्र साथी"
    }

    fun stepSelectLanguage(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الخطوة الأولى: اختر لغة التطبيق"
        AppLanguage.COPTIC -> "Ⲡⲓⲧⲁϫⲣⲟ ⲁ̅: Ⲥⲱⲧⲡ ⲛ̀Ϯⲁⲥⲡⲓ"
        AppLanguage.ENGLISH -> "Step 1: Choose Your Language"
        AppLanguage.FRENCH -> "Étape 1 : Choisissez votre langue"
        AppLanguage.SPANISH -> "Paso 1: Seleccione su idioma"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Schritt 1: Sprache auswählen"
        AppLanguage.ITALIAN -> "Passo 1: Scegli la tua lingua"
        AppLanguage.CHINESE -> "第一步：选择应用与祷告语言"
        AppLanguage.JAPANESE -> "ステップ 1：言語を選択してください"
        AppLanguage.KOREAN -> "1단계: 기도 및 앱 언어 선택"
        AppLanguage.HINDI -> "1. अपनी पसंदीदा भाषा चुनें"
    }

    fun stepAccountSync(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الخطوة الثانية: تسجيل البريد لحفظ الصلوات سحابياً"
        AppLanguage.COPTIC -> "Ⲡⲓⲧⲁϫⲣⲟ ⲃ̅: Ⲧⲱⲙⲧ ⲛ̀ⲛⲓⲉⲩⲭⲏ ⲉ̀ⲧ̀ⲫⲉ"
        AppLanguage.ENGLISH -> "Step 2: Sign In with Email to Sync Prayers Online"
        AppLanguage.FRENCH -> "Étape 2 : Connectez-vous avec un e-mail pour synchroniser vos prières"
        AppLanguage.SPANISH -> "Paso 2: Iniciar sesión con correo para sincronizar oraciones"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Schritt 2: Mit E-Mail anmelden, um Gebete online zu sichern"
        AppLanguage.ITALIAN -> "Passo 2: Accedi con l'e-mail per sincronizzare le preghiere online"
        AppLanguage.CHINESE -> "第二步：输入电子邮箱以在云端保存与同步祷告记录"
        AppLanguage.JAPANESE -> "ステップ 2：メールでログインし祈りの記録をクラウド同期"
        AppLanguage.KOREAN -> "2단계: 이메일로 로그인하여 기도 기록을 온라인에 동기화"
        AppLanguage.HINDI -> "2. क्लाउड बैकअप खाता (वैकल्पिक)"
    }

    fun authEmailDescription(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "سجّل بريدك الإلكتروني لحفظ صلواتك على الإنترنت. عند فتح الأجبية من أي هاتف أو جهاز آخر بنفس البريد، ستجد سجل صلواتك ومواعيدك وتقاريرك مسجلة تلقائياً."
        AppLanguage.COPTIC -> "Ⲥϧⲁⲓ ⲡⲉⲕ-Email ⲉ̀ⲑⲣⲉ ⲛⲉⲕⲉⲩⲭⲏ ⲙⲟⲩⲛ ⲉ̀ⲃⲟⲗ ϧⲉⲛ ⲛⲓⲙⲁ ⲧⲏⲣⲟⲩ."
        AppLanguage.ENGLISH -> "Enter your email to save your prayers online. When you open the Agpeya on any other device with this email, your prayer records, alarms, and history sync automatically."
        AppLanguage.FRENCH -> "Enregistrez votre e-mail pour sauvegarder vos prières en ligne. Si vous ouvrez l'Agpeya sur un autre appareil, vos prières et rapports seront automatiquement restaurés."
        AppLanguage.SPANISH -> "Ingrese su correo para guardar sus oraciones en la nube. Al abrir la Agpeya desde cualquier otro dispositivo con este correo, sus datos se sincronizan automáticamente."
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Geben Sie Ihre E-Mail ein, um Gebete online zu speichern. Wenn Sie die Agpeya auf einem anderen Gerät mit derselben E-Mail öffnen, werden alle Gebete automatisch synchronisiert."
        AppLanguage.ITALIAN -> "Inserisci la tua e-mail per salvare le preghiere online. Aprendo l'Agpeya da qualsiasi altro dispositivo, le tue preghiere e la cronologia si sincronizzeranno automaticamente."
        AppLanguage.CHINESE -> "输入您的邮箱以在云端同步祷告记录。无论在任何手机、平板或新设备上使用此邮箱登录，您的祈祷历史、闹钟设置和图表都将自动恢复。"
        AppLanguage.JAPANESE -> "メールアドレスを登録すると祈りの記録がオンラインに保存されます。他のスマートフォンや端末で同じメールで開いても、祈り・アラーム・履歴が自動同期されます。"
        AppLanguage.KOREAN -> "이메일을 등록하여 기도 기록을 온라인에 저장하세요. 다른 휴대폰이나 기기에서 동일한 이메일로 앱을 열면 기도 기록과 알람 설정이 자동으로 복원됩니다."
        AppLanguage.HINDI -> "अपने डेटा को सिंक और सुरक्षित करने के लिए ईमेल दर्ज करें"
    }

    fun emailAddressLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "البريد الإلكتروني"
        AppLanguage.COPTIC -> "Ⲡⲓ-Email"
        AppLanguage.ENGLISH -> "Email Address"
        AppLanguage.FRENCH -> "Adresse e-mail"
        AppLanguage.SPANISH -> "Correo electrónico"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "E-Mail-Adresse"
        AppLanguage.ITALIAN -> "Indirizzo e-mail"
        AppLanguage.CHINESE -> "电子邮箱地址"
        AppLanguage.JAPANESE -> "メールアドレス"
        AppLanguage.KOREAN -> "이메일 주소"
        AppLanguage.HINDI -> "ईमेल पता"
    }

    fun passwordOptionalLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "كلمة المرور (اختياري لحماية حسابك)"
        AppLanguage.COPTIC -> "Ⲡⲓ-Password"
        AppLanguage.ENGLISH -> "Password (Optional / for account protection)"
        AppLanguage.FRENCH -> "Mot de passe (Facultatif / pour la protection)"
        AppLanguage.SPANISH -> "Contraseña (Opcional / para protección de la cuenta)"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Passwort (Optional / zum Kontoschutz)"
        AppLanguage.ITALIAN -> "Password (Facoltativa / per proteggere l'account)"
        AppLanguage.CHINESE -> "密码（可选 / 用于保护您的云端账户）"
        AppLanguage.JAPANESE -> "パスワード（任意 / アカウント保護用）"
        AppLanguage.KOREAN -> "비밀번호 (선택사항 / 계정 보호용)"
        AppLanguage.HINDI -> "पासवर्ड (वैकल्पिक)"
    }

    fun signInAndSyncButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تسجيل الدخول والمزامنة السحابية"
        AppLanguage.COPTIC -> "Ϣⲱⲡ ⲉ̀ϧⲟⲩⲛ ⲟⲩⲟϩ ⲧⲱⲙⲧ"
        AppLanguage.ENGLISH -> "Sign In & Sync Across Devices"
        AppLanguage.FRENCH -> "Se connecter et synchroniser sur le Cloud"
        AppLanguage.SPANISH -> "Iniciar sesión y sincronizar en la nube"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Anmelden & Geräte synchronisieren"
        AppLanguage.ITALIAN -> "Accedi e sincronizza sul Cloud"
        AppLanguage.CHINESE -> "登录并启用多设备云端同步"
        AppLanguage.JAPANESE -> "ログインしてクラウド同期を開始"
        AppLanguage.KOREAN -> "로그인 및 클라우드 동기화 시작"
        AppLanguage.HINDI -> "साइन इन और सिंक करें"
    }

    fun continueAsGuestButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "المتابعة كضيف (بدون مزامنة سحابية)"
        AppLanguage.COPTIC -> "Ⲙⲟϣⲓ ⲙ̀ⲫⲣⲏϯ ⲛ̀ⲟⲩϣⲉⲙⲙⲟ"
        AppLanguage.ENGLISH -> "Continue as Guest (Offline only)"
        AppLanguage.FRENCH -> "Continuer comme invité (Mode local)"
        AppLanguage.SPANISH -> "Continuar como invitado (Sin sincronización)"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Als Gast fortfahren (Nur lokal)"
        AppLanguage.ITALIAN -> "Continua come ospite (Solo locale)"
        AppLanguage.CHINESE -> "以访客身份继续（仅本地离线）"
        AppLanguage.JAPANESE -> "ゲストとして続行（ローカルのみ）"
        AppLanguage.KOREAN -> "게스트로 계속하기 (오프라인 전용)"
        AppLanguage.HINDI -> "अतिथि के रूप में जारी रखें"
    }

    fun accountLinkedTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الحساب السحابي المتصل"
        AppLanguage.COPTIC -> "Ⲡⲓⲧⲱⲙⲧ ⲉ̀ⲧ̀ⲫⲉ ⲉⲧⲧⲁϫⲣⲏⲟⲩⲧ"
        AppLanguage.ENGLISH -> "Connected Cloud Account"
        AppLanguage.FRENCH -> "Compte Cloud connecté"
        AppLanguage.SPANISH -> "Cuenta en la nube conectada"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Verbundenes Cloud-Konto"
        AppLanguage.ITALIAN -> "Account Cloud connesso"
        AppLanguage.CHINESE -> "已连接的云端同步账户"
        AppLanguage.JAPANESE -> "接続されたクラウド同期アカウント"
        AppLanguage.KOREAN -> "연결된 클라우드 동기화 계정"
        AppLanguage.HINDI -> "खाता सफलतापूर्वक लिंक किया गया"
    }

    fun switchAccountButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تبديل الحساب أو تغيير البريد"
        AppLanguage.COPTIC -> "Ϣⲓⲃϯ ⲙ̀ⲡⲓ-Email"
        AppLanguage.ENGLISH -> "Switch Account / Change Email"
        AppLanguage.FRENCH -> "Changer de compte / d'e-mail"
        AppLanguage.SPANISH -> "Cambiar de cuenta / de correo"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Konto wechseln / E-Mail ändern"
        AppLanguage.ITALIAN -> "Cambia account / e-mail"
        AppLanguage.CHINESE -> "切换账户或更换邮箱"
        AppLanguage.JAPANESE -> "アカウントの切り替え / メール変更"
        AppLanguage.KOREAN -> "계정 전환 / 이메일 변경"
        AppLanguage.HINDI -> "खाता बदलें"
    }

    fun emailRequiredPrompt(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "يرجى إدخال عنوان بريد إلكتروني صالح للمزامنة"
        AppLanguage.COPTIC -> "Ⲁⲣⲓϩⲙⲟⲧ ⲥϧⲁⲓ ⲟⲩ-Email ⲉϥⲧⲁϫⲣⲏⲟⲩⲧ"
        AppLanguage.ENGLISH -> "Please enter a valid email address for synchronization"
        AppLanguage.FRENCH -> "Veuillez entrer une adresse e-mail valide"
        AppLanguage.SPANISH -> "Por favor ingrese un correo electrónico válido"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Bitte geben Sie eine gültige E-Mail-Adresse ein"
        AppLanguage.ITALIAN -> "Inserisci un indirizzo e-mail valido"
        AppLanguage.CHINESE -> "请输入有效的电子邮箱地址以进行同步"
        AppLanguage.JAPANESE -> "同期用の有効なメールアドレスを入力してください"
        AppLanguage.KOREAN -> "동기화에 사용할 올바른 이메일 주소를 입력해 주세요"
        AppLanguage.HINDI -> "कृपया एक वैध ईमेल पता दर्ज करें"
    }

    fun cloudSyncAccount(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "حساب المزامنة السحابية"
        AppLanguage.COPTIC -> "Ⲡⲓⲧⲱⲙⲧ ⲉ̀ⲧ̀ⲫⲉ"
        AppLanguage.ENGLISH -> "Cloud Sync Account"
        AppLanguage.FRENCH -> "Compte de synchronisation Cloud"
        AppLanguage.SPANISH -> "Cuenta de sincronización en la nube"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Cloud-Synchronisationskonto"
        AppLanguage.ITALIAN -> "Account di sincronizzazione Cloud"
        AppLanguage.CHINESE -> "云端同步账户"
        AppLanguage.JAPANESE -> "クラウド同期アカウント"
        AppLanguage.KOREAN -> "클라우드 동기화 계정"
        AppLanguage.HINDI -> "क्लाउड सिंक खाता"
    }

    fun exportPdfReport(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تصدير تقرير التقدم (PDF)"
        AppLanguage.COPTIC -> "Ⲉⲛ ⲉ̀ⲃⲟⲗ PDF"
        AppLanguage.ENGLISH -> "Export Progress Report (PDF)"
        AppLanguage.FRENCH -> "Exporter le rapport de progression (PDF)"
        AppLanguage.SPANISH -> "Exportar informe de progreso (PDF)"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Fortschrittsbericht exportieren (PDF)"
        AppLanguage.ITALIAN -> "Esporta rapporto di avanzamento (PDF)"
        AppLanguage.CHINESE -> "导出灵修进度报告 (PDF)"
        AppLanguage.JAPANESE -> "進行状況レポートをエクスポート (PDF)"
        AppLanguage.KOREAN -> "진행 보고서 내보내기 (PDF)"
        AppLanguage.HINDI -> "PDF आध्यात्मिक रिपोर्ट निर्यात करें"
    }

    fun exportPdfSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "وثيقة رسمية باسم المستخدم وتفاصيل الصلوات ومعدل الإتمام"
        AppLanguage.COPTIC -> "Ⲡⲓⲥϧⲁⲓ ⲛ̀ⲧⲉ ⲛⲓⲉⲩⲭⲏ ⲙ̀ⲡⲓⲣⲉϥⲧⲱⲃϩ"
        AppLanguage.ENGLISH -> "Official document with user account name, details & prayer breakdown"
        AppLanguage.FRENCH -> "Document avec nom de l'utilisateur et détails des prières"
        AppLanguage.SPANISH -> "Documento con nombre de usuario y detalles de oraciones"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Dokument mit Benutzername und Gebetsdetails"
        AppLanguage.ITALIAN -> "Documento con nome utente e dettagli delle preghiere"
        AppLanguage.CHINESE -> "包含用户账户名、祷告明细与完成率的正式文件"
        AppLanguage.JAPANESE -> "ユーザー名、祈りの詳細、達成度を記載した公式レポート"
        AppLanguage.KOREAN -> "사용자 이름, 기도 세부 내역 및 완료율이 포함된 공식 문서"
        AppLanguage.HINDI -> "प्रार्थना इतिहास का सुंदर दस्तावेज डाउनलोड करें"
    }

    fun churchNameOptionalLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "اسم الكنيسة / الخدمة التي تقدم فيها (اختياري)"
        AppLanguage.COPTIC -> "Ⲫⲣⲁⲛ ⲛ̀ⲧⲉ Ϯⲉⲕⲕⲗⲏⲥⲓⲁ"
        AppLanguage.ENGLISH -> "Church Name / Ministry Served (Optional)"
        AppLanguage.FRENCH -> "Nom de l'église / Service (Optionnel)"
        AppLanguage.SPANISH -> "Nombre de la Iglesia / Servicio (Opcional)"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Name der Kirche / Dienst (Optional)"
        AppLanguage.ITALIAN -> "Nome della Chiesa / Servizio (Opzionale)"
        AppLanguage.CHINESE -> "所属教堂 / 事工名称 (可选)"
        AppLanguage.JAPANESE -> "所属教会名 / 奉仕先 (任意)"
        AppLanguage.KOREAN -> "출석 교회 / 사역지 (선택 사항)"
        AppLanguage.HINDI -> "चर्च का नाम (वैकल्पिक)"
    }

    fun churchNamePlaceholder(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "مثال: كنيسة السيدة العذراء مريم"
        AppLanguage.COPTIC -> "Ϯⲉⲕⲕⲗⲏⲥⲓⲁ ⲛ̀ⲧⲉ Ϯⲑⲉⲟⲧⲟⲕⲟⲥ Ⲙⲁⲣⲓⲁ"
        AppLanguage.ENGLISH -> "e.g., St. Mark Coptic Orthodox Church"
        AppLanguage.FRENCH -> "ex: Église Copte Orthodoxe Saint Marc"
        AppLanguage.SPANISH -> "ej: Iglesia Copta Ortodoxa San Marcos"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "z.B. Koptisch-Orthodoxe St. Markus Kirche"
        AppLanguage.ITALIAN -> "es: Chiesa Copta Ortodossa San Marco"
        AppLanguage.CHINESE -> "例如：圣马克科普特正教会"
        AppLanguage.JAPANESE -> "例：聖マルコ・コプト正教会"
        AppLanguage.KOREAN -> "예: 성 마르코 콥트 정교회"
        AppLanguage.HINDI -> "उदा. सेंट मार्क कॉप्टिक चर्च"
    }

    fun churchEmblemTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "شعار / أيقونة الكنيسة للتقرير"
        AppLanguage.COPTIC -> "Ⲡⲓⲥⲩⲙⲃⲟⲗⲟⲛ ⲛ̀ⲧⲉ Ϯⲉⲕⲕⲗⲏⲥⲓⲁ"
        AppLanguage.ENGLISH -> "Church Emblem / Badge for PDF Reports"
        AppLanguage.FRENCH -> "Insigne / Blason de l'église pour PDF"
        AppLanguage.SPANISH -> "Insignia / Emblema de la Iglesia para PDF"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Kirchen-Emblem / Wappen für PDF-Berichte"
        AppLanguage.ITALIAN -> "Emblema / Stemma della Chiesa per PDF"
        AppLanguage.CHINESE -> "PDF 报告的教堂徽章"
        AppLanguage.JAPANESE -> "PDF レポート用の教会エンブレム"
        AppLanguage.KOREAN -> "PDF 보고서용 교회 엠블럼"
        AppLanguage.HINDI -> "चर्च का प्रतीक चिह्न"
    }

    fun backupSectionTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "النسخ الاحتياطي والاستعادة المحلّية"
        AppLanguage.COPTIC -> "Ⲡⲓⲧⲱⲡ ⲛⲉⲙ ⲡⲓⲧⲁⲥⲑⲟ"
        AppLanguage.ENGLISH -> "Local Backup & Data Restore"
        AppLanguage.FRENCH -> "Sauvegarde et Restauration Locale"
        AppLanguage.SPANISH -> "Copia de Seguridad y Restauración"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Lokale Sicherung und Wiederherstellung"
        AppLanguage.ITALIAN -> "Backup e Ripristino Locale"
        AppLanguage.CHINESE -> "本地备份与恢复"
        AppLanguage.JAPANESE -> "ローカルバックアップと復元"
        AppLanguage.KOREAN -> "로컬 백업 및 데이터 복원"
        AppLanguage.HINDI -> "डेटा बैकअप और पुनर्स्थापना"
    }

    fun backupExportButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تصدير نسخة احتياطية (JSON)"
        AppLanguage.COPTIC -> "Ⲉⲛ ⲉ̀ⲃⲟⲗ ⲛ̀ⲟⲩⲧⲱⲡ (JSON)"
        AppLanguage.ENGLISH -> "Export Backup File (JSON)"
        AppLanguage.FRENCH -> "Exporter Sauvegarde (JSON)"
        AppLanguage.SPANISH -> "Exportar Copia (JSON)"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Sicherung exportieren (JSON)"
        AppLanguage.ITALIAN -> "Esporta Backup (JSON)"
        AppLanguage.CHINESE -> "导出备份文件 (JSON)"
        AppLanguage.JAPANESE -> "バックアップの出力 (JSON)"
        AppLanguage.KOREAN -> "백업 파일 내보내기 (JSON)"
        AppLanguage.HINDI -> "JSON बैकअप निर्यात करें"
    }

    fun backupRestoreButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "استعادة نسخة احتياطية"
        AppLanguage.COPTIC -> "Ⲧⲁⲥⲑⲟ ⲛ̀ⲟⲩⲧⲱⲡ"
        AppLanguage.ENGLISH -> "Restore from Backup File"
        AppLanguage.FRENCH -> "Restaurer une Sauvegarde"
        AppLanguage.SPANISH -> "Restaurar desde Copia"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Aus Sicherung wiederherstellen"
        AppLanguage.ITALIAN -> "Ripristina da Backup"
        AppLanguage.CHINESE -> "从备份文件恢复"
        AppLanguage.JAPANESE -> "バックアップから復元"
        AppLanguage.KOREAN -> "백업 파일에서 복원"
        AppLanguage.HINDI -> "बैकअप फ़ाइल पुनर्स्थापित करें"
    }

    fun backupRestoreSuccessMsg(count: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "تمت استعادة $count سجلاً روحيًا وجميع الإعدادات بنجاح!"
        AppLanguage.COPTIC -> "Ⲁⲛⲧⲁⲥⲑⲟ $count ⲛ̀ⲉⲩⲭⲏ ⲉⲑⲟⲩⲁⲃ!"
        AppLanguage.ENGLISH -> "Successfully restored $count prayer records & settings!"
        AppLanguage.FRENCH -> "Restauration réussie de $count enregistrements et paramètres !"
        AppLanguage.SPANISH -> "¡Se restauraron $count registros de oración y ajustes!"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "$count Gebetseinträge und Einstellungen erfolgreich wiederhergestellt!"
        AppLanguage.ITALIAN -> "Ripristinati con successo $count record di preghiera e impostazioni!"
        AppLanguage.CHINESE -> "成功恢复了 $count 条祷告记录及配置！"
        AppLanguage.JAPANESE -> "$count 件の祈りの記録と設定を復元しました！"
        AppLanguage.KOREAN -> "${count}개의 기도 기록과 설정이 성공적으로 복원되었습니다!"
        AppLanguage.HINDI -> " प्रार्थना रिकॉर्ड सफलतापूर्वक पुनर्स्थापित किए गए!"
    }

    // Candle Sanctuary Mode
    fun candleSanctuaryTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "محراب الشمعة والتأمل الروحي"
        AppLanguage.COPTIC -> "Ϯϩⲏⲥⲩⲭⲓⲁ ⲛ̀ⲧⲉ ⲛⲓⲗⲁⲙⲡⲁⲥ"
        AppLanguage.ENGLISH -> "Candle Sanctuary Focus Mode"
        AppLanguage.FRENCH -> "Santuaires des Bougies & Méditation"
        AppLanguage.SPANISH -> "Santuario de Velas y Reflexión"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Kerzen-Sanktuarium Fokussierung"
        AppLanguage.ITALIAN -> "Santuario delle Candele & Meditazione"
        AppLanguage.CHINESE -> "烛光沉思专注模式"
        AppLanguage.JAPANESE -> "ろうそくの聖所・瞑想モード"
        AppLanguage.KOREAN -> "촛불 성소 묵상 모드"
        AppLanguage.HINDI -> "خلوة"
    }

    // Annual Heatmap & Streaks
    fun annualHeatmapTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "التقويم الروحي الحراري السنوي (365 يومًا)"
        AppLanguage.COPTIC -> "Ⲡⲓⲁⲃⲟⲧ ⲛ̀ⲛⲓⲉⲩⲭⲏ ⲛ̀ⲧⲉ ϯⲣⲟⲙⲡⲓ (ⲧ̅ⲝ̅ⲉ̅ ⲛ̀ⲉϩⲟⲟⲩ)"
        AppLanguage.ENGLISH -> "Annual Spiritual Heatmap Grid (365 Days)"
        AppLanguage.FRENCH -> "Matrice Annuelle de Prières (365 Jours)"
        AppLanguage.SPANISH -> "Mapa de Calor Anual de Oración (365 Días)"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Jahres-Gebets-Heatmap (365 Tage)"
        AppLanguage.ITALIAN -> "Mappa di Calore Annuale di Preghiera"
        AppLanguage.CHINESE -> "年度祷告热力图 (365 天)"
        AppLanguage.JAPANESE -> "年間祈りのヒートマップ (365 日)"
        AppLanguage.KOREAN -> "연간 기도 히트맵 (365일)"
        AppLanguage.HINDI -> "वार्षिक प्रार्थना हीटमैप (365 दिन)"
    }

    fun currentStreakTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "سلسلة المواظبة الحالية"
        AppLanguage.COPTIC -> "Ⲡⲓⲧⲁϫⲣⲟ ⲛ̀ϯⲛⲟⲩ"
        AppLanguage.ENGLISH -> "Current Prayer Streak"
        AppLanguage.FRENCH -> "Série Actuelle de Prières"
        AppLanguage.SPANISH -> "Racha Actual de Oración"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Aktuelle Gebetsserie"
        AppLanguage.ITALIAN -> "Serie Attuale di Preghiera"
        AppLanguage.CHINESE -> "当前连续祷告"
        AppLanguage.JAPANESE -> "現在の祈りストリーク"
        AppLanguage.KOREAN -> "현재 기도 스트릭"
        AppLanguage.HINDI -> "वर्तमान निरंतरता"
    }

    fun longestStreakTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "أطول سلسلة مواظبة"
        AppLanguage.COPTIC -> "Ⲡⲓⲛⲓϣϯ ⲛ̀ⲧⲁϫⲣⲟ"
        AppLanguage.ENGLISH -> "Longest Prayer Streak"
        AppLanguage.FRENCH -> "Plus Longue Série"
        AppLanguage.SPANISH -> "Racha Más Larga"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Längste Gebetsserie"
        AppLanguage.ITALIAN -> "Serie Più Lunga"
        AppLanguage.CHINESE -> "最长连续祷告"
        AppLanguage.JAPANESE -> "最长ストリーク"
        AppLanguage.KOREAN -> "최장 기도 스트릭"
        AppLanguage.HINDI -> "सर्वश्रेष्ठ निरंतरता"
    }

    fun annualConsistencyTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "نسبة الالتزام السنوي"
        AppLanguage.COPTIC -> "Ⲡⲓⲧⲁϫⲣⲟ ⲛ̀ϯⲣⲟⲙⲡⲓ"
        AppLanguage.ENGLISH -> "Annual Consistency"
        AppLanguage.FRENCH -> "Consistance Annuelle"
        AppLanguage.SPANISH -> "Consistencia Anual"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Jahres-Konsistenz"
        AppLanguage.ITALIAN -> "Costanza Annuale"
        AppLanguage.CHINESE -> "年度坚持率"
        AppLanguage.JAPANESE -> "年間継続率"
        AppLanguage.KOREAN -> "연간 일관성"
        AppLanguage.HINDI -> "वार्षिक निष्ठा"
    }

    // Audio Recitation & Chants Player
    fun audioPlayerTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "الاستماع والتلاوة الروحية"
        AppLanguage.COPTIC -> "Ⲡⲓⲥⲱⲧⲉⲙ ⲛⲉⲙ ⲛⲓϩⲱⲥ"
        AppLanguage.ENGLISH -> "Audio Recitation & Chants"
        AppLanguage.FRENCH -> "Récitation Audio & Chant Liturgique"
        AppLanguage.SPANISH -> "Recitación de Audio y Cantos Coptos"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Audio-Rezitation & Liturgischer Gesang"
        AppLanguage.ITALIAN -> "Recitazione Audio e Canti Copti"
        AppLanguage.CHINESE -> "语音朗读与科普特圣咏"
        AppLanguage.JAPANESE -> "音声朗読とコプト聖歌"
        AppLanguage.KOREAN -> "음성 낭독 및 콥트 성가"
        AppLanguage.HINDI -> "ऑडियो पाठ और पवित्र भजन"
    }

    fun autoScrollSyncTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "مزامنة التمرير التلقائي مع الصوت"
        AppLanguage.COPTIC -> "Ⲡⲓⲥⲩⲅⲭⲣⲟⲛⲓⲥⲙⲟⲥ ⲛ̀ⲛⲓⲥϧⲁⲓ"
        AppLanguage.ENGLISH -> "Auto-Scroll Sync"
        AppLanguage.FRENCH -> "Défilement Auto Synchro"
        AppLanguage.SPANISH -> "Sincronización de Desplazamiento"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Automatischer Textlauf"
        AppLanguage.ITALIAN -> "Sincronizzazione Scorrimento Testo"
        AppLanguage.CHINESE -> "自动滚动与语音同步"
        AppLanguage.JAPANESE -> "音声連動自動スクロール"
        AppLanguage.KOREAN -> "음성 동기화 자동 스크롤"
        AppLanguage.HINDI -> "ऑटो-स्क्रॉल और ध्वनि सिंक"
    }

    // ==========================================
    // ABOUT APP, DEVELOPER INFO & CONTACT STRINGS
    // ==========================================

    fun aboutAppTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "عن التطبيق والمطور"
        AppLanguage.COPTIC -> "Ⲉⲑⲃⲉ ⲡⲓⲉⲫⲁⲣⲙⲟⲅⲏ"
        AppLanguage.ENGLISH -> "About App & Developer"
        AppLanguage.FRENCH -> "À propos de l'application"
        AppLanguage.SPANISH -> "Acerca de la aplicación"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Über die App & Entwickler"
        AppLanguage.ITALIAN -> "Informazioni sull'app"
        AppLanguage.CHINESE -> "关于应用与开发者"
        AppLanguage.JAPANESE -> "アプリと開発者について"
        AppLanguage.KOREAN -> "앱 및 개발자 정보"
        AppLanguage.HINDI -> "ऐप और डेवलपर के बारे में"
    }

    fun aboutAppSummary(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC ->
            "تطبيق أرثوذكسي متكامل لصلوات الأجبية (كتاب السواعي السبع)، المزامير، التأملات الإنجيلية اليومية، التقويم القبطي والقطمارس، صلوات يسوع السهمية، والتنبيهات الدقيقة بأجراس الكنيسة القبطية، مع دعم المزامنة السحابية عبر الأجهزة والعمل بدون إنترنت (100% Offline)."
        AppLanguage.COPTIC ->
            "Ⲡⲓϫⲱⲙ ⲛ̀ⲧⲉ ϯⲁⲅⲡⲓⲁ ⲛ̀ⲟⲣⲑⲟⲇⲟⲝⲟⲥ ⲛⲉⲙ ⲛⲓⲯⲁⲗⲙⲟⲥ ⲛⲉⲙ ⲛⲓⲉⲩⲭⲏ ⲛ̀ⲥⲟⲑⲛⲉϥ ⲛⲉⲙ ⲡⲓⲕⲁⲧⲁⲙⲉⲣⲟⲥ."
        AppLanguage.ENGLISH ->
            "A comprehensive Orthodox Agpeya canonical prayer book app featuring the seven canonical hours, Psalms, daily scripture meditations, Coptic calendar & Katameros, Jesus arrow prayers, precise liturgical bell alarms, cross-device cloud sync, and 100% offline support."
        AppLanguage.FRENCH ->
            "Application orthodoxe complète de l'Agpeya comprenant les sept heures canoniques, les Psaumes, les méditations quotidiennes, le calendrier copte, les prières jaculatoires et la synchronisation multi-appareils."
        AppLanguage.SPANISH ->
            "Aplicación ortodoxa completa de la Agpeya con las siete horas canónicas, Salmos, meditaciones bíblicas, calendario copto, oraciones breves y sincronización entre dispositivos."
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN ->
            "Umfassende orthodoxe Agpeya-Stundengebet-App mit den sieben kanonischen Horen, Psalmen, täglichen Bibelmeditationen, koptischem Kalender, Stoßgebeten und geräteübergreifender Synchronisation."
        AppLanguage.ITALIAN ->
            "Applicazione ortodossa completa dell'Agpeya con le sette ore canoniche, i Salmi, le meditazioni bibliche, il calendario copto e la sincronizzazione multi-dispositivo."
        AppLanguage.CHINESE ->
            "正统科普特时辰祈祷书（Agpeya）应用，包含每日七个祈祷时辰、诗篇、圣经默想、科普特历法及跨设备同步。"
        AppLanguage.JAPANESE ->
            "正教会アグペヤ（時課祈祷書）アプリ。7つの時課、詩編、毎日の聖書黙想、コプト暦、端末間同期をサポート。"
        AppLanguage.KOREAN ->
            "7개 성무일도 기도, 시편, 매일 성경 묵상, 콥트 달력 및 다중 기기 동기화를 지원하는 정교회 아그페야 기도서 앱."
        AppLanguage.HINDI ->
            "ऑर्थोडॉक्स अगपेया प्रार्थना पुस्तक ऐप जिसमें सातों प्रार्थना घंटे, भजन संहिता, दैनिक बाइबिल ध्यान और बहु-उपकरण सिंक शामिल हैं।"
    }

    fun developerCreditLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "إعداد وبرمجة وتطوير:"
        AppLanguage.COPTIC -> "Ⲁϥⲑⲁⲙⲓⲟϥ ⲛ̀ϫⲉ:"
        AppLanguage.ENGLISH -> "Developed & Created by:"
        AppLanguage.FRENCH -> "Développé et créé par :"
        AppLanguage.SPANISH -> "Desarrollado y creado por:"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Entwickelt & erstellt von:"
        AppLanguage.ITALIAN -> "Sviluppato e creato da:"
        AppLanguage.CHINESE -> "开发者与设计者："
        AppLanguage.JAPANESE -> "開発・制作："
        AppLanguage.KOREAN -> "개발 및 제작:"
        AppLanguage.HINDI -> "डेवलपर और निर्माता:"
    }

    fun developerNameText(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "جورج يوسف"
        AppLanguage.COPTIC -> "Ⲅⲉⲱⲣⲅⲓⲟⲥ Ⲓⲱⲥⲏⲫ (George Youssef)"
        else -> "George Youssef"
    }

    fun contactDeveloperTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "طرق التواصل والدعم الفني"
        AppLanguage.COPTIC -> "Ⲡⲓⲥⲁϫⲓ ⲛⲉⲙ ⲡⲓⲃⲟⲏⲑⲟⲥ"
        AppLanguage.ENGLISH -> "Contact Developer & Support"
        AppLanguage.FRENCH -> "Contacter le développeur & Support"
        AppLanguage.SPANISH -> "Contactar al desarrollador y Soporte"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "Entwickler kontaktieren & Support"
        AppLanguage.ITALIAN -> "Contatta lo sviluppatore e Supporto"
        AppLanguage.CHINESE -> "联系开发者与支持"
        AppLanguage.JAPANESE -> "開発者への連絡とサポート"
        AppLanguage.KOREAN -> "개발자 연락처 및 기술 지원"
        AppLanguage.HINDI -> "डेवलपर से संपर्क और सहायता"
    }

    fun developerEmailAddress(): String = "georgeyoussef393@gmail.com"
    fun developerPhoneNumber(): String = "+20 1222563688"
    fun developerPhoneDialUri(): String = "tel:+201222563688"
    fun developerWhatsAppUri(): String = "https://wa.me/201222563688"
    fun playStoreUrl(): String = "https://play.google.com/store/apps/details?id=${com.example.BuildConfig.APPLICATION_ID}"

    fun callPhoneButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "اتصال هاتفياً"
        AppLanguage.COPTIC -> "Ϣⲁϫⲓ ϩⲓ ⲡⲓⲧⲏⲗⲉⲫⲱⲛⲟⲛ"
        else -> "Call Phone"
    }

    fun whatsAppButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "مراسلة عبر واتساب"
        AppLanguage.COPTIC -> "Ⲟⲩⲱⲣⲡ ϩⲓ ⲡⲓ-WhatsApp"
        else -> "WhatsApp"
    }

    fun sendEmailButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "مراسلة عبر البريد الإلكتروني"
        AppLanguage.COPTIC -> "Ⲟⲩⲱⲣⲡ ⲛ̀ⲟⲩⲉⲡⲓⲥⲧⲟⲗⲏ"
        AppLanguage.ENGLISH -> "Send Email Message"
        AppLanguage.FRENCH -> "Envoyer un e-mail"
        AppLanguage.SPANISH -> "Enviar correo electrónico"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "E-Mail senden"
        AppLanguage.ITALIAN -> "Invia una e-mail"
        AppLanguage.CHINESE -> "发送电子邮件"
        AppLanguage.JAPANESE -> "メールを送信"
        AppLanguage.KOREAN -> "이메일 보내기"
        AppLanguage.HINDI -> "ईमेल भेजें"
    }

    fun copyEmailButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "نسخ البريد الإلكتروني"
        AppLanguage.COPTIC -> "Ϣⲱⲡ ⲙ̀ⲡⲓⲉⲙⲁⲓⲗ"
        AppLanguage.ENGLISH -> "Copy Email"
        AppLanguage.FRENCH -> "Copier l'e-mail"
        AppLanguage.SPANISH -> "Copiar correo"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "E-Mail kopieren"
        AppLanguage.ITALIAN -> "Copia e-mail"
        AppLanguage.CHINESE -> "复制邮箱"
        AppLanguage.JAPANESE -> "メールアドレスをコピー"
        AppLanguage.KOREAN -> "이메일 복사"
        AppLanguage.HINDI -> "ईमेल कॉपी करें"
    }

    fun shareAppTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC -> "مشاركة التطبيق للبركة"
        AppLanguage.COPTIC -> "Ⲫⲱϣ ⲙ̀ⲡⲓⲉⲫⲁⲣⲙⲟⲅⲏ"
        AppLanguage.ENGLISH -> "Share App with Others"
        AppLanguage.FRENCH -> "Partager l'application"
        AppLanguage.SPANISH -> "Compartir aplicación"
        AppLanguage.GERMAN, AppLanguage.AUSTRIAN_GERMAN, AppLanguage.SWISS_GERMAN -> "App teilen"
        AppLanguage.ITALIAN -> "Condividi l'applicazione"
        AppLanguage.CHINESE -> "分享应用"
        AppLanguage.JAPANESE -> "アプリを共有"
        AppLanguage.KOREAN -> "앱 공유하기"
        AppLanguage.HINDI -> "ऐप साझा करें"
    }

    fun appReleaseDedication(lang: AppLanguage): String = when (lang) {
        AppLanguage.ARABIC, AppLanguage.SYRIAN_ARABIC, AppLanguage.SYRIAC ->
            "✝️ مهدى لكنيسة الله وشعبه المبارك، ليكون عوناً لكل مؤمن في حفظ صلوات السواعي والمزامير بانتظام وخشوع."
        AppLanguage.COPTIC ->
            "✝️ Ⲉⲧⲁⲩⲧⲏⲓϥ ⲉ̀ϯⲉⲕⲕⲗⲏⲥⲓⲁ ⲛ̀ⲧⲉ Ⲫϯ ⲛⲉⲙ ⲡⲉϥⲗⲁⲟⲥ ⲉⲑⲟⲩⲁⲃ."
        AppLanguage.ENGLISH ->
            "✝️ Dedicated to the Church of God and His faithful believers, to aid in keeping the canonical hours and Psalms with reverence and consistency."
        else ->
            "✝️ Dedicated to the faithful believers, to aid in prayer and keeping the canonical hours with reverence."
    }
}

