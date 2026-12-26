package com.example

import com.example.data.model.BookPart
import com.example.data.repository.SeerahBookRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SeerahRepositoryTest {

    @Test
    fun `all 4 book parts contain contiguous chapters 1 to 24 and 75 pages`() {
        assertEquals(4, SeerahBookRepository.allParts.size)
        for (part in BookPart.entries) {
            val partChapters = SeerahBookRepository.getChaptersByPart(part)
            assertTrue("Part ${part.name} must not be empty", partChapters.isNotEmpty())
        }

        val chapters = SeerahBookRepository.allChapters
        assertEquals(24, chapters.size)
        assertEquals((1..24).toList(), chapters.map { it.id })
        assertEquals(75, SeerahBookRepository.getTotalPagesCount())
    }

    @Test
    fun `every page has rich Roman Urdu prose, English reference, takeaway, and valid Arabic quote`() {
        for (chapter in SeerahBookRepository.allChapters) {
            assertTrue("Chapter ${chapter.id} titleUrdu blank", chapter.titleUrdu.isNotBlank())
            assertTrue("Chapter ${chapter.id} titleEnglish blank", chapter.titleEnglish.isNotBlank())
            assertTrue("Chapter ${chapter.id} summaryUrdu blank", chapter.summaryUrdu.isNotBlank())

            chapter.pages.forEachIndexed { idx, page ->
                assertEquals("Sequential pageNumber mismatch in Ch ${chapter.id}", idx + 1, page.pageNumber)
                assertTrue("Ch ${chapter.id} P ${page.pageNumber} heading blank", page.titleUrdu.isNotBlank())
                val wordCount = page.contentUrdu.trim().split(Regex("\\s+")).size
                assertTrue(
                    "Ch ${chapter.id} P ${page.pageNumber} Roman Urdu too short ($wordCount words)",
                    wordCount >= 160
                )
                assertTrue("Ch ${chapter.id} P ${page.pageNumber} English blank", page.contentEnglish.isNotBlank())
                assertTrue("Ch ${chapter.id} P ${page.pageNumber} takeaway blank", page.reflectionUrdu.isNotBlank())
                assertTrue("Ch ${chapter.id} P ${page.pageNumber} should include Arabic quote", page.arabicQuotes.isNotEmpty())

                for (quote in page.arabicQuotes) {
                    assertTrue("Arabic text blank in Ch ${chapter.id} P ${page.pageNumber}", quote.arabicText.isNotBlank())
                    assertTrue("Roman Urdu translation blank in Ch ${chapter.id} P ${page.pageNumber}", quote.romanUrduTranslation.isNotBlank())
                    assertTrue("English translation blank in Ch ${chapter.id} P ${page.pageNumber}", quote.englishTranslation.isNotBlank())
                    assertTrue("Reference blank in Ch ${chapter.id} P ${page.pageNumber}", quote.reference.isNotBlank())
                }
            }
        }
    }

    @Test
    fun `global page numbers and chapter navigation boundaries are accurate`() {
        assertEquals(1, SeerahBookRepository.getGlobalPageNumber(1, 0))
        val lastChapter = SeerahBookRepository.getChapter(24)
        assertNotNull(lastChapter)
        assertEquals(
            75,
            SeerahBookRepository.getGlobalPageNumber(24, lastChapter!!.pages.lastIndex)
        )

        assertNull(SeerahBookRepository.getPreviousChapter(1))
        assertEquals(2, SeerahBookRepository.getNextChapter(1)?.id)
        assertEquals(23, SeerahBookRepository.getPreviousChapter(24)?.id)
        assertNull(SeerahBookRepository.getNextChapter(24))
    }

    @Test
    fun `search supports Roman Urdu, English, Arabic, references, and part filtering`() {
        assertTrue(SeerahBookRepository.search("Badr").any { it.chapter.id == 12 })
        assertTrue(SeerahBookRepository.search("Mu'tah").any { it.chapter.id == 18 })
        assertTrue(SeerahBookRepository.search("Hira").any { it.chapter.id == 5 })
        assertTrue(SeerahBookRepository.search("Ifk").any { it.chapter.id == 16 })
        assertTrue(SeerahBookRepository.search("Farewell").any { it.chapter.id == 22 })
        assertTrue(SeerahBookRepository.search("اقْرَأْ").any { it.chapter.id == 5 })
        assertTrue(SeerahBookRepository.search("Bukhari").isNotEmpty())

        val filtered = SeerahBookRepository.search("Badr", BookPart.PRE_ISLAM)
        assertTrue("Badr should not match PRE_ISLAM filter", filtered.none { it.chapter.id == 12 })
        val filteredMadani = SeerahBookRepository.search("Badr", BookPart.MADANI_DAUR)
        assertTrue(filteredMadani.any { it.chapter.id == 12 })
    }

    @Test
    fun `chapter and overall progress calculations work accurately`() {
        val ch1 = SeerahBookRepository.getChapter(1)!!
        val onePage = setOf(SeerahBookRepository.pageKey(1, 1))
        assertEquals(1f / ch1.pages.size, SeerahBookRepository.getChapterProgress(1, onePage), 0.001f)
        assertFalse(SeerahBookRepository.isChapterCompleted(1, onePage))

        val allCh1 = ch1.pages.map { SeerahBookRepository.pageKey(1, it.pageNumber) }.toSet()
        assertEquals(1f, SeerahBookRepository.getChapterProgress(1, allCh1), 0.001f)
        assertTrue(SeerahBookRepository.isChapterCompleted(1, allCh1))
        assertEquals(ch1.pages.size, SeerahBookRepository.getOverallReadCount(allCh1))
        assertEquals(ch1.pages.size / 75f, SeerahBookRepository.getOverallProgress(allCh1), 0.001f)
    }
}
