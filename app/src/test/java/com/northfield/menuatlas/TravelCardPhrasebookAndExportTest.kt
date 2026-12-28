package com.northfield.menuatlas

import com.northfield.menuatlas.domain.engine.TravelCardPhrasebook
import com.northfield.menuatlas.domain.export.CsvBackupSanitizer
import com.northfield.menuatlas.domain.export.ImportedProfileRow
import com.northfield.menuatlas.domain.model.AllergenType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TravelCardPhrasebookAndExportTest {

    @Test
    fun supportsOver25LanguagesWithRtlDetection() {
        assertTrue(TravelCardPhrasebook.supportedLanguages.size >= 25)
        val arabic = TravelCardPhrasebook.buildChefCard(
            travelerName = "Amina",
            languageCode = "ar",
            activeAllergens = setOf(AllergenType.PEANUTS, AllergenType.SESAME),
            customTriggers = listOf("Chickpea"),
        )
        assertTrue(arabic.language.isRtl)
        assertEquals(4, arabic.crossContamRules.size)
        val formatted = TravelCardPhrasebook.formatShareableCardText(arabic)
        assertTrue(formatted.contains("PNT"))
        assertTrue(formatted.contains("Chickpea"))
    }

    @Test
    fun csvSanitizerEscapesFormulaInjectionAndRoundTrips() {
        val rows = listOf(
            ImportedProfileRow(
                id = "p1",
                name = "=HYPERLINK(\"http://evil\")",
                targetLanguageCode = "ja",
                allergens = setOf(AllergenType.PEANUTS, AllergenType.FISH),
                customTriggers = listOf("+cmd", "-dash", "@macro"),
            ),
        )
        val csv = CsvBackupSanitizer.exportProfilesToCsv(rows)
        assertTrue(csv.contains("\"'=HYPERLINK"))
        assertFalse(csv.contains(",\"=HYPERLINK"))

        val parsed = CsvBackupSanitizer.parseProfilesFromCsv(csv.encodeToByteArray())
        assertEquals(1, parsed.size)
        assertEquals("=HYPERLINK(\"http://evil\")", parsed[0].name)
        assertEquals(setOf(AllergenType.PEANUTS, AllergenType.FISH), parsed[0].allergens)
        assertEquals(listOf("+cmd", "-dash", "@macro"), parsed[0].customTriggers)
    }

    @Test(expected = IllegalArgumentException::class)
    fun csvImportRejectsOversizedPayload() {
        val oversized = ByteArray(CsvBackupSanitizer.MAX_IMPORT_BYTES + 10) { 'a'.code.toByte() }
        CsvBackupSanitizer.parseProfilesFromCsv(oversized)
    }
}
