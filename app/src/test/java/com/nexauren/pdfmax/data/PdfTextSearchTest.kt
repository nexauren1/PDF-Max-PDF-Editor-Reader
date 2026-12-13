package com.nexauren.pdfmax.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PdfTextSearchTest {
    @Test
    fun findsTextWithoutCaseSensitivity() {
        val hit = PdfTextSearch.createHit(3, "The PDF Max document workspace", "pdf max")

        assertEquals(3, hit?.pageNumber)
        assertTrue(hit?.snippet?.contains("PDF Max", ignoreCase = true) == true)
    }

    @Test
    fun normalizesLineBreaksBeforeSearching() {
        val hit = PdfTextSearch.createHit(2, "Searchable text across\\nmultiple lines", "across multiple")

        assertEquals(2, hit?.pageNumber)
    }

    @Test
    fun returnsNullWhenTextDoesNotMatch() {
        assertNull(PdfTextSearch.createHit(1, "A document about images", "spreadsheet"))
    }

    @Test
    fun ignoresQueriesShorterThanTwoCharacters() {
        assertNull(PdfTextSearch.createHit(1, "A PDF document", "P"))
    }

    @Test
    fun rejectsInvalidPageNumber() {
        org.junit.Assert.assertThrows(IllegalArgumentException::class.java) {
            PdfTextSearch.createHit(0, "Some text", "text")
        }
    }
}
