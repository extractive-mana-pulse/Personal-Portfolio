package com.example.webcv.i18n

object UzStrings : Strings {

    override val brandFull = "Muhammadamin Salohiddinov"
    override val brandShort = "Salohiddinov"

    override val navHome = "Bosh sahifa"
    override val navWork = "Loyihalar"
    override val navResume = "Rezyume"
    override val navWriting = "Maqolalar"
    override val navContact = "Aloqa"
    override val hireMe = "Ishga taklif qilish"
    override val openMenu = "Menyuni ochish"
    override val closeMenu = "Menyuni yopish"
    override val languageLabel = "Til"

    override fun copyright(year: Int) = "© $year Muhammadamin Salohiddinov"
    override val linkEmail = "Pochta"

    override val homeKicker = "Android muhandisi · Kotlin Multiplatform"
    override val homeKickerShort = "Android muhandisi · KMP"
    override val homeLede =
        "Besh yildan beri Android ilovalarini ishlab chiqaraman. Kotlin va Compose bilan ishlayman — ilovalar " +
            "chiqaraman, koʻp modulli mahsulotlarda kod koʻrigidan oʻtkazaman va oʻzimga kerak boʻlgan, ammo " +
            "topa olmagan komponentlarni chop etaman."
    override val homeViewWork = "Ishlarni koʻrish"
    override val homeViewResume = "Rezyumeni ochish"
    override val statExperience = "Tajriba"
    override val statExperienceValue = "5+ yil"
    override val statStack = "Texnologiyalar"
    override val statStackValue = "Kotlin · Compose"
    override val statBasedIn = "Joylashuv"
    override val statBasedInValue = "Toshkent, UZ"
    override val statBasedInValueShort = "Toshkent"
    override val statStatus = "Holat"
    override val statStatusValue = "Ishga tayyor"
    override val bulletBuilding = "Hozirda Kotlin va Compose'da texnik jihatdan murakkab loyihalar ustida ishlayapman."
    override val bulletCollaborate = "Boshqa dasturchilar bilan mazmunli loyihalarda hamkorlik qilishga ochiqman."
    override val bulletQuestionsPrefix = "Savollaringiz bormi? "
    override val bulletQuestionsLink = "aloqa formasi orqali yozing"
    override val selectedWork = "Tanlangan ishlar"
    override fun allProjects(count: Int) = "Barcha $count loyiha"
    override val allProjectsShort = "Barchasi"

    override fun workKicker(count: Int) = "$count ta loyiha · 2024 — 2026"
    override val workTitle = "Tanlangan ishlar"
    override val workLede =
        "Chiqarilgan ilovalar, chop etilgan kutubxonalar va bitta koʻpplatformali tajriba. Har bir yozuvda " +
            "manba kodiga havola bor."
    override val filterAll = "Barchasi"
    override val filterApps = "Ilovalar"
    override val filterLibraries = "Kutubxonalar"
    override val filterLibrariesShort = "Kutub."
    override val filterMultiplatform = "Koʻpplatformali"
    override val filterMultiplatformShort = "KMP"
    override val workEmpty = "Bu turkumda hozircha hech narsa yoʻq."

    override val projectSource = "Manba kodi"
    override val projectLiveBuild = "Jonli versiya"
    override val projectWhatItIs = "Loyiha haqida"
    override val projectNotes = "Izohlar"
    override val projectSpecification = "Texnik tavsif"
    override val specType = "Turi"
    override val specTargets = "Platformalar"
    override val specLanguage = "Til"
    override val specUi = "UI"
    override val specNetwork = "Tarmoq"
    override val specStorage = "Saqlash"
    override val specYear = "Yil"
    override val specStatus = "Holat"
    override val statusActive = "Faol"
    override val previous = "Oldingi"
    override val next = "Keyingi"
    override val linkRepository = "Repozitoriy"
    override val linkGist = "Gist"

    override val resumeUpdated = "2026-yil avgustda yangilangan"
    override val resumeTitle = "Rezyume"
    override val resumeDownloadPdf = "PDF yuklab olish"
    override val resumeExperience = "Ish tajribasi"
    override val resumeEducation = "Taʼlim"
    override val resumeToolset = "Vositalar"
    override val resumeLanguages = "Tillar"
    override val resumeLanguageUzbek = "Oʻzbek — ona tili"
    override val resumeLanguageRussian = "Rus — erkin"
    override val resumeLanguageEnglish = "Ingliz — professional daraja"
    override val periodPresent = "hozirgacha"
    override val periodOneMonth = "1 oy"

    override val writingKicker = "Medium'da chop etilgan"
    override val writingTitle = "Maqolalar"
    override val writingLede =
        "Compose, koʻpplatformali arxitektura va Android'ning aniq javobi yoʻq qismlari haqida qaydlar."
    override val writingFollow = "Medium'da kuzatish"
    override val writingOlder = "Eski maqolalar"
    override fun minuteRead(minutes: Int) = "$minutes daqiqa oʻqish"
    override fun month(index: Int) = listOf(
        "yan", "fev", "mar", "apr", "may", "iyn", "iyl", "avg", "sen", "okt", "noy", "dek"
    )[index - 1]

    override val contactKicker = "Odatda ikki kun ichida javob beraman"
    override val contactTitle = "Bogʻlanish"
    override val contactLede =
        "Shartnoma asosidagi ish, toʻliq stavka yoki kutubxonalardan biri boʻyicha savol — istalgani boʻladi."
    override val fieldName = "Ism va familiya"
    override val fieldNamePlaceholder = "Ismingiz"
    override val fieldEmail = "Elektron pochta"
    override val fieldEmailPlaceholder = "you@company.com"
    override val fieldMessage = "Xabar"
    override val fieldMessagePlaceholder = "Nima ustida ishlayapsiz?"
    override val contactSend = "Xabar yuborish"
    override val contactMailNote = "Pochta ilovangiz ochiladi — hech narsa saqlanmaydi."
    override val contactInvalidEmail = "Toʻgʻri elektron pochta manzilini kiriting"
    override val contactLabelEmail = "Pochta"
    override val contactLabelLocation = "Joylashuv"
    override val contactLabelAvailability = "Bandlik"
    override val contactLocationValue = "Toshkent, Oʻzbekiston · GMT+5"
    override val availFullTime = "Toʻliq stavka"
    override val availContract = "Shartnoma, masofadan"
    override val availRelocation = "Koʻchib oʻtish — holatga qarab"

    override val notFoundKicker = "404-xato"
    override val notFoundTitle = "Bu manzilda hech narsa yoʻq"
    override val notFoundBody =
        "Sahifa koʻchirilgan yoki havola boshidanoq notoʻgʻri boʻlgan. Ishlar esa oʻz joyida turibdi."
    override val notFoundBackToWork = "Loyihalarga"
    override val notFoundHome = "Bosh sahifa"

    override val tagLibrary = "Kutubxona"
    override val tagDesktop = "Desktop"

    override val kickerMultiplatform = "Kotlin Multiplatform"
    override val kickerComposeLibrary = "Compose kutubxonasi"
    override val kickerUiComponent = "UI komponent"
    override val kickerAndroidApp = "Android ilova"

    override val bookAppSummary =
        "Android, iOS va desktop uchun bitta Kotlin manba toʻplamidagi kitob qidiruvi."
    override val bookAppAboutOne =
        "Bitta Kotlin manba toʻplami qanchalik uzoqqa borishini sinash uchun yozilgan kitob qidiruv ilovasi. " +
            "Android, iOS va desktop domen qatlami, tarmoq, keshlash va view-modellarni birgalikda ishlatadi — " +
            "faqat yigʻish nuqtasi har bir platformada farq qiladi."
    override val bookAppAboutTwo =
        "Arxitektura men produksiyada ishlatadigan yondashuvni takrorlaydi: umumiy yadro ustidagi funksional " +
            "modullar, masofaviy va lokal manbani bogʻlovchi repozitoriylar va oʻzgarmas holatga qurilgan " +
            "taqdimot qatlami."
    override val bookAppNotes = listOf(
        "Ktor mijozi uchala platforma uchun umumiy, har biriga alohida dvigatel bilan.",
        "Lokal kesh uchun Room; hamma joyda bir xil DAO interfeysi.",
        "Umumiy UI uchun Compose Multiplatform, platformaga xos kirish nuqtalari bilan."
    )

    override val richTextSummary =
        "Compose uchun formatlangan matn tahriri: uslublar, ichki formatlash va seriyalanadigan hujjat modeli."
    override val richTextAboutOne =
        "Jetpack Compose uchun formatlangan matn muharriri. Yozilishiga sabab — mavjud yechimlar yo WebView'ni " +
            "oʻrab oladi, yo ichki uslublardan voz kechadi. Qalin, kursiv, tagchizgi, roʻyxatlar va sarlavhalar " +
            "annotatsiyalangan satr bilan emas, hujjat modeli bilan ishlaydi."
    override val richTextAboutTwo =
        "Hujjat modeli toza seriyalanadi, shuning uchun muharrir holati jarayon oʻlimidan omon qoladi va " +
            "formatlashni yoʻqotmasdan bekend orqali qaytib keladi."
    override val richTextNotes = listOf(
        "Oʻzgarmas hujjat modeli — har bir tahrir yangi daraxt hosil qiladi.",
        "Tanlash va formatlash holati composable'dan tashqariga chiqarilgan.",
        "WebView ham, platformaga xos matn maydoni ham yoʻq — faqat Compose."
    )

    override val chatThreadSummary =
        "Oʻz joyida yigʻiladigan animatsiyali vertikal daraxt chizigʻiga ega ichma-ich javoblar."
    override val chatThreadAboutOne =
        "Yigʻiladigan chat tarmogʻi: javoblar oʻz ota-xabari ostiga joylashadi, vertikal bogʻlovchi chiziq esa " +
            "shunchaki yoʻqolmasdan, quyi daraxt bilan birga animatsiyalanadi."
    override val chatThreadAboutTwo =
        "Oddiy rekursiya daraxtni ikki marta oʻlchaydi va toʻrtinchi darajadayoq buziladi. Bu yerda daraxt " +
            "chuqurlik maʼlumoti bilan roʻyxatga yoyiladi, shuning uchun lazy roʻyxat istalgan chuqurlikda " +
            "arzon qoladi."
    override val chatThreadNotes = listOf(
        "Daraxt har bir element chuqurligi bilan lazy roʻyxatga yoyilgan.",
        "Bogʻlovchi chiziq bitta Canvas oʻtishida chiziladi.",
        "Yigʻilish balandlik va shaffoflikni birga animatsiyalaydi, ikki marta oʻlchamasdan."
    )

    override val qrCraftSummary = "QR kodlarni skanerlaydi va natijaning koʻrinishini sozlab yaratadi."
    override val qrCraftAboutOne =
        "Vazifaning ikkala yarmini qoplaydigan QR vositasi: yorugʻlik yetishmasa ham kodlarni oʻqiydigan " +
            "kamera skaneri va rang, shakl hamda xatoni tuzatish darajasini boshqarish imkonini beruvchi generator."
    override val qrCraftAboutTwo =
        "Koʻp modulli ilova sifatida qurilgan, shuning uchun skaner, generator va tarix ombori alohida-alohida " +
            "sinovdan oʻtkaziladi."
    override val qrCraftNotes = listOf(
        "Kam yorugʻlikka moslangan tahlil quvuriga ega CameraX koʻrinishi.",
        "Yaratilgan kodlar kichik deklarativ tavsif orqali uslublanadi.",
        "Skanerlash tarixi Room yordamida lokal saqlanadi."
    )

    override val noteMarkSummary = "Formatlashni jonli koʻrsatadigan Markdown qaydlari."
    override val noteMarkAboutOne =
        "Markdown manbasi va tayyor koʻrinish bitta ekranda boʻlgan qaydlar ilovasi. Siz belgilarni yozasiz, " +
            "ular kursor ostidayoq formatlashga aylanadi."
    override val noteMarkAboutTwo =
        "Qaydlar kichik bekend orqali sinxronlanadi va oflaynda ham oʻqiladi; lokal ombor — interfeys oʻqiydigan " +
            "haqiqat manbasi."
    override val noteMarkNotes = listOf(
        "Avvalo oflayn: interfeys lokal omborni kuzatadi.",
        "Markdown yozayotgan paytda bosqichma-bosqich tahlil qilinadi.",
        "Sinxronlashda ziddiyat yangiroq tahrir foydasiga hal qilinadi."
    )

    override val lazyPizzaSummary = "Boshidan oxirigacha buyurtma — menyu, savat, toʻlov."
    override val lazyPizzaAboutOne =
        "Butun yoʻlni qamrab olgan ovqat buyurtma ilovasi: menyuni koʻrish, taomni sozlash, savat bilan ishlash " +
            "va ekran burilishi yoki jarayon oʻlimida holatni yoʻqotmasdan buyurtmani rasmiylashtirish."
    override val lazyPizzaAboutTwo =
        "Eng qizigʻi — savat: narx qoidalari, taom parametrlari va miqdor bitta joyda hisoblanadi, shuning " +
            "uchun yakuniy summa hech qachon ikki xil yoʻl bilan sanalmaydi."
    override val lazyPizzaNotes = listOf(
        "Savat holati SavedStateHandle orqali jarayon oʻlimidan omon qoladi.",
        "Narx domen qatlamidagi bitta kalkulyatorda hisoblanadi.",
        "Toʻlov — bitta umumiy view-model ustidagi koʻp bosqichli oqim."
    )

    override val allInOneSummary = "Zamonaviy Android toʻplami — bitta ilova, koʻplab yondashuvlar."
    override val allInOneAboutOne =
        "Ishlaydigan misolga ega boʻlishga arziydigan Android yondashuvlarini yigʻgan oʻquv ilovasi: " +
            "navigatsiya, sahifalash, ruxsatlar, fonda ishlash va Compose'ning tasvirlashdan koʻra oʻqish " +
            "osonroq boʻlgan qismlari."
    override val allInOneAboutTwo =
        "Har bir boʻlim mustaqil, shuning uchun bu boshdan oxirigacha oʻqiladigan monolit emas, balki nusxa " +
            "olinadigan maʼlumotnoma."
    override val allInOneNotes = listOf(
        "Har bir misol — alohida funksional modul.",
        "Uch yil oldingi emas, joriy API'lar asosida yozilgan.",
        "Ayni paytda produksiyaga chiqishidan oldin sinab koʻriladigan maydon vazifasini bajaradi."
    )

    override val specMultiplatformApp = "Koʻpplatformali ilova"
    override val specAndroidApp = "Android ilova"
    override val specComposeLibrary = "Compose kutubxonasi"
    override val specUiComponent = "UI komponent"
    override val specTargetsAndroidOnly = "Android"
    override val specTargetsAll = "Android, iOS, desktop"

    override val jobMasterbekTitle = "Android dasturchi — Masterbek LLC"
    override val jobMasterbekBody =
        "Kompaniyaning asosiy loyihalarini rivojlantiraman va qoʻllab-quvvatlayman — tor joylarni topib, mavjud " +
            "kodni qayta ishlab, 60% gacha unumdorlik oʻsishiga erishdim. Kompaniyaning LinkedIn sahifasini " +
            "yoʻlga qoʻydim va hozirgacha yuritaman."
    override val jobTtpuTitle = "Mobil dasturlash mentori — TTPU"
    override val jobTtpuBody =
        "Dasturiy injiniring talabalariga mobil dasturlashni oʻqitaman — oʻquv rejasiga emas, sanoat amaliyotiga " +
            "tayangan holda. Guruh uchun PL Coding'ning pullik professional materiallariga qisman bepul kirish " +
            "imkonini tashkil qildim."
    override val jobLongHornTitle = "Android dasturchi — LongHorn Logistics"
    override val jobLongHornBody =
        "Nativ Android dasturchisi sifatida ishga olindim, keyinchalik operatsiyalardagi qoʻl xatolarini " +
            "kamaytirish uchun ichki jarayonlarni avtomatlashtirish va dasturiy tahlil bilan shugʻullandim."
    override val jobUDevTitle = "Stajyor → Code Reviewer — U-Development Team"
    override val jobUDevBody =
        "Green Light ELD — App Store va Google Play'da mavjud koʻp modulli krossplatformali ilova. Unumdorlik, " +
            "xotira samaradorligi va arxitektura izchilligi boʻyicha kod koʻrigini oʻtkazdim."

    override val eduMscTitle = "Telekommunikatsiya muhandisligi va kompyuter fanlari magistri"
    override val eduBscTitle = "Dasturiy injiniring bakalavri"
    override val eduUniversity = "Toshkentdagi Turin politexnika universiteti"

    override val articleThreadsTitle = "Compose'da yigʻiladigan chat tarmoqlari"
    override val articleThreadsBody =
        "Ikki marta oʻlchamasdan animatsiyalanadigan javoblar daraxtini chizish va oddiy rekursiya nega " +
            "toʻrtinchi darajada buzilishi haqida."
    override val articleColdStartTitle = "Sovuq ishga tushishni 60% ga qisqartirish"
    override val articleColdStartBody =
        "Produksiyadagi ilovani profillash tahlili — trassirovka aslida nimani koʻrsatgani va qaysi uchta " +
            "oʻzgarish natijaning katta qismini bergani."
    override val articleSourceSetTitle = "Bitta manba toʻplami, uchta platforma"
    override val articleSourceSetBody =
        "Kotlin Multiplatform ilovasida Android, iOS va desktop oʻrtasida haqiqatan nima ulashiladi — va " +
            "qayerda hamon platformaga xos kod yozishga toʻgʻri keladi."
}
