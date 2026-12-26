package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.data.model.BookPart
import com.example.data.model.BookmarkItem
import com.example.data.model.ReaderFontFamily
import com.example.data.model.ReaderLineSpacing
import com.example.data.model.ReadingHistoryEntry
import com.example.data.model.SeerahChapter
import com.example.data.preferences.BookPreferences
import com.example.data.repository.SearchMatch
import com.example.data.repository.SeerahBookRepository
import com.example.ui.theme.ReaderThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

sealed interface AppScreen {
    data object Home : AppScreen
    data class Reader(
        val chapterId: Int,
        val initialPageIndex: Int = 0,
        val navigationNonce: Long = 0L
    ) : AppScreen
}

data class ReaderUiState(
    val currentScreen: AppScreen = AppScreen.Home,
    val hasStartedReading: Boolean = false,
    val currentChapterId: Int = 1,
    val currentPageIndex: Int = 0,
    val lastReadTimestamp: Long = 0L,
    val visitedPages: Set<String> = emptySet(),
    val recentHistory: List<ReadingHistoryEntry> = emptyList(),
    val selectedPartFilter: BookPart? = null,
    val themeMode: ReaderThemeMode = ReaderThemeMode.LIGHT,
    val fontSizeSp: Float = 17f,
    val fontFamily: ReaderFontFamily = ReaderFontFamily.SERIF,
    val lineSpacing: ReaderLineSpacing = ReaderLineSpacing.COMFORTABLE,
    val showEnglish: Boolean = false,
    val bookmarks: List<BookmarkItem> = emptyList(),
    val searchQuery: String = "",
    val searchResults: List<SearchMatch> = emptyList(),
    val showSettingsDialog: Boolean = false,
    val showBookmarksSheet: Boolean = false,
    val showTocSheet: Boolean = false,
    val isImmersiveMode: Boolean = false,
    val toastMessage: String? = null
)

class BookViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = BookPreferences(application)
    private var navNonceCounter: Long = 0L

    private val _uiState = MutableStateFlow(
        ReaderUiState(
            hasStartedReading = prefs.hasStartedReading,
            currentChapterId = validateChapterId(prefs.lastChapterId),
            currentPageIndex = validatePageIndex(validateChapterId(prefs.lastChapterId), prefs.lastPageIndex),
            lastReadTimestamp = prefs.lastReadTimestamp,
            visitedPages = prefs.visitedPages,
            recentHistory = prefs.getRecentHistory(),
            themeMode = prefs.themeMode,
            fontSizeSp = prefs.fontSizeSp,
            fontFamily = prefs.fontFamily,
            lineSpacing = prefs.lineSpacing,
            showEnglish = prefs.showEnglishToggle,
            bookmarks = prefs.getBookmarks()
        )
    )
    val uiState: StateFlow<ReaderUiState> = _uiState.asStateFlow()

    private fun validateChapterId(chapterId: Int): Int {
        return if (SeerahBookRepository.getChapter(chapterId) != null) chapterId else 1
    }

    private fun validatePageIndex(chapterId: Int, pageIndex: Int): Int {
        val chapter = SeerahBookRepository.getChapter(chapterId) ?: return 0
        return pageIndex.coerceIn(0, (chapter.pages.size - 1).coerceAtLeast(0))
    }

    private fun recordProgress(chapterId: Int, pageIndex: Int): Triple<Set<String>, List<ReadingHistoryEntry>, Long> {
        val now = System.currentTimeMillis()
        val chapter = SeerahBookRepository.getChapter(chapterId)
        val safePageIdx = if (chapter != null) pageIndex.coerceIn(0, (chapter.pages.size - 1).coerceAtLeast(0)) else 0
        val page = chapter?.pages?.getOrNull(safePageIdx)

        prefs.hasStartedReading = true
        prefs.lastChapterId = chapterId
        prefs.lastPageIndex = safePageIdx
        prefs.lastReadTimestamp = now

        val updatedVisited = _uiState.value.visitedPages.toMutableSet()
        if (page != null) {
            updatedVisited.add(SeerahBookRepository.pageKey(chapterId, page.pageNumber))
        }
        prefs.visitedPages = updatedVisited

        val updatedHistory = _uiState.value.recentHistory.toMutableList()
        if (chapter != null && page != null) {
            updatedHistory.removeAll { it.chapterId == chapterId && it.pageIndex == safePageIdx }
            updatedHistory.add(
                0,
                ReadingHistoryEntry(
                    chapterId = chapterId,
                    pageIndex = safePageIdx,
                    chapterTitleUrdu = chapter.titleUrdu,
                    pageTitleUrdu = page.titleUrdu,
                    visitedAtMillis = now
                )
            )
            while (updatedHistory.size > BookPreferences.MAX_HISTORY_ITEMS) {
                updatedHistory.removeAt(updatedHistory.lastIndex)
            }
            prefs.saveRecentHistory(updatedHistory)
        }

        return Triple(updatedVisited.toSet(), updatedHistory.toList(), now)
    }

    fun openReader(chapterId: Int, pageIndex: Int = 0) {
        val validChapterId = validateChapterId(chapterId)
        val validPageIdx = validatePageIndex(validChapterId, pageIndex)
        val (visited, history, timestamp) = recordProgress(validChapterId, validPageIdx)
        navNonceCounter++

        _uiState.update {
            it.copy(
                currentScreen = AppScreen.Reader(validChapterId, validPageIdx, navNonceCounter),
                hasStartedReading = true,
                currentChapterId = validChapterId,
                currentPageIndex = validPageIdx,
                lastReadTimestamp = timestamp,
                visitedPages = visited,
                recentHistory = history,
                showTocSheet = false,
                showBookmarksSheet = false,
                isImmersiveMode = false
            )
        }
    }

    fun resumeReading() {
        val chapterId = validateChapterId(prefs.lastChapterId)
        val pageIdx = validatePageIndex(chapterId, prefs.lastPageIndex)
        openReader(chapterId, pageIdx)
    }

    fun navigateToHome() {
        _uiState.update {
            it.copy(
                currentScreen = AppScreen.Home,
                isImmersiveMode = false
            )
        }
    }

    fun onPageChanged(chapterId: Int, pageIndex: Int) {
        val validChapterId = validateChapterId(chapterId)
        val validPageIdx = validatePageIndex(validChapterId, pageIndex)
        val (visited, history, timestamp) = recordProgress(validChapterId, validPageIdx)

        _uiState.update {
            it.copy(
                hasStartedReading = true,
                currentChapterId = validChapterId,
                currentPageIndex = validPageIdx,
                lastReadTimestamp = timestamp,
                visitedPages = visited,
                recentHistory = history
            )
        }
    }

    fun nextChapter() {
        val next = SeerahBookRepository.getNextChapter(_uiState.value.currentChapterId)
        if (next != null) {
            openReader(next.id, 0)
        }
    }

    fun previousChapter() {
        val prev = SeerahBookRepository.getPreviousChapter(_uiState.value.currentChapterId)
        if (prev != null) {
            val lastPageIdx = (prev.pages.size - 1).coerceAtLeast(0)
            openReader(prev.id, lastPageIdx)
        }
    }

    fun setPartFilter(part: BookPart?) {
        _uiState.update { state ->
            val updatedSearch = if (state.searchQuery.isNotBlank()) {
                SeerahBookRepository.search(state.searchQuery, part)
            } else {
                emptyList()
            }
            state.copy(
                selectedPartFilter = part,
                searchResults = updatedSearch
            )
        }
    }

    fun setThemeMode(mode: ReaderThemeMode) {
        prefs.themeMode = mode
        _uiState.update { it.copy(themeMode = mode) }
    }

    fun cycleThemeMode() {
        val next = when (_uiState.value.themeMode) {
            ReaderThemeMode.LIGHT -> ReaderThemeMode.SEPIA
            ReaderThemeMode.SEPIA -> ReaderThemeMode.NIGHT
            ReaderThemeMode.NIGHT -> ReaderThemeMode.LIGHT
        }
        setThemeMode(next)
    }

    fun setFontSize(size: Float) {
        val clamped = size.coerceIn(14f, 26f)
        prefs.fontSizeSp = clamped
        _uiState.update { it.copy(fontSizeSp = clamped) }
    }

    fun increaseFontSize() {
        setFontSize(_uiState.value.fontSizeSp + 1.5f)
    }

    fun decreaseFontSize() {
        setFontSize(_uiState.value.fontSizeSp - 1.5f)
    }

    fun setFontFamily(family: ReaderFontFamily) {
        prefs.fontFamily = family
        _uiState.update { it.copy(fontFamily = family) }
    }

    fun setLineSpacing(spacing: ReaderLineSpacing) {
        prefs.lineSpacing = spacing
        _uiState.update { it.copy(lineSpacing = spacing) }
    }

    fun toggleEnglish() {
        val newToggle = !_uiState.value.showEnglish
        prefs.showEnglishToggle = newToggle
        _uiState.update { it.copy(showEnglish = newToggle) }
    }

    fun toggleBookmark(chapter: SeerahChapter, pageIndex: Int) {
        val page = chapter.pages.getOrNull(pageIndex) ?: return
        val bookmarkId = SeerahBookRepository.pageKey(chapter.id, page.pageNumber)
        val currentBookmarks = _uiState.value.bookmarks.toMutableList()
        val existingIndex = currentBookmarks.indexOfFirst { it.id == bookmarkId }

        if (existingIndex >= 0) {
            currentBookmarks.removeAt(existingIndex)
            prefs.saveBookmarks(currentBookmarks)
            _uiState.update {
                it.copy(
                    bookmarks = currentBookmarks,
                    toastMessage = "Bookmark hata diya gaya"
                )
            }
        } else {
            val snippet = page.urduContent.replace('\n', ' ').take(120) + "…"
            val newBookmark = BookmarkItem(
                id = bookmarkId,
                chapterId = chapter.id,
                pageIndex = pageIndex,
                chapterTitleUrdu = chapter.titleUrdu,
                pageTitleUrdu = page.urduHeading,
                snippet = snippet,
                timestamp = System.currentTimeMillis()
            )
            currentBookmarks.add(0, newBookmark)
            prefs.saveBookmarks(currentBookmarks)
            _uiState.update {
                it.copy(
                    bookmarks = currentBookmarks,
                    toastMessage = "Bookmark mehfooz ho gaya!"
                )
            }
        }
    }

    fun isBookmarked(chapterId: Int, pageNumber: Int): Boolean {
        val bookmarkId = SeerahBookRepository.pageKey(chapterId, pageNumber)
        return _uiState.value.bookmarks.any { it.id == bookmarkId }
    }

    fun removeBookmark(id: String) {
        val updated = _uiState.value.bookmarks.filterNot { it.id == id }
        prefs.saveBookmarks(updated)
        _uiState.update {
            it.copy(
                bookmarks = updated,
                toastMessage = "Bookmark hata diya gaya"
            )
        }
    }

    fun updateSearchQuery(query: String) {
        val results = SeerahBookRepository.search(query, _uiState.value.selectedPartFilter)
        _uiState.update {
            it.copy(
                searchQuery = query,
                searchResults = results
            )
        }
    }

    fun clearSearch() {
        _uiState.update {
            it.copy(
                searchQuery = "",
                searchResults = emptyList()
            )
        }
    }

    fun setShowSettingsDialog(show: Boolean) {
        _uiState.update { it.copy(showSettingsDialog = show) }
    }

    fun setShowBookmarksSheet(show: Boolean) {
        _uiState.update { it.copy(showBookmarksSheet = show) }
    }

    fun setShowTocSheet(show: Boolean) {
        _uiState.update { it.copy(showTocSheet = show) }
    }

    fun toggleImmersiveMode() {
        _uiState.update { it.copy(isImmersiveMode = !it.isImmersiveMode) }
    }

    fun setImmersiveMode(immersive: Boolean) {
        _uiState.update { it.copy(isImmersiveMode = immersive) }
    }

    fun resetReadingProgress() {
        prefs.resetReadingProgress()
        _uiState.update {
            it.copy(
                hasStartedReading = false,
                currentChapterId = 1,
                currentPageIndex = 0,
                lastReadTimestamp = 0L,
                visitedPages = emptySet(),
                recentHistory = emptyList(),
                toastMessage = "Mutala'a ka record reset kar diya gaya"
            )
        }
    }

    fun clearToast() {
        _uiState.update { it.copy(toastMessage = null) }
    }
}
