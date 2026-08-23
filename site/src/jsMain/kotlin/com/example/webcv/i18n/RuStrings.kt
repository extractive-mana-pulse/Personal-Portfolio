package com.example.webcv.i18n

object RuStrings : Strings {

    /** Russian needs three plural forms; pick by the standard 1 / 2–4 / 5+ rule. */
    private fun plural(count: Int, one: String, few: String, many: String): String {
        val mod100 = count % 100
        if (mod100 in 11..14) return many
        return when (count % 10) {
            1 -> one
            2, 3, 4 -> few
            else -> many
        }
    }

    override val brandFull = "Мухаммадамин Салохиддинов"
    override val brandShort = "Салохиддинов"
    override val brandMark = "МС"

    override val navHome = "Главная"
    override val navWork = "Проекты"
    override val navResume = "Резюме"
    override val navWriting = "Статьи"
    override val navContact = "Контакты"
    override val hireMe = "Нанять меня"
    override val openMenu = "Открыть меню"
    override val closeMenu = "Закрыть меню"
    override val languageLabel = "Язык"

    override fun copyright(year: Int) = "© $year Мухаммадамин Салохиддинов"
    override val linkEmail = "Почта"

    override val homeKicker = "Android-инженер · Kotlin Multiplatform"
    override val homeKickerShort = "Android-инженер · KMP"
    override val homeLede =
        "Пять лет разрабатываю Android в продакшене. Работаю на Kotlin и Compose — выпускаю приложения, " +
            "ревьюю код в многомодульных продуктах и публикую компоненты, которых мне самому не хватало."
    override val homeViewWork = "Смотреть проекты"
    override val homeViewResume = "Открыть резюме"
    override val statExperience = "Опыт"
    override val statExperienceValue = "5+ лет"
    override val statStack = "Стек"
    override val statStackValue = "Kotlin · Compose"
    override val statBasedIn = "Город"
    override val statBasedInValue = "Ташкент, UZ"
    override val statBasedInValueShort = "Ташкент"
    override val statStatus = "Статус"
    override val statStatusValue = "Открыт к работе"
    override val bulletBuilding = "Сейчас работаю над технически сложными проектами на Kotlin и Compose."
    override val bulletCollaborate = "Открыт к сотрудничеству с другими разработчиками над осмысленными задачами."
    override val bulletQuestionsPrefix = "Есть вопросы? "
    override val bulletQuestionsLink = "напишите мне через форму обратной связи"
    override val selectedWork = "Избранные работы"
    override fun allProjects(count: Int) =
        "Все $count ${plural(count, "проект", "проекта", "проектов")}"
    override val allProjectsShort = "Все работы"

    override fun workKicker(count: Int) =
        "$count ${plural(count, "проект", "проекта", "проектов")} · 2024 — 2026"
    override val workTitle = "Избранные работы"
    override val workLede =
        "Выпущенные приложения, опубликованные библиотеки и один мультиплатформенный эксперимент. " +
            "У каждой записи есть ссылка на исходники."
    override val filterAll = "Все"
    override val filterApps = "Приложения"
    override val filterLibraries = "Библиотеки"
    override val filterLibrariesShort = "Библ."
    override val filterMultiplatform = "Мультиплатформа"
    override val filterMultiplatformShort = "KMP"
    override val workEmpty = "В этой категории пока пусто."

    override val projectSource = "Исходники"
    override val projectLiveBuild = "Живая сборка"
    override val projectWhatItIs = "О проекте"
    override val projectNotes = "Заметки"
    override val projectSpecification = "Спецификация"
    override val specType = "Тип"
    override val specTargets = "Платформы"
    override val specLanguage = "Язык"
    override val specUi = "UI"
    override val specNetwork = "Сеть"
    override val specStorage = "Хранилище"
    override val specYear = "Год"
    override val specStatus = "Статус"
    override val statusActive = "Активен"
    override val previous = "Предыдущий"
    override val next = "Следующий"
    override val linkRepository = "Репозиторий"
    override val linkGist = "Gist"

    override val resumeUpdated = "Обновлено в августе 2026"
    override val resumeTitle = "Резюме"
    override val resumeDownloadPdf = "Скачать PDF"
    override val resumeExperience = "Опыт работы"
    override val resumeEducation = "Образование"
    override val resumeToolset = "Инструменты"
    override val resumeLanguages = "Языки"
    override val resumeLanguageUzbek = "Узбекский — родной"
    override val resumeLanguageRussian = "Русский — свободно"
    override val resumeLanguageEnglish = "Английский — профессиональный"
    override val periodPresent = "настоящее время"
    override val periodOneMonth = "1 месяц"

    override val writingKicker = "Публикуется на Medium"
    override val writingTitle = "Статьи"
    override val writingLede =
        "Заметки о Compose, мультиплатформенной архитектуре и о тех частях Android, у которых нет " +
            "аккуратного ответа."
    override val writingFollow = "Читать на Medium"
    override val writingOlder = "Более ранние статьи"
    override fun minuteRead(minutes: Int) = "$minutes мин чтения"
    override fun month(index: Int) = listOf(
        "янв", "фев", "мар", "апр", "май", "июн", "июл", "авг", "сен", "окт", "ноя", "дек"
    )[index - 1]

    override val contactKicker = "Обычно отвечаю в течение двух дней"
    override val contactTitle = "Связаться"
    override val contactLede =
        "Контракт, работа на полную ставку или вопрос по одной из библиотек — пишите по любому поводу."
    override val fieldName = "Имя и фамилия"
    override val fieldNamePlaceholder = "Ваше имя"
    override val fieldEmail = "Электронная почта"
    override val fieldEmailPlaceholder = "you@company.com"
    override val fieldMessage = "Сообщение"
    override val fieldMessagePlaceholder = "Что вы разрабатываете?"
    override val contactSend = "Отправить"
    override val contactMailNote = "Откроется ваш почтовый клиент — ничего не сохраняется."
    override val contactInvalidEmail = "Введите корректный адрес электронной почты"
    override val contactLabelEmail = "Почта"
    override val contactLabelLocation = "Местоположение"
    override val contactLabelAvailability = "Доступность"
    override val contactLocationValue = "Ташкент, Узбекистан · GMT+5"
    override val availFullTime = "Полная занятость"
    override val availContract = "Контракт, удалённо"
    override val availRelocation = "Релокация — по обстоятельствам"

    override val notFoundKicker = "Ошибка 404"
    override val notFoundTitle = "По этому адресу ничего нет"
    override val notFoundBody =
        "Страница переехала или ссылка была неверной с самого начала. Работы никуда не делись."
    override val notFoundBackToWork = "К проектам"
    override val notFoundHome = "На главную"

    override val tagLibrary = "Библиотека"
    override val tagDesktop = "Десктоп"

    override val kickerMultiplatform = "Kotlin Multiplatform"
    override val kickerComposeLibrary = "Библиотека Compose"
    override val kickerUiComponent = "UI-компонент"
    override val kickerAndroidApp = "Android-приложение"

    override val bookAppSummary =
        "Поиск книг на одном наборе исходников Kotlin для Android, iOS и десктопа."
    override val bookAppAboutOne =
        "Приложение для поиска книг, написанное чтобы проверить, как далеко можно зайти на одном наборе " +
            "исходников Kotlin. Android, iOS и десктоп разделяют доменный слой, сеть, кэширование и " +
            "view-модели — различается только точка сборки под каждую платформу."
    override val bookAppAboutTwo =
        "Архитектура повторяет то, что я использую в продакшене: функциональные модули поверх общего ядра, " +
            "репозитории между удалённым и локальным источником и слой представления на неизменяемом состоянии."
    override val bookAppNotes = listOf(
        "Клиент Ktor общий для всех трёх платформ, с отдельным движком под каждую.",
        "Room для локального кэша; одинаковый интерфейс DAO везде.",
        "Compose Multiplatform для общего UI, нативные точки входа под платформу."
    )

    override val richTextSummary =
        "Редактирование форматированного текста в Compose: стили, инлайн-разметка, сериализуемая модель документа."
    override val richTextAboutOne =
        "Редактор форматированного текста для Jetpack Compose. Написан потому, что альтернативы либо " +
            "оборачивают WebView, либо отказываются от инлайн-стилей. Жирный, курсив, подчёркивание, списки и " +
            "заголовки работают с моделью документа, а не со строкой с аннотациями."
    override val richTextAboutTwo =
        "Модель документа корректно сериализуется, поэтому состояние редактора переживает смерть процесса и " +
            "проходит через бэкенд без потери форматирования."
    override val richTextNotes = listOf(
        "Неизменяемая модель документа — каждая правка порождает новое дерево.",
        "Состояние выделения и форматирования вынесено из композабла.",
        "Ни WebView, ни платформенного текстового поля — только Compose."
    )

    override val chatThreadSummary =
        "Вложенные ответы с анимированной вертикальной линией дерева, которая сворачивается на месте."
    override val chatThreadAboutOne =
        "Сворачиваемая ветка чата: ответы вкладываются под родителя, а вертикальная линия-соединитель " +
            "анимируется вместе с поддеревом, а не просто исчезает."
    override val chatThreadAboutTwo =
        "Наивная рекурсия измеряет дерево дважды и ломается уже на четвёртом уровне вложенности. Здесь дерево " +
            "разворачивается в список с метаданными о глубине, поэтому ленивый список остаётся дешёвым на " +
            "любой вложенности."
    override val chatThreadNotes = listOf(
        "Дерево развёрнуто в ленивый список с глубиной у каждого элемента.",
        "Линия-соединитель рисуется за один проход Canvas.",
        "Сворачивание анимирует высоту и прозрачность вместе, без двойного измерения."
    )

    override val qrCraftSummary = "Сканирует и генерирует QR-коды с настройкой внешнего вида результата."
    override val qrCraftAboutOne =
        "Утилита для QR-кодов, закрывающая обе половины задачи: сканер камеры, который читает коды при плохом " +
            "освещении, и генератор с контролем цвета, формы и уровня коррекции ошибок."
    override val qrCraftAboutTwo =
        "Собрано как многомодульное приложение, поэтому сканер, генератор и хранилище истории тестируются " +
            "независимо друг от друга."
    override val qrCraftNotes = listOf(
        "Превью CameraX с конвейером анализа, настроенным под слабое освещение.",
        "Внешний вид генерируемых кодов задаётся небольшой декларативной спецификацией.",
        "История сканирований хранится локально в Room."
    )

    override val noteMarkSummary = "Заметки в Markdown с живым отображением форматирования."
    override val noteMarkAboutOne =
        "Приложение для заметок, где исходный Markdown и отрисованный результат — это один и тот же экран. " +
            "Вы набираете разметку, и она становится форматированием прямо под курсором."
    override val noteMarkAboutTwo =
        "Заметки синхронизируются через небольшой бэкенд и остаются доступными офлайн; локальное хранилище — " +
            "источник истины, из которого читает интерфейс."
    override val noteMarkNotes = listOf(
        "Offline-first: интерфейс наблюдает за локальным хранилищем.",
        "Markdown разбирается инкрементально по мере набора.",
        "При синхронизации конфликт разрешается в пользу более свежей правки."
    )

    override val lazyPizzaSummary = "Заказ от начала до конца — меню, корзина, оформление."
    override val lazyPizzaAboutOne =
        "Приложение для заказа еды, закрывающее весь путь: просмотр меню, настройка позиции, работа с корзиной " +
            "и оформление заказа без потери состояния при повороте экрана или смерти процесса."
    override val lazyPizzaAboutTwo =
        "Самое интересное — корзина: правила цены, опции позиции и количество разрешаются в одном месте, " +
            "поэтому итоговая сумма никогда не считается дважды по-разному."
    override val lazyPizzaNotes = listOf(
        "Состояние корзины переживает смерть процесса через SavedStateHandle.",
        "Цена считается одним калькулятором в доменном слое.",
        "Оформление заказа — многошаговый поток над одной общей view-моделью."
    )

    override val allInOneSummary = "Современный сборник Android-практик — одно приложение, много паттернов."
    override val allInOneAboutOne =
        "Учебное приложение, собравшее те паттерны Android, для которых полезно иметь рабочий пример: " +
            "навигация, пагинация, разрешения, фоновая работа и те части Compose, которые проще прочитать, " +
            "чем описать."
    override val allInOneAboutTwo =
        "Каждый раздел самодостаточен, поэтому это скорее справочник, из которого копируют, чем монолит, " +
            "который читают сверху вниз."
    override val allInOneNotes = listOf(
        "Каждый пример — изолированный функциональный модуль.",
        "Написано под актуальные API, а не под версию трёхлетней давности.",
        "Заодно служит песочницей для всего, что я хочу попробовать до продакшена."
    )

    override val specMultiplatformApp = "Мультиплатформенное приложение"
    override val specAndroidApp = "Android-приложение"
    override val specComposeLibrary = "Библиотека Compose"
    override val specUiComponent = "UI-компонент"
    override val specTargetsAndroidOnly = "Android"
    override val specTargetsAll = "Android, iOS, десктоп"

    override val jobMasterbekTitle = "Android-разработчик — Masterbek LLC"
    override val jobMasterbekBody =
        "Развиваю и поддерживаю ключевые проекты компании — нахожу узкие места и переписываю существующий код, " +
            "получая прирост производительности до 60%. Создал присутствие компании в LinkedIn и продолжаю его вести."
    override val jobTtpuTitle = "Ментор по мобильной разработке — TTPU"
    override val jobTtpuBody =
        "Преподаю мобильную разработку студентам направления программной инженерии, опираясь на индустриальную " +
            "практику, а не на учебный план. Организовал для группы частичный бесплатный доступ к платным " +
            "профессиональным материалам PL Coding."
    override val jobLongHornTitle = "Android-разработчик — LongHorn Logistics"
    override val jobLongHornBody =
        "Нанят как нативный Android-разработчик, затем занялся автоматизацией внутренних процессов и анализом " +
            "ПО, чтобы снизить количество ручных ошибок в операциях."
    override val jobUDevTitle = "Стажёр → Code Reviewer — U-Development Team"
    override val jobUDevBody =
        "Green Light ELD — многомодульное кроссплатформенное приложение в App Store и Google Play. Проводил " +
            "ревью по производительности, эффективности памяти и архитектурной согласованности."

    override val eduMscTitle = "Магистр телекоммуникационной инженерии и компьютерных наук"
    override val eduBscTitle = "Бакалавр программной инженерии"
    override val eduUniversity = "Туринский политехнический университет в Ташкенте"

    override val articleThreadsTitle = "Сворачиваемые ветки чата в Compose"
    override val articleThreadsBody =
        "Как нарисовать дерево ответов, которое анимируется без двойного измерения, и почему наивная " +
            "рекурсия ломается на четвёртом уровне вложенности."
    override val articleColdStartTitle = "Как сократить холодный старт на 60%"
    override val articleColdStartBody =
        "Разбор профилирования продакшен-приложения — что на самом деле показала трассировка и какие три " +
            "изменения дали большую часть выигрыша."
    override val articleSourceSetTitle = "Один набор исходников, три платформы"
    override val articleSourceSetBody =
        "Что действительно переиспользуется между Android, iOS и десктопом в приложении на Kotlin " +
            "Multiplatform — и где всё ещё приходится писать платформенный код."
}
