package com.example.webcv.i18n

/**
 * The three locales the site ships in. [code] is the BCP-47 tag written to
 * `<html lang>`; [label] is what the header switcher shows.
 */
enum class Language(val code: String, val label: String, val strings: Strings) {
    English("en", "EN", EnStrings),
    Russian("ru", "RU", RuStrings),
    Uzbek("uz", "UZ", UzStrings);

    companion object {
        val Default = English

        /** Matches a browser tag such as `ru-RU` or `uz-Latn-UZ` to a supported language. */
        fun fromTag(tag: String?): Language? {
            val prefix = tag?.substringBefore('-')?.lowercase() ?: return null
            return entries.firstOrNull { it.code == prefix }
        }
    }
}
