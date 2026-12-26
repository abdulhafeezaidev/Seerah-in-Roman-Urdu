package com.example.ui.dialogs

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.BookPart
import com.example.data.model.BookmarkItem
import com.example.data.model.SeerahChapter
import com.example.data.repository.SeerahBookRepository
import com.example.ui.theme.LocalArRaheeqColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TableOfContentsSheet(
    currentChapterId: Int,
    currentPageIndex: Int,
    hasStartedReading: Boolean,
    visitedPages: Set<String>,
    bookmarks: List<BookmarkItem>,
    onSelectPage: (chapterId: Int, pageIndex: Int) -> Unit,
    onDismiss: () -> Unit
) {
    val colors = LocalArRaheeqColors.current
    val totalPages = remember { SeerahBookRepository.getTotalPagesCount() }
    val readCount = remember(visitedPages) { SeerahBookRepository.getOverallReadCount(visitedPages) }
    val overallProgress = remember(visitedPages) { SeerahBookRepository.getOverallProgress(visitedPages) }
    val overallPercent = (overallProgress * 100f).toInt()
    val bookmarkIds = remember(bookmarks) { bookmarks.map { it.id }.toSet() }

    var filterText by remember { mutableStateOf("") }
    val expandedChapters = remember { mutableStateMapOf<Int, Boolean>().apply { put(currentChapterId, true) } }

    val filteredParts = remember(filterText) {
        val q = filterText.trim().lowercase()
        BookPart.entries.mapNotNull { part ->
            val matchingChapters = SeerahBookRepository.getChaptersByPart(part).filter { chapter ->
                q.isBlank() ||
                    chapter.titleUrdu.lowercase().contains(q) ||
                    chapter.titleEnglish.lowercase().contains(q) ||
                    chapter.pages.any {
                        it.titleUrdu.lowercase().contains(q) ||
                            it.titleEnglish.lowercase().contains(q)
                    }
            }
            if (matchingChapters.isEmpty()) null else part to matchingChapters
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        dragHandle = { BottomSheetDefaults.DragHandle() },
        modifier = Modifier.testTag("toc_bottom_sheet")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.88f)
                .padding(horizontal = 16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(colors.goldContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = null,
                            tint = colors.goldText,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Fehrist-e-Mazameen",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Table of Contents • $readCount / $totalPages Safhaat ($overallPercent%)",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("toc_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Fehrist band karein"
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            LinearProgressIndicator(
                progress = { overallProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = colors.goldAccent,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Quick filter field
            OutlinedTextField(
                value = filterText,
                onValueChange = { filterText = it },
                placeholder = {
                    Text(
                        text = "Baab ya mauzu talaash karein...",
                        style = MaterialTheme.typography.bodyMedium
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                trailingIcon = {
                    if (filterText.isNotEmpty()) {
                        IconButton(onClick = { filterText = "" }) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Clear filter"
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("toc_filter_field")
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (filteredParts.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 48.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Koi baab ya safha '$filterText' se match nahi hua.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 28.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    filteredParts.forEach { (part, chapters) ->
                        item(key = "toc_part_${part.id}") {
                            TocPartBanner(part = part, chapters = chapters, visitedPages = visitedPages)
                        }
                        items(chapters, key = { "toc_ch_${it.id}" }) { chapter ->
                            val isLastSeenChapter = hasStartedReading && chapter.id == currentChapterId
                            val isExpanded = if (filterText.isNotBlank()) true else (expandedChapters[chapter.id] == true)
                            TocChapterBlock(
                                chapter = chapter,
                                isExpanded = isExpanded,
                                isLastSeenChapter = isLastSeenChapter,
                                currentPageIndex = currentPageIndex,
                                visitedPages = visitedPages,
                                bookmarkIds = bookmarkIds,
                                onToggleExpand = {
                                    expandedChapters[chapter.id] = !(expandedChapters[chapter.id] == true)
                                },
                                onSelectPage = { pageIdx ->
                                    onSelectPage(chapter.id, pageIdx)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TocPartBanner(
    part: BookPart,
    chapters: List<SeerahChapter>,
    visitedPages: Set<String>
) {
    val completedChapters = chapters.count { SeerahBookRepository.isChapterCompleted(it.id, visitedPages) }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(62.dp)
            .padding(top = 6.dp)
            .clip(RoundedCornerShape(14.dp))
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
                        colors = listOf(Color(0xDC082618), Color(0xAA0A2A1B))
                    )
                )
        )
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${part.labelShort} • ${part.periodLabel}",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFF3D783)
                )
                Text(
                    text = part.titleUrdu,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Surface(
                color = Color(0x33FFFFFF),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = "$completedChapters/${chapters.size} Baab",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun TocChapterBlock(
    chapter: SeerahChapter,
    isExpanded: Boolean,
    isLastSeenChapter: Boolean,
    currentPageIndex: Int,
    visitedPages: Set<String>,
    bookmarkIds: Set<String>,
    onToggleExpand: () -> Unit,
    onSelectPage: (Int) -> Unit
) {
    val colors = LocalArRaheeqColors.current
    val readPagesInChapter = SeerahBookRepository.getChapterReadCount(chapter.id, visitedPages)
    val isCompleted = readPagesInChapter == chapter.pages.size && chapter.pages.isNotEmpty()

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = if (isLastSeenChapter) colors.lastSeenBg.copy(alpha = 0.45f)
        else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        border = BorderStroke(
            width = if (isLastSeenChapter) 1.2.dp else 1.dp,
            color = if (isLastSeenChapter) colors.goldBorder else MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onToggleExpand() }
                    .padding(horizontal = 12.dp, vertical = 11.dp)
                    .testTag("toc_chapter_${chapter.id}"),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(
                            if (isCompleted) colors.completedGreen.copy(alpha = 0.16f)
                            else colors.partBadgeBg
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (isCompleted) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Mukammal",
                            tint = colors.completedGreen,
                            modifier = Modifier.size(18.dp)
                        )
                    } else {
                        Text(
                            text = "${chapter.id}",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = colors.partBadgeText
                        )
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Baab ${chapter.id}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "• $readPagesInChapter/${chapter.pages.size} Safhaat",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (isLastSeenChapter) {
                            Surface(
                                color = colors.goldContainer,
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = "Last Seen",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.goldText,
                                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                )
                            }
                        }
                    }
                    Text(
                        text = chapter.titleUrdu,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Icon(
                    imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (isExpanded) "Band karein" else "Kholein",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 14.dp, end = 10.dp, bottom = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    chapter.pages.forEachIndexed { pageIdx, page ->
                        val pageKey = SeerahBookRepository.pageKey(chapter.id, page.pageNumber)
                        val isVisited = pageKey in visitedPages
                        val isCurrentPage = isLastSeenChapter && pageIdx == currentPageIndex
                        val isBookmarked = pageKey in bookmarkIds

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(
                                    if (isCurrentPage) colors.goldContainer.copy(alpha = 0.8f)
                                    else Color.Transparent
                                )
                                .clickable { onSelectPage(pageIdx) }
                                .padding(horizontal = 10.dp, vertical = 8.dp)
                                .testTag("toc_page_${chapter.id}_${pageIdx}"),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (isCurrentPage) Icons.Default.PlayArrow
                                else if (isVisited) Icons.Default.CheckCircle
                                else Icons.Default.RadioButtonUnchecked,
                                contentDescription = null,
                                tint = when {
                                    isCurrentPage -> colors.goldText
                                    isVisited -> colors.completedGreen
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                                },
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = page.titleUrdu,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontWeight = if (isCurrentPage) FontWeight.Bold else FontWeight.Medium,
                                        fontSize = 13.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "Safa ${page.pageNumber} • ~${page.estimatedReadMinutes} min",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (isBookmarked) {
                                Icon(
                                    imageVector = Icons.Default.Bookmark,
                                    contentDescription = "Bookmarked",
                                    tint = colors.goldAccent,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                            }
                            if (isCurrentPage) {
                                Surface(
                                    color = colors.goldAccent,
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        text = "Yahan",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF1F1600),
                                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
