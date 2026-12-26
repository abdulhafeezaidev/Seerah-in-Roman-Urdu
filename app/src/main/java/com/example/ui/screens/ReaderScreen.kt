package com.example.ui.screens

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.FormatListBulleted
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.NavigateBefore
import androidx.compose.material.icons.automirrored.filled.NavigateNext
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import com.example.R
import com.example.data.model.ArabicQuote
import com.example.data.model.BookPage
import com.example.data.model.ReaderFontFamily
import com.example.data.model.ReaderLineSpacing
import com.example.data.model.SeerahChapter
import com.example.data.repository.SeerahBookRepository
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.BookSerifFontFamily
import com.example.ui.theme.LocalArRaheeqColors
import com.example.ui.theme.ModernSansFontFamily
import com.example.ui.theme.ReaderThemeMode
import com.example.ui.viewmodel.ReaderUiState
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderScreen(
    chapterId: Int,
    initialPageIndex: Int,
    navigationNonce: Long,
    uiState: ReaderUiState,
    onBack: () -> Unit,
    onPageChanged: (chapterId: Int, pageIndex: Int) -> Unit,
    onNextChapter: () -> Unit,
    onPreviousChapter: () -> Unit,
    onToggleBookmark: (SeerahChapter, Int) -> Unit,
    onOpenToc: () -> Unit,
    onOpenBookmarksSheet: () -> Unit,
    onToggleImmersiveMode: () -> Unit,
    onIncreaseFontSize: () -> Unit,
    onDecreaseFontSize: () -> Unit,
    onCycleTheme: () -> Unit,
    onToggleEnglish: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val chapter = SeerahBookRepository.getChapter(chapterId)
    if (chapter == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Baab nahi mila", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(12.dp))
                Button(onClick = onBack) { Text("Wapas Jayein") }
            }
        }
        return
    }

    val colors = LocalArRaheeqColors.current
    val totalBookPages = remember { SeerahBookRepository.getTotalPagesCount() }
    val coroutineScope = rememberCoroutineScope()

    // Key the pager on chapter.id so cross-chapter transitions never inherit stale pager state
    key(chapter.id) {
        val safeInitial = initialPageIndex.coerceIn(0, (chapter.pages.size - 1).coerceAtLeast(0))
        val pagerState = rememberPagerState(
            initialPage = safeInitial,
            pageCount = { chapter.pages.size }
        )

        // Ensure same-chapter jumps from TOC, Bookmarks, or Search always land on the exact target page
        LaunchedEffect(chapter.id, initialPageIndex, navigationNonce) {
            val target = initialPageIndex.coerceIn(0, (chapter.pages.size - 1).coerceAtLeast(0))
            if (pagerState.currentPage != target) {
                pagerState.scrollToPage(target)
            }
        }

        LaunchedEffect(chapter.id, pagerState.currentPage) {
            onPageChanged(chapter.id, pagerState.currentPage)
        }

        val currentPageIdx = pagerState.currentPage.coerceIn(0, (chapter.pages.size - 1).coerceAtLeast(0))
        val globalPageNumber = SeerahBookRepository.getGlobalPageNumber(chapter.id, currentPageIdx)
        val overallProgress = SeerahBookRepository.getOverallProgress(uiState.visitedPages)
        val overallPercent = (overallProgress * 100f).toInt()
        val isCurrentBookmarked = uiState.bookmarks.any {
            it.id == SeerahBookRepository.pageKey(chapter.id, currentPageIdx + 1)
        }

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            topBar = {
                Column {
                    AnimatedVisibility(
                        visible = !uiState.isImmersiveMode,
                        enter = expandVertically() + fadeIn(),
                        exit = shrinkVertically() + fadeOut()
                    ) {
                        TopAppBar(
                            title = {
                                Column {
                                    Text(
                                        text = "Baab ${chapter.id}: ${chapter.titleUrdu}",
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            fontFamily = BookSerifFontFamily,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.testTag("reader_header_title")
                                    )
                                    Text(
                                        text = "Safa ${currentPageIdx + 1}/${chapter.pages.size} • Kitab Safa $globalPageNumber/$totalBookPages",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.testTag("reader_header_subtitle")
                                    )
                                }
                            },
                            navigationIcon = {
                                IconButton(
                                    onClick = onBack,
                                    modifier = Modifier.testTag("reader_back_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Back to Chapters"
                                    )
                                }
                            },
                            actions = {
                                IconButton(
                                    onClick = onOpenToc,
                                    modifier = Modifier.testTag("reader_toc_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                        contentDescription = "Fehrist-e-Mazameen"
                                    )
                                }
                                IconButton(
                                    onClick = { onToggleBookmark(chapter, currentPageIdx) },
                                    modifier = Modifier.testTag("reader_bookmark_button")
                                ) {
                                    Icon(
                                        imageVector = if (isCurrentBookmarked) Icons.Default.Bookmark
                                        else Icons.Outlined.BookmarkBorder,
                                        contentDescription = "Bookmark Page",
                                        tint = if (isCurrentBookmarked) colors.goldAccent
                                        else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                IconButton(
                                    onClick = onOpenBookmarksSheet,
                                    modifier = Modifier.testTag("reader_bookmarks_list_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Bookmarks,
                                        contentDescription = "Saved Bookmarks"
                                    )
                                }
                                IconButton(
                                    onClick = onOpenSettings,
                                    modifier = Modifier.testTag("reader_settings_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Tune,
                                        contentDescription = "Settings"
                                    )
                                }
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            )
                        )
                    }
                    // Subtle always-visible reading progress anchor
                    LinearProgressIndicator(
                        progress = { globalPageNumber.toFloat() / totalBookPages.coerceAtLeast(1).toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(2.5.dp),
                        color = colors.goldAccent,
                        trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                    )
                }
            },
            bottomBar = {
                AnimatedVisibility(
                    visible = !uiState.isImmersiveMode,
                    enter = expandVertically() + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                ) {
                    ReaderBottomDock(
                        currentPage = currentPageIdx,
                        totalPages = chapter.pages.size,
                        overallPercent = overallPercent,
                        fontSizeSp = uiState.fontSizeSp,
                        themeMode = uiState.themeMode,
                        showEnglish = uiState.showEnglish,
                        onSelectPageInChapter = { idx ->
                            coroutineScope.launch { pagerState.animateScrollToPage(idx) }
                        },
                        onOpenToc = onOpenToc,
                        onPrevious = {
                            if (pagerState.currentPage > 0) {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(pagerState.currentPage - 1)
                                }
                            } else {
                                onPreviousChapter()
                            }
                        },
                        onNext = {
                            if (pagerState.currentPage < chapter.pages.size - 1) {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(pagerState.currentPage + 1)
                                }
                            } else {
                                onNextChapter()
                            }
                        },
                        onIncreaseFont = onIncreaseFontSize,
                        onDecreaseFont = onDecreaseFontSize,
                        onCycleTheme = onCycleTheme,
                        onToggleEnglish = onToggleEnglish
                    )
                }
            }
        ) { paddingValues ->
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .testTag("reader_horizontal_pager")
            ) { pageIndex ->
                val pageOffset = (
                    (pagerState.currentPage - pageIndex) + pagerState.currentPageOffsetFraction
                    ).absoluteValue
                val pageScale = lerp(0.95f, 1f, 1f - pageOffset.coerceIn(0f, 1f))
                val pageAlpha = lerp(0.6f, 1f, 1f - pageOffset.coerceIn(0f, 1f))
                val page = chapter.pages[pageIndex]
                val isVisited = SeerahBookRepository.pageKey(chapter.id, page.pageNumber) in uiState.visitedPages

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            scaleX = pageScale
                            scaleY = pageScale
                            alpha = pageAlpha
                        }
                ) {
                    PageCardContent(
                        chapter = chapter,
                        page = page,
                        pageIndex = pageIndex,
                        globalPageNumber = SeerahBookRepository.getGlobalPageNumber(chapter.id, pageIndex),
                        totalBookPages = totalBookPages,
                        fontSizeSp = uiState.fontSizeSp,
                        fontFamily = uiState.fontFamily,
                        lineSpacing = uiState.lineSpacing,
                        showEnglish = uiState.showEnglish,
                        isVisited = isVisited,
                        isImmersive = uiState.isImmersiveMode,
                        isLastPage = pageIndex == chapter.pages.lastIndex,
                        onToggleImmersive = onToggleImmersiveMode,
                        onNextChapter = onNextChapter,
                        onBackHome = onBack
                    )
                }
            }
        }
    }
}

@Composable
private fun PageCardContent(
    chapter: SeerahChapter,
    page: BookPage,
    pageIndex: Int,
    globalPageNumber: Int,
    totalBookPages: Int,
    fontSizeSp: Float,
    fontFamily: ReaderFontFamily,
    lineSpacing: ReaderLineSpacing,
    showEnglish: Boolean,
    isVisited: Boolean,
    isImmersive: Boolean,
    isLastPage: Boolean,
    onToggleImmersive: () -> Unit,
    onNextChapter: () -> Unit,
    onBackHome: () -> Unit
) {
    val context = LocalContext.current
    val colors = LocalArRaheeqColors.current
    val scrollState = rememberScrollState()
    val bodyTypeface = if (fontFamily == ReaderFontFamily.SERIF) BookSerifFontFamily else ModernSansFontFamily
    val paragraphs = remember(page.contentUrdu) {
        page.contentUrdu.split("\n\n").map { it.trim() }.filter { it.isNotEmpty() }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Chapter cover artwork on Page 1; running book header on Page 2+
        if (pageIndex == 0) {
            ChapterCoverHeader(chapter = chapter)
            BismillahFlourish()
        } else {
            RunningBookHeader(
                chapter = chapter,
                pageNumber = page.pageNumber,
                globalPageNumber = globalPageNumber,
                totalBookPages = totalBookPages
            )
        }

        // Section Heading + Read Time + Share Button
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.Top,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .size(5.dp, 30.dp)
                        .clip(RoundedCornerShape(3.dp))
                        .background(colors.goldAccent)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = page.titleUrdu,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontFamily = BookSerifFontFamily,
                            fontSize = (fontSizeSp + 3.5f).sp,
                            lineHeight = ((fontSizeSp + 3.5f) * 1.3f).sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.testTag("reader_page_heading")
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Safa ${page.pageNumber} • ~${page.estimatedReadMinutes} min mutala'a",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (isVisited) {
                            Surface(
                                color = colors.completedGreen.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = "Parh Liya ✓",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = colors.completedGreen,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                                )
                            }
                        }
                    }
                }
            }
            IconButton(
                onClick = {
                    val firstQuote = page.arabicQuotes.firstOrNull()
                    val shareText = buildString {
                        append("Ar-Raheeq Al-Makhtum (Roman Urdu)\n")
                        append("Baab ${chapter.id}: ${chapter.titleUrdu}\n")
                        append("${page.titleUrdu}\n\n")
                        if (firstQuote != null) {
                            append("${firstQuote.arabicText}\n")
                            append("${firstQuote.romanUrduTranslation}\n")
                            if (firstQuote.reference.isNotBlank()) append("(${firstQuote.reference})\n\n")
                        }
                        if (page.reflectionUrdu.isNotBlank()) {
                            append("Azeem Sabaq: ${page.reflectionUrdu}")
                        }
                    }
                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_SUBJECT, "Ar-Raheeq: ${page.titleUrdu}")
                        putExtra(Intent.EXTRA_TEXT, shareText)
                    }
                    context.startActivity(Intent.createChooser(intent, "Share karein"))
                },
                modifier = Modifier.testTag("reader_share_button")
            ) {
                Icon(
                    imageVector = Icons.Outlined.Share,
                    contentDescription = "Share quote",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }

        // Arabic Quotes Card(s)
        if (page.arabicQuotes.isNotEmpty()) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                page.arabicQuotes.forEach { quote ->
                    ArabicQuoteCard(quote = quote)
                }
            }
        }

        // Main Roman Urdu Narrative Paper Card (tap to toggle immersive focus mode)
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = colors.paperSurface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            modifier = Modifier
                .fillMaxWidth()
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onToggleImmersive
                )
                .testTag("reader_narrative_card")
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Roman Urdu Bayaan",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = if (isImmersive) "Controls ke liye tap karein" else "Focus mode: tap",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.65f)
                    )
                }
                paragraphs.forEach { paragraph ->
                    Text(
                        text = paragraph,
                        fontFamily = bodyTypeface,
                        fontSize = fontSizeSp.sp,
                        lineHeight = (fontSizeSp * lineSpacing.multiplier).sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        // Toggleable English Reference Card
        AnimatedVisibility(
            visible = showEnglish,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("english_reference_card")
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Translate,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "English Reference (The Sealed Nectar)",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = page.contentEnglish,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = (fontSizeSp - 1.5f).coerceAtLeast(13f).sp,
                            lineHeight = ((fontSizeSp - 1.5f).coerceAtLeast(13f) * 1.55f).sp
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Key Takeaway (Azeem Sabaq) Card
        if (page.reflectionUrdu.isNotBlank()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = colors.goldContainer),
                border = BorderStroke(1.dp, colors.goldBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(colors.goldAccent.copy(alpha = 0.22f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = "Azeem Sabaq",
                            tint = colors.goldText,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Azeem Sabaq (Key Reflection)",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = colors.goldText
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = page.reflectionUrdu,
                            fontFamily = bodyTypeface,
                            fontSize = (fontSizeSp - 1f).coerceAtLeast(14f).sp,
                            lineHeight = ((fontSizeSp - 1f).coerceAtLeast(14f) * 1.5f).sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // End-of-Chapter Banner on Last Page
        if (isLastPage) {
            val nextChap = SeerahBookRepository.getNextChapter(chapter.id)
            if (nextChap != null) {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNextChapter() }
                        .testTag("reader_next_chapter_card")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Baab ${chapter.id} Mukammal ✓ • Agle Baab Par Jayein",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "Baab ${nextChap.id}: ${nextChap.titleUrdu}",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontFamily = BookSerifFontFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = "${nextChap.pages.size} Safhaat • ${nextChap.hijriPeriod}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.78f)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "Next Chapter",
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            } else {
                // Final completion card (Baab 24)
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = colors.goldContainer),
                    border = BorderStroke(1.2.dp, colors.goldBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = colors.goldText,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Alhamdulillah!",
                            style = MaterialTheme.typography.titleLarge,
                            color = colors.goldText
                        )
                        Text(
                            text = "Ar-Raheeq Al-Makhtum Mukammal",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Allah Ta'ala humein Seerat-e-Nabwi ﷺ ki roshni mein zindagi guzarne ki taufeeq ataa farmaye. Ameen!",
                            style = MaterialTheme.typography.bodySmall,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = onBackHome,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Text("Fehrist Par Wapas Jayein", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Subtle footer folio
        Text(
            text = "— Kitab Safa $globalPageNumber / $totalBookPages —",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp, bottom = 28.dp)
        )
    }
}

@Composable
private fun ChapterCoverHeader(chapter: SeerahChapter) {
    Card(
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(164.dp)
        ) {
            Image(
                painter = painterResource(id = chapter.part.artworkRes),
                contentDescription = chapter.part.titleEnglish,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color(0x55062115), Color(0xDC062115))
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = Color(0xCC0A2E1E),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "${chapter.part.labelShort} • ${chapter.hijriPeriod}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = Color(0xFFF3D783),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    ChapterStarBadge(
                        label = "${chapter.id}",
                        size = 40.dp,
                        textColor = Color(0xFFF8E7B0)
                    )
                }
                Column {
                    Text(
                        text = "BAAB ${chapter.id}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.4.sp
                        ),
                        color = Color(0xFFD4AF37)
                    )
                    Text(
                        text = chapter.titleUrdu,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = BookSerifFontFamily,
                            fontWeight = FontWeight.Bold
                        ),
                        color = Color.White,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = chapter.titleEnglish,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.82f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun BismillahFlourish() {
    val colors = LocalArRaheeqColors.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
            fontFamily = AmiriFontFamily,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = "Allah ke naam se shuru jo behadd meharban aur nihayat reham wala hai",
            style = MaterialTheme.typography.labelSmall.copy(fontStyle = FontStyle.Italic),
            color = colors.goldText,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(6.dp))
        Image(
            painter = painterResource(id = R.drawable.ic_ornament_divider),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth(0.75f)
                .height(14.dp)
        )
    }
}

@Composable
private fun RunningBookHeader(
    chapter: SeerahChapter,
    pageNumber: Int,
    globalPageNumber: Int,
    totalBookPages: Int
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Baab ${chapter.id} • ${chapter.titleUrdu}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Safa $pageNumber ($globalPageNumber/$totalBookPages)",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.primary
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Image(
            painter = painterResource(id = R.drawable.ic_ornament_divider),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth(0.65f)
                .height(12.dp)
        )
    }
}

@Composable
private fun ArabicQuoteCard(quote: ArabicQuote) {
    val colors = LocalArRaheeqColors.current
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = colors.quoteSurface),
        border = BorderStroke(1.dp, colors.goldBorder.copy(alpha = 0.7f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                Text(
                    text = quote.arabicText,
                    fontFamily = AmiriFontFamily,
                    fontSize = 22.sp,
                    lineHeight = 38.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Right,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = colors.goldBorder.copy(alpha = 0.35f))
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = colors.goldContainer,
                    shape = RoundedCornerShape(5.dp)
                ) {
                    Text(
                        text = "Tarjuma (Roman Urdu)",
                        color = colors.goldText,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                if (quote.reference.isNotBlank()) {
                    Text(
                        text = quote.reference,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = colors.goldText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = quote.romanUrduTranslation,
                fontFamily = BookSerifFontFamily,
                fontSize = 15.sp,
                lineHeight = 23.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (quote.transliteration.isNotBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = quote.transliteration,
                    style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.85f)
                )
            }

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "“${quote.englishTranslation}”",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ReaderBottomDock(
    currentPage: Int,
    totalPages: Int,
    overallPercent: Int,
    fontSizeSp: Float,
    themeMode: ReaderThemeMode,
    showEnglish: Boolean,
    onSelectPageInChapter: (Int) -> Unit,
    onOpenToc: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onIncreaseFont: () -> Unit,
    onDecreaseFont: () -> Unit,
    onCycleTheme: () -> Unit,
    onToggleEnglish: () -> Unit
) {
    val colors = LocalArRaheeqColors.current
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 6.dp,
        shadowElevation = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Interactive chapter page indicator pills + book percentage
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(totalPages) { idx ->
                        val active = idx == currentPage
                        Box(
                            modifier = Modifier
                                .height(7.dp)
                                .width(if (active) 24.dp else 10.dp)
                                .clip(CircleShape)
                                .background(
                                    if (active) colors.goldAccent
                                    else MaterialTheme.colorScheme.outline
                                )
                                .clickable { onSelectPageInChapter(idx) }
                                .testTag("reader_page_dot_$idx")
                        )
                    }
                }
                Text(
                    text = "Kitab: $overallPercent%",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))

            // Controls row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = onPrevious,
                    modifier = Modifier.testTag("reader_prev_page_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.NavigateBefore,
                        contentDescription = "Previous Page",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }

                IconButton(
                    onClick = onOpenToc,
                    modifier = Modifier.testTag("reader_dock_toc_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.FormatListBulleted,
                        contentDescription = "Fehrist",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onDecreaseFont,
                        enabled = fontSizeSp > 14.1f,
                        modifier = Modifier
                            .size(38.dp)
                            .testTag("font_decrease_button")
                    ) {
                        Text("A-", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                    Text(
                        text = "${fontSizeSp.toInt()}",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.primary
                    )
                    IconButton(
                        onClick = onIncreaseFont,
                        enabled = fontSizeSp < 25.9f,
                        modifier = Modifier
                            .size(38.dp)
                            .testTag("font_increase_button")
                    ) {
                        Text("A+", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    }
                }

                IconButton(
                    onClick = onCycleTheme,
                    modifier = Modifier.testTag("reader_cycle_theme_button")
                ) {
                    val (icon, label) = when (themeMode) {
                        ReaderThemeMode.LIGHT -> Icons.Default.DarkMode to "Night"
                        ReaderThemeMode.SEPIA -> Icons.Default.WbTwilight to "Light"
                        ReaderThemeMode.NIGHT -> Icons.Default.LightMode to "Sepia"
                    }
                    Icon(imageVector = icon, contentDescription = label)
                }

                FilledTonalIconToggleButton(
                    checked = showEnglish,
                    onCheckedChange = { onToggleEnglish() },
                    modifier = Modifier
                        .size(38.dp)
                        .testTag("reader_toggle_en_button")
                ) {
                    Text(
                        text = "EN",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = if (showEnglish) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                IconButton(
                    onClick = onNext,
                    modifier = Modifier.testTag("reader_next_page_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.NavigateNext,
                        contentDescription = "Next Page",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
