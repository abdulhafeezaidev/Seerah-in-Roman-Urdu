package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], qualifiers = "w412dp-h915dp-xxhdpi")
class SeerahWorkflowUiTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun clearPrefs() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        context.getSharedPreferences("ar_raheeq_prefs", Context.MODE_PRIVATE)
            .edit()
            .clear()
            .commit()
    }

    @Test
    fun workflow1_homePartFilterExpandSubChaptersAndOpenSpecificPage() {
        composeRule.onNodeWithTag("home_screen_content")
            .performScrollToNode(hasTestTag("part_filter_3"))
        composeRule.onNodeWithTag("part_filter_3").performClick()

        composeRule.onNodeWithTag("home_screen_content")
            .performScrollToNode(hasTestTag("expand_chapter_12"))
        composeRule.onNodeWithTag("expand_chapter_12").performClick()

        composeRule.onNodeWithTag("home_screen_content")
            .performScrollToNode(hasTestTag("home_subpage_12_1"))
        composeRule.onNodeWithTag("home_subpage_12_1").performClick()

        composeRule.onNodeWithTag("reader_header_title").assertTextContains("Baab 12", substring = true)
        composeRule.onNodeWithTag("reader_header_subtitle").assertTextContains("Safa 2/3", substring = true)
        composeRule.onNodeWithTag("reader_page_heading")
            .assertTextContains("Maidan-e-Badr Mein Rasoolullah", substring = true)
    }

    @Test
    fun workflow2_readerPaginationAndCrossChapterTransitionAdvancesToChapter2Page1() {
        composeRule.onNodeWithTag("home_screen_content")
            .performScrollToNode(hasTestTag("chapter_card_1"))
        composeRule.onNodeWithTag("chapter_card_1").performClick()

        composeRule.onNodeWithTag("reader_header_title").assertTextContains("Baab 1", substring = true)
        composeRule.onNodeWithTag("reader_header_subtitle").assertTextContains("Safa 1/3", substring = true)

        // Advance through pages 1 -> 2 -> 3
        composeRule.onNodeWithTag("reader_next_page_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("reader_header_subtitle").assertTextContains("Safa 2/3", substring = true)

        composeRule.onNodeWithTag("reader_next_page_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("reader_header_subtitle").assertTextContains("Safa 3/3", substring = true)

        // Advance past last page of Baab 1 -> MUST land on Baab 2, Safa 1
        composeRule.onNodeWithTag("reader_next_page_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("reader_header_title").assertTextContains("Baab 2", substring = true)
        composeRule.onNodeWithTag("reader_header_subtitle").assertTextContains("Safa 1/3", substring = true)
        composeRule.onNodeWithTag("reader_page_heading")
            .assertTextContains("Khandan-e-Nabwi", substring = true)
    }

    @Test
    fun workflow3_tableOfContentsInsideReaderJumpsToMutahSection() {
        composeRule.onNodeWithTag("resume_reading_card").performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("reader_toc_button").performClick()
        composeRule.onNodeWithTag("toc_bottom_sheet").assertIsDisplayed()

        composeRule.onNodeWithTag("toc_filter_field").performTextInput("Mu'tah")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("toc_page_18_2").performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("reader_header_title").assertTextContains("Baab 18", substring = true)
        composeRule.onNodeWithTag("reader_header_subtitle").assertTextContains("Safa 3/4", substring = true)
        composeRule.onNodeWithTag("reader_page_heading")
            .assertTextContains("Mu'tah", substring = true)
    }

    @Test
    fun workflow4_bookmarksLastSeenAndHistoryRoundTrip() {
        // Open Chapter 18 via TOC
        composeRule.onNodeWithTag("home_toc_button").performClick()
        composeRule.onNodeWithTag("toc_filter_field").performTextInput("Mu'tah")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("toc_page_18_2").performClick()
        composeRule.waitForIdle()

        // Add bookmark & navigate back Home
        composeRule.onNodeWithTag("reader_bookmark_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("reader_back_button").performClick()
        composeRule.waitForIdle()

        // Verify Last Seen card reflects Chapter 18, Safa 3/4
        composeRule.onNodeWithTag("resume_reading_card")
            .assertIsDisplayed()
            .assertTextContains("Baab 18", substring = true)
            .assertTextContains("Safa 3/4", substring = true)

        // Open bookmarks sheet, verify saved bookmark, jump back into Reader
        composeRule.onNodeWithTag("home_bookmarks_button").performClick()
        composeRule.onNodeWithTag("bookmarks_bottom_sheet").assertIsDisplayed()
        composeRule.onNode(
            hasText("Ghazwa-e-Mu'tah: Teen Hazaar", substring = true) and
                hasAnyAncestor(hasTestTag("bookmarks_bottom_sheet"))
        ).performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("reader_header_title").assertTextContains("Baab 18", substring = true)
        composeRule.onNodeWithTag("reader_header_subtitle").assertTextContains("Safa 3/4", substring = true)

        // Open bookmarks sheet inside Reader, check History tab, then delete bookmark
        composeRule.onNodeWithTag("reader_bookmarks_list_button").performClick()
        composeRule.onNodeWithTag("bookmarks_tab_history").performClick()
        composeRule.waitForIdle()
        composeRule.onNode(
            hasText("Ghazwa-e-Mu'tah: Teen Hazaar", substring = true) and
                hasAnyAncestor(hasTestTag("bookmarks_bottom_sheet"))
        ).assertIsDisplayed()

        composeRule.onNodeWithTag("bookmarks_tab_saved").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("delete_bookmark_18_3").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Abhi koi bookmark mehfooz nahi").assertIsDisplayed()
    }

    @Test
    fun workflow5_searchNavigatesDirectlyToMatchingMutahPage() {
        composeRule.onNodeWithTag("home_screen_content")
            .performScrollToNode(hasTestTag("home_search_field"))
        composeRule.onNodeWithTag("home_search_field").performTextInput("Mu'tah")
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("home_screen_content")
            .performScrollToNode(hasTestTag("search_result_18_2"))
        composeRule.onNodeWithTag("search_result_18_2").performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("reader_header_title").assertTextContains("Baab 18", substring = true)
        composeRule.onNodeWithTag("reader_header_subtitle").assertTextContains("Safa 3/4", substring = true)
    }

    @Test
    fun workflow6_settingsThemeFontFamilyAndEnglishToggleWork() {
        composeRule.onNodeWithTag("home_settings_button").performClick()
        composeRule.onNodeWithTag("settings_dialog").assertIsDisplayed()

        composeRule.onNodeWithTag("theme_option_night").performClick()
        composeRule.onNodeWithTag("font_family_sans").performClick()
        composeRule.onNodeWithTag("toggle_english_switch").performClick()
        composeRule.onNodeWithTag("done_settings_button").performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("resume_reading_card").performClick()
        composeRule.waitForIdle()

        // Verify English reference card renders inside Reader
        val enCards = composeRule.onAllNodesWithText("English Reference (The Sealed Nectar)", substring = true)
        assert(enCards.fetchSemanticsNodes().isNotEmpty()) {
            "Expected English reference card to be rendered after enabling English toggle in Settings"
        }
    }
}
