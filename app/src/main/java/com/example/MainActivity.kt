package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.dialogs.BookmarksBottomSheet
import com.example.ui.dialogs.SettingsDialog
import com.example.ui.dialogs.TableOfContentsSheet
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ReaderScreen
import com.example.ui.theme.ArRaheeqTheme
import com.example.ui.theme.ReaderThemeMode
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.BookViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: BookViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val snackbarHostState = remember { SnackbarHostState() }
            val view = LocalView.current

            // Sync system bar icon contrast with active reading theme
            LaunchedEffect(uiState.themeMode) {
                val controller = WindowCompat.getInsetsController(window, view)
                val useDarkIcons = uiState.themeMode != ReaderThemeMode.NIGHT
                controller.isAppearanceLightStatusBars = useDarkIcons
                controller.isAppearanceLightNavigationBars = useDarkIcons
            }

            LaunchedEffect(uiState.toastMessage) {
                uiState.toastMessage?.let { msg ->
                    snackbarHostState.showSnackbar(msg)
                    viewModel.clearToast()
                }
            }

            ArRaheeqTheme(themeMode = uiState.themeMode) {
                Scaffold(
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        when (val screen = uiState.currentScreen) {
                            is AppScreen.Home -> {
                                HomeScreen(
                                    uiState = uiState,
                                    onChapterClick = { chapterId ->
                                        viewModel.openReader(chapterId, 0)
                                    },
                                    onSectionClick = { chapterId, pageIndex ->
                                        viewModel.openReader(chapterId, pageIndex)
                                    },
                                    onResumeReading = {
                                        viewModel.resumeReading()
                                    },
                                    onSearchResultClick = { chapterId, pageIndex ->
                                        viewModel.openReader(chapterId, pageIndex)
                                    },
                                    onSearchQueryChange = { query ->
                                        viewModel.updateSearchQuery(query)
                                    },
                                    onClearSearch = {
                                        viewModel.clearSearch()
                                    },
                                    onSelectPartFilter = { part ->
                                        viewModel.setPartFilter(part)
                                    },
                                    onCycleTheme = {
                                        viewModel.cycleThemeMode()
                                    },
                                    onOpenToc = {
                                        viewModel.setShowTocSheet(true)
                                    },
                                    onOpenBookmarks = {
                                        viewModel.setShowBookmarksSheet(true)
                                    },
                                    onOpenSettings = {
                                        viewModel.setShowSettingsDialog(true)
                                    }
                                )
                            }

                            is AppScreen.Reader -> {
                                BackHandler {
                                    if (uiState.isImmersiveMode) {
                                        viewModel.setImmersiveMode(false)
                                    } else {
                                        viewModel.navigateToHome()
                                    }
                                }

                                ReaderScreen(
                                    chapterId = screen.chapterId,
                                    initialPageIndex = screen.initialPageIndex,
                                    navigationNonce = screen.navigationNonce,
                                    uiState = uiState,
                                    onBack = {
                                        viewModel.navigateToHome()
                                    },
                                    onPageChanged = { chapId, pageIdx ->
                                        viewModel.onPageChanged(chapId, pageIdx)
                                    },
                                    onNextChapter = {
                                        viewModel.nextChapter()
                                    },
                                    onPreviousChapter = {
                                        viewModel.previousChapter()
                                    },
                                    onToggleBookmark = { chap, pageIdx ->
                                        viewModel.toggleBookmark(chap, pageIdx)
                                    },
                                    onOpenToc = {
                                        viewModel.setShowTocSheet(true)
                                    },
                                    onOpenBookmarksSheet = {
                                        viewModel.setShowBookmarksSheet(true)
                                    },
                                    onToggleImmersiveMode = {
                                        viewModel.toggleImmersiveMode()
                                    },
                                    onIncreaseFontSize = {
                                        viewModel.increaseFontSize()
                                    },
                                    onDecreaseFontSize = {
                                        viewModel.decreaseFontSize()
                                    },
                                    onCycleTheme = {
                                        viewModel.cycleThemeMode()
                                    },
                                    onToggleEnglish = {
                                        viewModel.toggleEnglish()
                                    },
                                    onOpenSettings = {
                                        viewModel.setShowSettingsDialog(true)
                                    }
                                )
                            }
                        }

                        // Table of Contents Sheet (accessible from both Home & Reader)
                        if (uiState.showTocSheet) {
                            TableOfContentsSheet(
                                currentChapterId = uiState.currentChapterId,
                                currentPageIndex = uiState.currentPageIndex,
                                hasStartedReading = uiState.hasStartedReading,
                                visitedPages = uiState.visitedPages,
                                bookmarks = uiState.bookmarks,
                                onSelectPage = { chapterId, pageIndex ->
                                    viewModel.openReader(chapterId, pageIndex)
                                },
                                onDismiss = {
                                    viewModel.setShowTocSheet(false)
                                }
                            )
                        }

                        // Settings Dialog
                        if (uiState.showSettingsDialog) {
                            SettingsDialog(
                                themeMode = uiState.themeMode,
                                fontSizeSp = uiState.fontSizeSp,
                                fontFamily = uiState.fontFamily,
                                lineSpacing = uiState.lineSpacing,
                                showEnglish = uiState.showEnglish,
                                visitedPages = uiState.visitedPages,
                                onThemeSelect = { mode ->
                                    viewModel.setThemeMode(mode)
                                },
                                onFontSizeChange = { size ->
                                    viewModel.setFontSize(size)
                                },
                                onFontFamilySelect = { family ->
                                    viewModel.setFontFamily(family)
                                },
                                onLineSpacingSelect = { spacing ->
                                    viewModel.setLineSpacing(spacing)
                                },
                                onToggleEnglish = {
                                    viewModel.toggleEnglish()
                                },
                                onResetProgress = {
                                    viewModel.resetReadingProgress()
                                },
                                onDismiss = {
                                    viewModel.setShowSettingsDialog(false)
                                }
                            )
                        }

                        // Bookmarks & Recent History Bottom Sheet
                        if (uiState.showBookmarksSheet) {
                            BookmarksBottomSheet(
                                bookmarks = uiState.bookmarks,
                                recentHistory = uiState.recentHistory,
                                onSelectPage = { chapterId, pageIndex ->
                                    viewModel.openReader(chapterId, pageIndex)
                                },
                                onDeleteBookmark = { id ->
                                    viewModel.removeBookmark(id)
                                },
                                onDismiss = {
                                    viewModel.setShowBookmarksSheet(false)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
