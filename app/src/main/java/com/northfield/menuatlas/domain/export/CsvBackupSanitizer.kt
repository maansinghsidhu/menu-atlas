package com.northfield.menuatlas.domain.export

import com.northfield.menuatlas.domain.model.AllergenType

data class ImportedProfileRow(
    val id: String,
    val name: String,
    val targetLanguageCode: String,
    val allergens: Set<AllergenType>,
    val customTriggers: List<String>,
)

object CsvBackupSanitizer {

    const val MAX_IMPORT_BYTES: Int = 524_288
    const val MAX_IMPORT_ROWS: Int = 250

    private val formulaTriggerChars = setOf('=', '+', '-', '@', '\t', '\r')

    fun escapeFormulaCell(raw: String): String {
        val trimmed = raw.trimEnd('\r', '\n')
        val sanitized = if (trimmed.isNotEmpty() && trimmed.first() in formulaTriggerChars) {
            "'$trimmed"
        } else {
            trimmed
        }
        val escapedQuotes = sanitized.replace("\"", "\"\"")
        return "\"$escapedQuotes\""
    }

    fun exportProfilesToCsv(profiles: List<ImportedProfileRow>): String {
        val header = "id,name,language,allergens,custom_triggers"
        val rows = profiles.take(MAX_IMPORT_ROWS).map { profile ->
            listOf(
                escapeFormulaCell(profile.id),
                escapeFormulaCell(profile.name),
                escapeFormulaCell(profile.targetLanguageCode),
                escapeFormulaCell(profile.allergens.joinToString("|") { it.name }),
                escapeFormulaCell(profile.customTriggers.joinToString("|")),
            ).joinToString(",")
        }
        return (listOf(header) + rows).joinToString("\n")
    }

    fun parseProfilesFromCsv(csvBytes: ByteArray): List<ImportedProfileRow> {
        require(csvBytes.size <= MAX_IMPORT_BYTES) {
            "CSV backup exceeds 512 KB safety limit"
        }
        val content = csvBytes.decodeToString()
        val lines = content.lineSequence()
            .map { it.trim() }
            .filter { it.isNotBlank() }
            .take(MAX_IMPORT_ROWS + 1)
            .toList()
        if (lines.size <= 1) return emptyList()

        return lines.drop(1).mapNotNull { line ->
            val cols = parseCsvLine(line)
            if (cols.size < 4) return@mapNotNull null
            val id = stripFormulaPrefix(cols[0]).ifBlank { return@mapNotNull null }
            val name = stripFormulaPrefix(cols[1]).take(64).ifBlank { "Traveler" }
            val lang = stripFormulaPrefix(cols[2]).take(12).ifBlank { "ja" }
            val allergens = stripFormulaPrefix(cols[3])
                .split("|")
                .mapNotNull { token -> runCatching { AllergenType.valueOf(token.trim()) }.getOrNull() }
                .toSet()
            val triggers = cols.getOrNull(4)?.let { raw ->
                stripFormulaPrefix(raw)
                    .split("|")
                    .map { it.trim() }
                    .filter { it.isNotBlank() }
                    .take(25)
            } ?: emptyList()

            ImportedProfileRow(
                id = id.take(64),
                name = name,
                targetLanguageCode = lang,
                allergens = allergens,
                customTriggers = triggers,
            )
        }
    }

    private fun stripFormulaPrefix(cell: String): String {
        val trimmed = cell.trim()
        return if (trimmed.startsWith("'") && trimmed.length > 1 && trimmed[1] in formulaTriggerChars) {
            trimmed.substring(1)
        } else {
            trimmed
        }
    }

    private fun parseCsvLine(line: String): List<String> {
        val out = mutableListOf<String>()
        val current = StringBuilder()
        var inQuotes = false
        var idx = 0
        while (idx < line.length) {
            val ch = line[idx]
            when {
                ch == '"' && inQuotes && idx + 1 < line.length && line[idx + 1] == '"' -> {
                    current.append('"')
                    idx++
                }
                ch == '"' -> inQuotes = !inQuotes
                ch == ',' && !inQuotes -> {
                    out.add(current.toString())
                    current.clear()
                }
                else -> current.append(ch)
            }
            idx++
        }
        out.add(current.toString())
        return out
    }
}
