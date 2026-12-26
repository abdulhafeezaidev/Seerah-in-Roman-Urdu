package com.example.data.repository

import com.example.data.model.BookPage
import com.example.data.model.BookPart
import com.example.data.model.SeerahChapter

data class SearchMatch(
    val chapter: SeerahChapter,
    val page: BookPage,
    val pageIndex: Int,
    val matchedSnippet: String
)

object SeerahBookRepository {
    val allParts: List<BookPart> = BookPart.entries

    val allChapters: List<SeerahChapter> by lazy {
        listOf(
            // Part 1: Pre-Islamic Arabia & Early Life
            SeerahPart1Chapters.chapter1,
            SeerahPart1Chapters.chapter2,
            SeerahPart1Chapters.chapter3,
            SeerahPart1Chapters.chapter4,
            // Part 2: The Makkan Era
            SeerahPart2EarlyMakki.chapter5,
            SeerahPart2EarlyMakki.chapter6,
            SeerahPart2EarlyMakki.chapter7,
            SeerahPart2LateMakki.chapter8,
            SeerahPart2LateMakki.chapter9,
            SeerahPart2LateMakki.chapter10,
            // Part 3: The Madinan State & Expeditions
            SeerahPart3EarlyMadani.chapter11,
            SeerahPart3EarlyMadani.chapter12,
            SeerahPart3EarlyMadani.chapter13,
            SeerahPart3EarlyMadani.chapter14,
            SeerahPart3LateMadani.chapter15,
            SeerahPart3LateMadani.chapter16,
            SeerahPart3LateMadani.chapter17,
            SeerahPart3LateMadani.chapter18,
            // Part 4: Triumph, Farewell & Noble Character
            SeerahPart4VictoryShamail.chapter19,
            SeerahPart4VictoryShamail.chapter20,
            SeerahPart4VictoryShamail.chapter21,
            SeerahPart4VictoryShamail.chapter22,
            SeerahPart4VictoryShamail.chapter23,
            SeerahPart4VictoryShamail.chapter24
        )
    }

    fun getChapter(id: Int): SeerahChapter? = allChapters.firstOrNull { it.id == id }

    fun getChaptersByPart(part: BookPart): List<SeerahChapter> =
        allChapters.filter { it.part == part }

    fun getNextChapter(currentId: Int): SeerahChapter? {
        val idx = allChapters.indexOfFirst { it.id == currentId }
        return if (idx >= 0 && idx < allChapters.lastIndex) allChapters[idx + 1] else null
    }

    fun getPreviousChapter(currentId: Int): SeerahChapter? {
        val idx = allChapters.indexOfFirst { it.id == currentId }
        return if (idx > 0) allChapters[idx - 1] else null
    }

    fun getTotalPagesCount(): Int = allChapters.sumOf { it.pages.size }

    fun pageKey(chapterId: Int, pageNumber: Int): String = "${chapterId}_${pageNumber}"

    fun getGlobalPageNumber(chapterId: Int, pageIndex: Int): Int {
        var count = 0
        for (chapter in allChapters) {
            if (chapter.id == chapterId) {
                val safeIdx = pageIndex.coerceIn(0, (chapter.pages.size - 1).coerceAtLeast(0))
                return count + safeIdx + 1
            }
            count += chapter.pages.size
        }
        return 1
    }

    fun getChapterProgress(chapterId: Int, visitedPages: Set<String>): Float {
        val chapter = getChapter(chapterId) ?: return 0f
        if (chapter.pages.isEmpty()) return 0f
        val readCount = chapter.pages.count { page ->
            pageKey(chapter.id, page.pageNumber) in visitedPages
        }
        return readCount.toFloat() / chapter.pages.size.toFloat()
    }

    fun getChapterReadCount(chapterId: Int, visitedPages: Set<String>): Int {
        val chapter = getChapter(chapterId) ?: return 0
        return chapter.pages.count { page ->
            pageKey(chapter.id, page.pageNumber) in visitedPages
        }
    }

    fun isChapterCompleted(chapterId: Int, visitedPages: Set<String>): Boolean {
        val chapter = getChapter(chapterId) ?: return false
        if (chapter.pages.isEmpty()) return false
        return chapter.pages.all { page ->
            pageKey(chapter.id, page.pageNumber) in visitedPages
        }
    }

    fun getOverallReadCount(visitedPages: Set<String>): Int {
        var read = 0
        for (chapter in allChapters) {
            for (page in chapter.pages) {
                if (pageKey(chapter.id, page.pageNumber) in visitedPages) {
                    read++
                }
            }
        }
        return read
    }

    fun getOverallProgress(visitedPages: Set<String>): Float {
        val total = getTotalPagesCount()
        if (total == 0) return 0f
        return getOverallReadCount(visitedPages).toFloat() / total.toFloat()
    }

    fun search(query: String, partFilter: BookPart? = null): List<SearchMatch> {
        val cleanQuery = query.trim().lowercase()
        if (cleanQuery.isBlank()) return emptyList()

        val sourceChapters = if (partFilter != null) getChaptersByPart(partFilter) else allChapters
        val results = mutableListOf<SearchMatch>()
        for (chapter in sourceChapters) {
            val chapterMatchesTitle = chapter.titleUrdu.lowercase().contains(cleanQuery) ||
                chapter.titleEnglish.lowercase().contains(cleanQuery) ||
                chapter.summaryUrdu.lowercase().contains(cleanQuery)

            chapter.pages.forEachIndexed { pageIndex, page ->
                val headingMatches = page.titleUrdu.lowercase().contains(cleanQuery) ||
                    page.titleEnglish.lowercase().contains(cleanQuery)
                val urduMatches = page.contentUrdu.lowercase().contains(cleanQuery)
                val englishMatches = page.contentEnglish.lowercase().contains(cleanQuery)
                val takeawayMatches = page.reflectionUrdu.lowercase().contains(cleanQuery)
                val quoteMatches = page.arabicQuotes.any {
                    it.romanUrduTranslation.lowercase().contains(cleanQuery) ||
                        it.englishTranslation.lowercase().contains(cleanQuery) ||
                        it.transliteration.lowercase().contains(cleanQuery) ||
                        it.reference.lowercase().contains(cleanQuery) ||
                        it.arabicText.contains(query.trim())
                }

                if (chapterMatchesTitle || headingMatches || urduMatches || englishMatches || takeawayMatches || quoteMatches) {
                    val snippet = when {
                        urduMatches -> extractSnippet(page.contentUrdu, cleanQuery)
                        headingMatches -> page.titleUrdu
                        englishMatches -> extractSnippet(page.contentEnglish, cleanQuery)
                        takeawayMatches -> extractSnippet(page.reflectionUrdu, cleanQuery)
                        quoteMatches -> {
                            val matchingQuote = page.arabicQuotes.firstOrNull {
                                it.romanUrduTranslation.lowercase().contains(cleanQuery) ||
                                    it.englishTranslation.lowercase().contains(cleanQuery) ||
                                    it.transliteration.lowercase().contains(cleanQuery) ||
                                    it.reference.lowercase().contains(cleanQuery) ||
                                    it.arabicText.contains(query.trim())
                            }
                            matchingQuote?.let {
                                if (it.reference.lowercase().contains(cleanQuery)) {
                                    "${it.reference}: ${it.romanUrduTranslation}"
                                } else {
                                    it.romanUrduTranslation
                                }
                            } ?: page.titleUrdu
                        }
                        else -> page.titleUrdu
                    }
                    results.add(
                        SearchMatch(
                            chapter = chapter,
                            page = page,
                            pageIndex = pageIndex,
                            matchedSnippet = snippet
                        )
                    )
                }
            }
        }
        return results
    }

    private fun extractSnippet(source: String, lowerQuery: String): String {
        val idx = source.lowercase().indexOf(lowerQuery)
        if (idx < 0) return source.take(120)
        val start = maxOf(0, idx - 36)
        val end = minOf(source.length, idx + lowerQuery.length + 72)
        val prefix = if (start > 0) "…" else ""
        val suffix = if (end < source.length) "…" else ""
        return prefix + source.substring(start, end).replace('\n', ' ').trim() + suffix
    }
}
