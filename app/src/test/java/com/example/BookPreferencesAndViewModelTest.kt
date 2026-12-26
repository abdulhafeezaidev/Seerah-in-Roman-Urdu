package com.example

import android.app.Application
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.model.ReaderFontFamily
import com.example.data.model.ReaderLineSpacing
import com.example.data.repository.SeerahBookRepository
import com.example.ui.theme.ReaderThemeMode
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.BookViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class BookPreferencesAndViewModelTest {

    private lateinit var app: Application

    @Before
    fun setUp() {
        app = ApplicationProvider.getApplicationContext()
        app.getSharedPreferences("ar_raheeq_prefs", Context.MODE_PRIVATE)
            .edit()
            .clear()
            .commit()
    }

    @Test
    fun `first launch state defaults cleanly and opening page persists Last Seen and history`() {
        val vm = BookViewModel(app)
        val initial = vm.uiState.value
        assertFalse(initial.hasStartedReading)
        assertEquals(1, initial.currentChapterId)
        assertEquals(0, initial.currentPageIndex)
        assertEquals(0L, initial.lastReadTimestamp)
        assertTrue(initial.visitedPages.isEmpty())
        assertTrue(initial.recentHistory.isEmpty())

        vm.openReader(12, 1)
        val afterOpen = vm.uiState.value
        assertTrue(afterOpen.hasStartedReading)
        assertEquals(12, afterOpen.currentChapterId)
        assertEquals(1, afterOpen.currentPageIndex)
        assertTrue(afterOpen.lastReadTimestamp > 0L)
        assertTrue("12_2" in afterOpen.visitedPages)
        assertEquals(1, afterOpen.recentHistory.size)
        assertEquals(12, afterOpen.recentHistory.first().chapterId)
        assertEquals(1, afterOpen.recentHistory.first().pageIndex)
    }

    @Test
    fun `all preferences and reading progress survive ViewModel recreation`() {
        val vm1 = BookViewModel(app)
        vm1.openReader(18, 2)
        val ch18 = SeerahBookRepository.getChapter(18)!!
        vm1.toggleBookmark(ch18, 2)
        vm1.setThemeMode(ReaderThemeMode.NIGHT)
        vm1.setFontSize(21f)
        vm1.setFontFamily(ReaderFontFamily.SANS)
        vm1.setLineSpacing(ReaderLineSpacing.RELAXED)
        vm1.toggleEnglish()

        // Simulate full app restart with a fresh ViewModel instance
        val vm2 = BookViewModel(app)
        val restored = vm2.uiState.value
        assertTrue(restored.hasStartedReading)
        assertEquals(18, restored.currentChapterId)
        assertEquals(2, restored.currentPageIndex)
        assertTrue("18_3" in restored.visitedPages)
        assertEquals(1, restored.recentHistory.size)
        assertEquals(1, restored.bookmarks.size)
        assertEquals("18_3", restored.bookmarks.first().id)
        assertEquals(ReaderThemeMode.NIGHT, restored.themeMode)
        assertEquals(21f, restored.fontSizeSp, 0.01f)
        assertEquals(ReaderFontFamily.SANS, restored.fontFamily)
        assertEquals(ReaderLineSpacing.RELAXED, restored.lineSpacing)
        assertTrue(restored.showEnglish)
    }

    @Test
    fun `nextChapter and previousChapter obey book boundaries`() {
        val vm = BookViewModel(app)
        vm.openReader(1, 0)
        vm.previousChapter()
        assertEquals(1, vm.uiState.value.currentChapterId)
        assertEquals(0, vm.uiState.value.currentPageIndex)

        vm.nextChapter()
        assertEquals(2, vm.uiState.value.currentChapterId)
        assertEquals(0, vm.uiState.value.currentPageIndex)

        vm.previousChapter()
        assertEquals(1, vm.uiState.value.currentChapterId)
        assertEquals(SeerahBookRepository.getChapter(1)!!.pages.lastIndex, vm.uiState.value.currentPageIndex)

        vm.openReader(24, 0)
        vm.nextChapter()
        assertEquals(24, vm.uiState.value.currentChapterId)
    }

    @Test
    fun `navigationNonce increments on same-chapter jumps and resetReadingProgress preserves bookmarks`() {
        val vm = BookViewModel(app)
        vm.openReader(5, 0)
        val firstNonce = (vm.uiState.value.currentScreen as AppScreen.Reader).navigationNonce
        vm.openReader(5, 2)
        val secondNonce = (vm.uiState.value.currentScreen as AppScreen.Reader).navigationNonce
        assertTrue("navigationNonce should increment on jump", secondNonce > firstNonce)

        val ch5 = SeerahBookRepository.getChapter(5)!!
        vm.toggleBookmark(ch5, 2)
        assertTrue(vm.isBookmarked(5, 3))
        vm.setThemeMode(ReaderThemeMode.SEPIA)

        vm.resetReadingProgress()
        val afterReset = vm.uiState.value
        assertFalse(afterReset.hasStartedReading)
        assertEquals(1, afterReset.currentChapterId)
        assertEquals(0, afterReset.currentPageIndex)
        assertTrue(afterReset.visitedPages.isEmpty())
        assertTrue(afterReset.recentHistory.isEmpty())
        // Bookmarks and theme must stay preserved
        assertEquals(1, afterReset.bookmarks.size)
        assertEquals(ReaderThemeMode.SEPIA, afterReset.themeMode)

        vm.removeBookmark("5_3")
        assertTrue(vm.uiState.value.bookmarks.isEmpty())
    }
}
