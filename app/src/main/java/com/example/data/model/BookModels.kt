package com.example.data.model

import androidx.annotation.DrawableRes
import com.example.R

enum class BookPart(
    val id: Int,
    val labelShort: String,
    val titleUrdu: String,
    val titleEnglish: String,
    val periodLabel: String,
    @param:DrawableRes val artworkRes: Int
) {
    PRE_ISLAM(
        id = 1,
        labelShort = "Hissa 1",
        titleUrdu = "Qabl-az-Nabuwwat Aur Arab",
        titleEnglish = "Pre-Islamic Arabia & Early Life",
        periodLabel = "571–610 Esvi",
        artworkRes = R.drawable.era_pre_islam_makkah
    ),
    MAKKI_DAUR(
        id = 2,
        labelShort = "Hissa 2",
        titleUrdu = "Makki Daur-e-Nubuwwat",
        titleEnglish = "The Makkan Era of Prophethood",
        periodLabel = "1–13 Nabawi",
        artworkRes = R.drawable.era_makki_dawah
    ),
    MADANI_DAUR(
        id = 3,
        labelShort = "Hissa 3",
        titleUrdu = "Madani Daur Aur Ghazwaat",
        titleEnglish = "The Madinan State & Expeditions",
        periodLabel = "1–8 Hijri",
        artworkRes = R.drawable.era_madani_state
    ),
    VICTORY_SHAMAIL(
        id = 4,
        labelShort = "Hissa 4",
        titleUrdu = "Fath-e-Mubeen Aur Shamail ﷺ",
        titleEnglish = "Triumph, Farewell & Noble Character",
        periodLabel = "8–11 Hijri",
        artworkRes = R.drawable.era_victory_shamail
    )
}

data class ArabicQuote(
    val arabicText: String,
    val romanUrduTranslation: String,
    val englishTranslation: String,
    val reference: String = "",
    val transliteration: String = ""
) {
    val arabic: String get() = arabicText
    val romanUrdu: String get() = romanUrduTranslation
}

data class BookPage(
    val pageNumber: Int,
    val titleUrdu: String,
    val titleEnglish: String,
    val contentUrdu: String,
    val contentEnglish: String,
    val arabicQuotes: List<ArabicQuote> = emptyList(),
    val reflectionUrdu: String = ""
) {
    val urduHeading: String get() = titleUrdu
    val urduContent: String get() = contentUrdu
    val englishContent: String get() = contentEnglish
    val keyTakeaway: String get() = reflectionUrdu
    val estimatedReadMinutes: Int
        get() = (contentUrdu.trim().split(Regex("\\s+")).size / 140).coerceAtLeast(1)
}

data class SeerahChapter(
    val id: Int,
    val part: BookPart,
    val titleUrdu: String,
    val titleEnglish: String,
    val era: String,
    val hijriPeriod: String,
    val summaryUrdu: String,
    val pages: List<BookPage>
) {
    val pageCount: Int get() = pages.size
    val estimatedReadMinutes: Int get() = pages.sumOf { it.estimatedReadMinutes }
}

data class BookmarkItem(
    val id: String,
    val chapterId: Int,
    val pageIndex: Int,
    val chapterTitleUrdu: String,
    val pageTitleUrdu: String,
    val snippet: String,
    val timestamp: Long = System.currentTimeMillis()
) {
    val pageNumber: Int get() = pageIndex + 1
    val pageHeading: String get() = pageTitleUrdu
}

data class ReadingHistoryEntry(
    val chapterId: Int,
    val pageIndex: Int,
    val chapterTitleUrdu: String,
    val pageTitleUrdu: String,
    val visitedAtMillis: Long
) {
    val pageNumber: Int get() = pageIndex + 1
}

enum class ReaderFontFamily(val label: String) {
    SERIF("Book Serif"),
    SANS("Modern Sans")
}

enum class ReaderLineSpacing(val multiplier: Float, val label: String) {
    COMPACT(1.48f, "Compact"),
    COMFORTABLE(1.70f, "Normal"),
    RELAXED(1.92f, "Khula")
}
