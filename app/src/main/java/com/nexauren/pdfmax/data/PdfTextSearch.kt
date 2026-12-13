package com.nexauren.pdfmax.data

data class PdfTextSearchHit(
    val pageNumber: Int,
    val snippet: String
)

object PdfTextSearch {
    fun createHit(pageNumber: Int, pageText: String, query: String): PdfTextSearchHit? {
        require(pageNumber > 0) { "Page numbers start at 1" }

        val normalizedQuery = normalizeWhitespace(query)
        if (normalizedQuery.length < 2) return null

        val normalizedText = normalizeWhitespace(pageText)
        if (normalizedText.isEmpty()) return null

        val matchIndex = normalizedText.indexOf(normalizedQuery, ignoreCase = true)
        if (matchIndex < 0) return null

        val contextBefore = 48
        val contextAfter = 72
        val start = (matchIndex - contextBefore).coerceAtLeast(0)
        val end = (matchIndex + normalizedQuery.length + contextAfter).coerceAtMost(normalizedText.length)

        val snippet = buildString {
            if (start > 0) append("…")
            append(normalizedText.substring(start, end))
            if (end < normalizedText.length) append("…")
        }

        return PdfTextSearchHit(pageNumber = pageNumber, snippet = snippet)
    }

    private fun normalizeWhitespace(value: String): String =
        value.replace(Regex("\\s+"), " ").trim()
}
