package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.BookPart
import com.example.data.model.ReadingHistoryEntry
import com.example.data.model.SeerahChapter
import com.example.data.repository.SearchMatch
import com.example.data.repository.SeerahBookRepository
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.BookSerifFontFamily
import com.example.ui.theme.LocalArRaheeqColors
import com.example.ui.theme.ReaderThemeMode
import com.example.ui.viewmodel.ReaderUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

internal fun formatRelativeTime(timestampMillis: Long, nowMillis: Long = System.currentTimeMillis()): String {
    if (timestampMillis <= 0L) return ""
    val diff = (nowMillis - timestampMillis).coerceAtLeast(0L)
    val minute = 60_000L
    val hour = 3_600_000L
    val day = 86_400_000L
    return when {
        diff < minute -> "Abhi"
        diff < hour -> "${diff / minute} min pehle"
        diff < 6 * hour -> "${diff / hour} ghante pehle"
        diff < day -> "Aaj"
        diff < 2 * day -> "Kal"
        diff < 7 * day -> "${diff / day} din pehle"
        else -> SimpleDateFormat("d MMM", Locale.getDefault()).format(Date(timestampMillis))
    }
}

@Composable
internal fun ChapterStarBadge(
    label: String,
    isCompleted: Boolean = false,
    size: Dp = 46.dp,
    textColor: Color = MaterialTheme.colorScheme.primary
) {
    val colors = LocalArRaheeqColors.current
    Box(
        modifier = Modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_rub_el_hizb),
            contentDescription = null,
            modifier = Modifier.fillMaxSize()
        )
        if (isCompleted) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Mukammal",
                tint = colors.completedGreen,
                modifier = Modifier.size(size * 0.42f)
            )
        } else {
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = if (label.length > 2) 12.sp else 14.sp
                ),
                color = textColor
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    uiState: ReaderUiState,
    onChapterClick: (chapterId: Int) -> Unit,
    onSectionClick: (chapterId: Int, pageIndex: Int) -> Unit,
    onResumeReading: () -> Unit,
    onSearchResultClick: (chapterId: Int, pageIndex: Int) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onSelectPartFilter: (BookPart?) -> Unit,
    onCycleTheme: () -> Unit,
    onOpenToc: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val colors = LocalArRaheeqColors.current
    val lastReadChapter = SeerahBookRepository.getChapter(uiState.currentChapterId)
    val totalChapters = remember { SeerahBookRepository.allChapters.size }
    val totalPages = remember { SeerahBookRepository.getTotalPagesCount() }
    val overallReadCount = remember(uiState.visitedPages) {
        SeerahBookRepository.getOverallReadCount(uiState.visitedPages)
    }
    val overallProgress = remember(uiState.visitedPages) {
        SeerahBookRepository.getOverallProgress(uiState.visitedPages)
    }
    val expandedChapters = remember { mutableStateMapOf<Int, Boolean>() }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(colors.goldContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoStories,
                                contentDescription = null,
                                tint = colors.goldText,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Ar-Raheeq",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = BookSerifFontFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Seerat-un-Nabi ﷺ • Roman Urdu",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                },
                actions = {
                    IconButton(
                        onClick = onOpenToc,
                        modifier = Modifier.testTag("home_toc_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = "Fehrist-e-Mazameen"
                        )
                    }
                    IconButton(
                        onClick = onCycleTheme,
                        modifier = Modifier.testTag("home_theme_toggle_button")
                    ) {
                        val icon = when (uiState.themeMode) {
                            ReaderThemeMode.LIGHT -> Icons.Default.DarkMode
                            ReaderThemeMode.SEPIA -> Icons.Default.WbTwilight
                            ReaderThemeMode.NIGHT -> Icons.Default.LightMode
                        }
                        Icon(imageVector = icon, contentDescription = "Theme badlein")
                    }
                    IconButton(
                        onClick = onOpenBookmarks,
                        modifier = Modifier.testTag("home_bookmarks_button")
                    ) {
                        BadgedBox(badge = {
                            if (uiState.bookmarks.isNotEmpty()) {
                                Badge(
                                    containerColor = colors.goldAccent,
                                    contentColor = Color(0xFF1F1600)
                                ) {
                                    Text("${uiState.bookmarks.size}", fontSize = 10.sp)
                                }
                            }
                        }) {
                            Icon(
                                imageVector = if (uiState.bookmarks.isNotEmpty()) Icons.Default.Bookmark
                                else Icons.Outlined.BookmarkBorder,
                                contentDescription = "Bookmarks"
                            )
                        }
                    }
                    IconButton(
                        onClick = onOpenSettings,
                        modifier = Modifier.testTag("home_settings_button")
                    ) {
                        Icon(imageVector = Icons.Default.Tune, contentDescription = "Settings")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .testTag("home_screen_content"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero Book Cover Card with Overall Book Progress
            item(key = "hero_cover") {
                HeroBannerCard(
                    readCount = overallReadCount,
                    totalPages = totalPages,
                    overallProgress = overallProgress
                )
            }

            // Last Seen / Continue Reading Card
            if (lastReadChapter != null) {
                item(key = "resume_card") {
                    ResumeReadingCard(
                        chapter = lastReadChapter,
                        pageIndex = uiState.currentPageIndex,
                        hasStartedReading = uiState.hasStartedReading,
                        lastReadTimestamp = uiState.lastReadTimestamp,
                        visitedPages = uiState.visitedPages,
                        totalBookPages = totalPages,
                        onResume = onResumeReading
                    )
                }
            }

            // Recently Viewed Strip (when user has visited 2+ pages)
            if (uiState.recentHistory.size > 1 && uiState.searchQuery.isBlank()) {
                item(key = "recent_strip") {
                    RecentHistoryStrip(
                        entries = uiState.recentHistory,
                        onSelectEntry = onSectionClick
                    )
                }
            }

            // Search Bar
            item(key = "search_bar") {
                SearchBarComponent(
                    query = uiState.searchQuery,
                    onQueryChange = onSearchQueryChange,
                    onClear = onClearSearch
                )
            }

            // Part Filter Chips
            item(key = "part_filters") {
                PartFilterChipsRow(
                    selectedPart = uiState.selectedPartFilter,
                    totalChapters = totalChapters,
                    onSelectPart = onSelectPartFilter
                )
            }

            // Search Results or Grouped Chapters
            if (uiState.searchQuery.isNotBlank()) {
                item(key = "search_header") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Talaash ke Nataaij (${uiState.searchResults.size})",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (uiState.selectedPartFilter != null) {
                            Text(
                                text = uiState.selectedPartFilter.labelShort,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }

                if (uiState.searchResults.isEmpty()) {
                    item(key = "search_empty") {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Search,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(36.dp)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Koi nateeja nahi mila",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "'${uiState.searchQuery}' ke mutabiq koi lafz ya aayat nahi mili.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    items(
                        uiState.searchResults,
                        key = { "res_${it.chapter.id}_${it.pageIndex}" }
                    ) { match ->
                        SearchResultCard(
                            match = match,
                            onClick = { onSearchResultClick(match.chapter.id, match.pageIndex) }
                        )
                    }
                }
            } else {
                // Catalog header
                item(key = "catalog_header") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Abwaab-e-Seerat",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        TextButton(
                            onClick = onOpenToc,
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "$totalChapters Baab • $totalPages Safhaat",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }

                val partsToShow = if (uiState.selectedPartFilter != null) {
                    listOf(uiState.selectedPartFilter)
                } else {
                    SeerahBookRepository.allParts
                }

                partsToShow.forEach { part ->
                    val chaptersInPart = SeerahBookRepository.getChaptersByPart(part)
                    item(key = "part_header_${part.id}") {
                        PartSectionHeaderCard(
                            part = part,
                            chapters = chaptersInPart,
                            visitedPages = uiState.visitedPages
                        )
                    }
                    items(chaptersInPart, key = { "ch_${it.id}" }) { chapter ->
                        val isLastSeenChapter = uiState.hasStartedReading && uiState.currentChapterId == chapter.id
                        val isExpanded = expandedChapters[chapter.id] == true
                        ChapterCard(
                            chapter = chapter,
                            isLastSeenChapter = isLastSeenChapter,
                            lastSeenPageIndex = uiState.currentPageIndex,
                            visitedPages = uiState.visitedPages,
                            isExpanded = isExpanded,
                            onChapterClick = { onChapterClick(chapter.id) },
                            onToggleExpand = {
                                expandedChapters[chapter.id] = !isExpanded
                            },
                            onSectionClick = { pageIdx -> onSectionClick(chapter.id, pageIdx) }
                        )
                    }
                }

                item(key = "bottom_spacer") {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
private fun HeroBannerCard(
    readCount: Int,
    totalPages: Int,
    overallProgress: Float
) {
    val percent = (overallProgress * 100f).toInt()
    Card(
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("hero_banner_card")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(216.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.hero_seerah_cover),
                contentDescription = "Ar-Raheeq Al-Makhtum Book Cover",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0x18000000),
                                Color(0x88061F13),
                                Color(0xEB072316)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
                Surface(
                    color = Color(0xFFD4AF37),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = "4 Hisse • 24 Abwaab • $totalPages Safhaat",
                        color = Color(0xFF1F1600),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "الرَّحِيقُ الْمَخْتُومُ",
                    fontFamily = AmiriFontFamily,
                    color = Color(0xFFF6DF92),
                    fontSize = 27.sp,
                    lineHeight = 32.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Ar-Raheeq Al-Makhtum • The Sealed Nectar",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontFamily = BookSerifFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    ),
                    color = Color.White
                )
                Text(
                    text = "Sheikh Saifur Rahman al-Mubarakpuri (R.A)",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.82f)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (readCount == 0) "Naya Mutala'a Shuru Karein"
                        else "$percent% Mukammal • $readCount / $totalPages Safhaat",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFF3E5AB)
                    )
                    Text(
                        text = "Roman Urdu",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.78f)
                    )
                }
                Spacer(modifier = Modifier.height(5.dp))
                LinearProgressIndicator(
                    progress = { overallProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = Color(0xFFD4AF37),
                    trackColor = Color.White.copy(alpha = 0.22f)
                )
            }
        }
    }
}

@Composable
private fun ResumeReadingCard(
    chapter: SeerahChapter,
    pageIndex: Int,
    hasStartedReading: Boolean,
    lastReadTimestamp: Long,
    visitedPages: Set<String>,
    totalBookPages: Int,
    onResume: () -> Unit
) {
    val colors = LocalArRaheeqColors.current
    val safePageIdx = pageIndex.coerceIn(0, (chapter.pages.size - 1).coerceAtLeast(0))
    val currentPage = chapter.pages.getOrNull(safePageIdx)
    val globalPage = remember(chapter.id, safePageIdx) {
        SeerahBookRepository.getGlobalPageNumber(chapter.id, safePageIdx)
    }
    val chapterProgress = remember(chapter.id, visitedPages) {
        SeerahBookRepository.getChapterProgress(chapter.id, visitedPages)
    }
    val relTime = remember(lastReadTimestamp) { formatRelativeTime(lastReadTimestamp) }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = colors.lastSeenBg),
        border = BorderStroke(1.dp, colors.goldBorder),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onResume() }
            .testTag("resume_reading_card")
    ) {
        Column(modifier = Modifier.padding(15.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = if (hasStartedReading) Icons.Default.History else Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = null,
                            tint = colors.goldText,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (hasStartedReading) {
                                if (relTime.isNotEmpty()) "Aakhri Mutala'a • $relTime" else "Aakhri Mutala'a (Last Seen)"
                            } else {
                                "Shuru Karein • Start Reading"
                            },
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = colors.lastSeenText,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(
                        text = "Baab ${chapter.id}: ${chapter.titleUrdu}",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontFamily = BookSerifFontFamily,
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (currentPage != null) {
                        Text(
                            text = currentPage.titleUrdu,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = "Safa ${safePageIdx + 1}/${chapter.pages.size} • Kitab Safa $globalPage/$totalBookPages",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                FilledTonalButton(
                    onClick = onResume,
                    shape = CircleShape,
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 9.dp)
                ) {
                    Text(
                        text = if (hasStartedReading) "Jari Rakhein" else "Parhein",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }
            if (hasStartedReading) {
                Spacer(modifier = Modifier.height(10.dp))
                LinearProgressIndicator(
                    progress = { chapterProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp)),
                    color = colors.goldAccent,
                    trackColor = colors.goldBorder.copy(alpha = 0.4f)
                )
            }
        }
    }
}

@Composable
private fun RecentHistoryStrip(
    entries: List<ReadingHistoryEntry>,
    onSelectEntry: (chapterId: Int, pageIndex: Int) -> Unit
) {
    val colors = LocalArRaheeqColors.current
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = "Haal hi mein dekhe gaye safhaat",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(entries.take(6), key = { "rec_${it.chapterId}_${it.pageIndex}" }) { entry ->
                Surface(
                    onClick = { onSelectEntry(entry.chapterId, entry.pageIndex) },
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(colors.goldAccent)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Baab ${entry.chapterId} • Safa ${entry.pageNumber}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PartFilterChipsRow(
    selectedPart: BookPart?,
    totalChapters: Int,
    onSelectPart: (BookPart?) -> Unit
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        item(key = "filter_all") {
            FilterChip(
                selected = selectedPart == null,
                onClick = { onSelectPart(null) },
                label = { Text("Sab ($totalChapters)", fontWeight = FontWeight.SemiBold) },
                modifier = Modifier.testTag("part_filter_all")
            )
        }
        items(SeerahBookRepository.allParts, key = { "filter_${it.id}" }) { part ->
            val count = remember(part) { SeerahBookRepository.getChaptersByPart(part).size }
            FilterChip(
                selected = selectedPart == part,
                onClick = { onSelectPart(if (selectedPart == part) null else part) },
                label = { Text("${part.labelShort} ($count)", fontSize = 12.sp) },
                modifier = Modifier.testTag("part_filter_${part.id}")
            )
        }
    }
}

@Composable
private fun PartSectionHeaderCard(
    part: BookPart,
    chapters: List<SeerahChapter>,
    visitedPages: Set<String>
) {
    val completedCount = chapters.count { SeerahBookRepository.isChapterCompleted(it.id, visitedPages) }
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 6.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(82.dp)
        ) {
            Image(
                painter = painterResource(id = part.artworkRes),
                contentDescription = part.titleEnglish,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(Color(0xE0072316), Color(0x9E0B3B24))
                        )
                    )
            )
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${part.labelShort} • ${part.periodLabel}",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color(0xFFF3D783)
                    )
                    Text(
                        text = part.titleUrdu,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = BookSerifFontFamily,
                            fontWeight = FontWeight.Bold
                        ),
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = part.titleEnglish,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.8f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Surface(
                    color = Color(0x36FFFFFF),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "$completedCount/${chapters.size} Mukammal",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun SearchBarComponent(
    query: String,
    onQueryChange: (String) -> Unit,
    onClear: () -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = {
            Text(
                text = "Seerah talaash karein (Badr, Hira, Mu'tah, Bilal)...",
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = MaterialTheme.colorScheme.primary
            )
        },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = onClear) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Clear search")
                }
            }
        },
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface
        ),
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("home_search_field")
    )
}

@Composable
private fun ChapterCard(
    chapter: SeerahChapter,
    isLastSeenChapter: Boolean,
    lastSeenPageIndex: Int,
    visitedPages: Set<String>,
    isExpanded: Boolean,
    onChapterClick: () -> Unit,
    onToggleExpand: () -> Unit,
    onSectionClick: (pageIndex: Int) -> Unit
) {
    val colors = LocalArRaheeqColors.current
    val readCount = SeerahBookRepository.getChapterReadCount(chapter.id, visitedPages)
    val progress = SeerahBookRepository.getChapterProgress(chapter.id, visitedPages)
    val isCompleted = readCount == chapter.pages.size && chapter.pages.isNotEmpty()

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (isLastSeenChapter) 1.4.dp else 1.dp,
            color = if (isLastSeenChapter) colors.goldBorder else MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isLastSeenChapter) 2.dp else 0.5.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("chapter_card_${chapter.id}")
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onChapterClick() }
                    .padding(horizontal = 13.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ChapterStarBadge(
                    label = "${chapter.id}",
                    isCompleted = isCompleted,
                    size = 46.dp,
                    textColor = colors.partBadgeText
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            color = colors.partBadgeBg,
                            shape = RoundedCornerShape(5.dp)
                        ) {
                            Text(
                                text = chapter.hijriPeriod,
                                color = colors.partBadgeText,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = "${chapter.pages.size} Safhaat • ~${chapter.estimatedReadMinutes} min",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (isLastSeenChapter) {
                            Surface(
                                color = colors.lastSeenBg,
                                shape = RoundedCornerShape(5.dp)
                            ) {
                                Text(
                                    text = "Last Seen",
                                    color = colors.lastSeenText,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = chapter.titleUrdu,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontFamily = BookSerifFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = chapter.titleEnglish,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(3.dp))

                    Text(
                        text = chapter.summaryUrdu,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    if (readCount > 0) {
                        Spacer(modifier = Modifier.height(7.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(4.dp)
                                    .clip(RoundedCornerShape(2.dp)),
                                color = if (isCompleted) colors.completedGreen else colors.goldAccent,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                            Text(
                                text = "$readCount/${chapter.pages.size}",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isCompleted) colors.completedGreen else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                IconButton(
                    onClick = onToggleExpand,
                    modifier = Modifier.testTag("expand_chapter_${chapter.id}")
                ) {
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = if (isExpanded) "Unwaanaat chhupayein" else "Unwaanaat dikhayein",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Expandable inline sub-chapters list
            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.38f))
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    chapter.pages.forEachIndexed { pageIdx, page ->
                        val isVisited = SeerahBookRepository.pageKey(chapter.id, page.pageNumber) in visitedPages
                        val isCurrent = isLastSeenChapter && pageIdx == lastSeenPageIndex
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(
                                    if (isCurrent) colors.lastSeenBg else Color.Transparent
                                )
                                .clickable { onSectionClick(pageIdx) }
                                .padding(horizontal = 10.dp, vertical = 8.dp)
                                .testTag("home_subpage_${chapter.id}_${pageIdx}"),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (isCurrent) Icons.Default.PlayArrow
                                else if (isVisited) Icons.Default.CheckCircle
                                else Icons.Default.Circle,
                                contentDescription = null,
                                tint = when {
                                    isCurrent -> colors.goldText
                                    isVisited -> colors.completedGreen
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.35f)
                                },
                                modifier = Modifier.size(if (isVisited || isCurrent) 15.dp else 7.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Safa ${page.pageNumber}: ${page.titleUrdu}",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Text(
                                text = "~${page.estimatedReadMinutes}m",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchResultCard(
    match: SearchMatch,
    onClick: () -> Unit
) {
    val colors = LocalArRaheeqColors.current
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag("search_result_${match.chapter.id}_${match.pageIndex}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Baab ${match.chapter.id}: ${match.chapter.titleUrdu}",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Surface(
                    color = colors.partBadgeBg,
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = "Safa ${match.page.pageNumber}",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.partBadgeText,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = match.page.titleUrdu,
                style = MaterialTheme.typography.titleSmall.copy(fontFamily = BookSerifFontFamily),
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = match.matchedSnippet,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
