package com.northfield.menuatlas.domain.engine

import com.northfield.menuatlas.domain.model.AllergenType
import com.northfield.menuatlas.domain.model.DishAllergenFinding
import com.northfield.menuatlas.domain.model.DishRiskLevel
import com.northfield.menuatlas.domain.model.MenuAnalysisResult
import java.util.Locale

object MenuAllergenAnalyzer {

    private val negationPrefixes = listOf(
        "without ",
        "no ",
        "free of ",
        "allergen-free ",
        "allergy-free ",
        "sans ",
        "sin ",
        "sin trazas de ",
        "ohne ",
        "senza ",
        "sem ",
        "zonder ",
        "tanpa ",
        "hariç ",
        "بدون ",
        "不含",
    )

    private val negationSuffixes = listOf(
        "-free",
        " free",
        "抜き",
        "なし",
        " 빼고",
        " 제외",
    )

    private val crossContamCues = listOf(
        "may contain",
        "traces of",
        "shared fryer",
        "shared grill",
        "shared oil",
        "fried in",
        "trazas",
        "peut contenir",
        "kann spuren",
        "può contenere",
        "共用",
    )

    fun analyzeMenuText(
        rawMenuText: String,
        restaurantName: String,
        activeAllergens: Set<AllergenType>,
        customTriggers: Set<String> = emptySet(),
        engineSource: String = "Offline Atlas Engine",
    ): MenuAnalysisResult {
        val lines = rawMenuText
            .lineSequence()
            .map { it.trim() }
            .filter { it.length >= 3 }
            .take(150)
            .toList()

        val findings = lines.map { line ->
            analyzeSingleDishLine(
                rawLine = line,
                activeAllergens = activeAllergens,
                customTriggers = customTriggers,
            )
        }

        val highestRisk = when {
            findings.any { it.riskLevel == DishRiskLevel.DANGER } -> DishRiskLevel.DANGER
            findings.any { it.riskLevel == DishRiskLevel.CAUTION } -> DishRiskLevel.CAUTION
            else -> DishRiskLevel.SAFE
        }

        return MenuAnalysisResult(
            restaurantName = restaurantName.ifBlank { "Menu Scan" },
            dishes = findings,
            highestRisk = highestRisk,
            engineSource = engineSource,
            usedAiDecoder = false,
        )
    }

    fun analyzeSingleDishLine(
        rawLine: String,
        activeAllergens: Set<AllergenType>,
        customTriggers: Set<String> = emptySet(),
    ): DishAllergenFinding {
        val normalized = rawLine.lowercase(Locale.ROOT)
        val dishName = extractDishTitle(rawLine)

        val matchedAllergens = linkedSetOf<AllergenType>()
        val hiddenBaseLabels = linkedSetOf<String>()
        val negatedTerms = linkedSetOf<String>()
        val crossContamNotes = linkedSetOf<String>()
        val customHits = linkedSetOf<String>()

        detectDirectSynonyms(
            normalized = normalized,
            activeAllergens = activeAllergens,
            matchedAllergens = matchedAllergens,
            negatedTerms = negatedTerms,
        )

        detectHiddenBases(
            normalized = normalized,
            activeAllergens = activeAllergens,
            matchedAllergens = matchedAllergens,
            hiddenBaseLabels = hiddenBaseLabels,
            negatedTerms = negatedTerms,
        )

        detectCustomTriggers(
            normalized = normalized,
            customTriggers = customTriggers,
            customHits = customHits,
            negatedTerms = negatedTerms,
        )

        for (cue in crossContamCues) {
            if (normalized.contains(cue)) {
                crossContamNotes.add(cue)
            }
        }

        val riskLevel = when {
            matchedAllergens.isNotEmpty() || customHits.isNotEmpty() -> DishRiskLevel.DANGER
            hiddenBaseLabels.isNotEmpty() || crossContamNotes.isNotEmpty() -> DishRiskLevel.CAUTION
            else -> DishRiskLevel.SAFE
        }

        return DishAllergenFinding(
            dishName = dishName,
            rawLine = rawLine,
            riskLevel = riskLevel,
            matchedAllergens = matchedAllergens.toList(),
            hiddenBases = hiddenBaseLabels.toList(),
            negatedTerms = negatedTerms.toList(),
            crossContaminationNotes = crossContamNotes.toList(),
            customTriggerHits = customHits.toList(),
        )
    }

    private fun detectDirectSynonyms(
        normalized: String,
        activeAllergens: Set<AllergenType>,
        matchedAllergens: MutableSet<AllergenType>,
        negatedTerms: MutableSet<String>,
    ) {
        for (allergen in activeAllergens) {
            val synonyms = CulinaryHiddenBaseDictionary.directAllergenSynonyms[allergen].orEmpty()
            for (term in synonyms) {
                val matchIndex = findTermIndex(normalized, term)
                if (matchIndex >= 0) {
                    if (isNegatedAt(normalized, matchIndex, term.length)) {
                        negatedTerms.add(term)
                    } else {
                        matchedAllergens.add(allergen)
                    }
                }
            }
        }
    }

    private fun detectHiddenBases(
        normalized: String,
        activeAllergens: Set<AllergenType>,
        matchedAllergens: MutableSet<AllergenType>,
        hiddenBaseLabels: MutableSet<String>,
        negatedTerms: MutableSet<String>,
    ) {
        for (base in CulinaryHiddenBaseDictionary.hiddenBases) {
            val matchIndex = findTermIndex(normalized, base.keyword)
            if (matchIndex >= 0) {
                if (isNegatedAt(normalized, matchIndex, base.keyword.length)) {
                    negatedTerms.add(base.keyword)
                } else {
                    val relevantAllergens = base.allergens.intersect(activeAllergens)
                    if (relevantAllergens.isNotEmpty()) {
                        matchedAllergens.addAll(relevantAllergens)
                        hiddenBaseLabels.add("${base.keyword}: ${base.explanation}")
                    }
                }
            }
        }
    }

    private fun detectCustomTriggers(
        normalized: String,
        customTriggers: Set<String>,
        customHits: MutableSet<String>,
        negatedTerms: MutableSet<String>,
    ) {
        for (rawTrigger in customTriggers) {
            val trigger = rawTrigger.trim().lowercase(Locale.ROOT)
            if (trigger.length < 2) continue
            val matchIndex = findTermIndex(normalized, trigger)
            if (matchIndex >= 0) {
                if (isNegatedAt(normalized, matchIndex, trigger.length)) {
                    negatedTerms.add(trigger)
                } else {
                    customHits.add(rawTrigger.trim())
                }
            }
        }
    }

    internal fun findTermIndex(
        haystack: String,
        needle: String,
    ): Int {
        val isAsciiWord = needle.all { it.code < 128 && (it.isLetterOrDigit() || it == ' ' || it == '-') }
        if (!isAsciiWord) {
            return haystack.indexOf(needle)
        }
        var searchFrom = 0
        while (searchFrom < haystack.length) {
            val idx = haystack.indexOf(needle, startIndex = searchFrom)
            if (idx < 0) return -1
            val beforeOk = idx == 0 || !haystack[idx - 1].isLetterOrDigit()
            val end = idx + needle.length
            val afterOk = end == haystack.length || !haystack[end].isLetterOrDigit()
            if (beforeOk && afterOk) {
                return idx
            }
            searchFrom = idx + 1
        }
        return -1
    }

    internal fun isNegatedAt(
        normalized: String,
        matchIndex: Int,
        termLength: Int,
    ): Boolean {
        val windowStart = (matchIndex - 28).coerceAtLeast(0)
        val prefixWindow = normalized.substring(windowStart, matchIndex)
        if (negationPrefixes.any { prefixWindow.endsWith(it) || prefixWindow.contains(" $it") }) {
            return true
        }
        val windowEnd = (matchIndex + termLength + 16).coerceAtMost(normalized.length)
        val suffixWindow = normalized.substring(matchIndex + termLength, windowEnd)
        return negationSuffixes.any { suffixWindow.startsWith(it) }
    }

    private fun extractDishTitle(rawLine: String): String {
        val separators = listOf(" — ", " - ", ": ", " | ")
        for (sep in separators) {
            val idx = rawLine.indexOf(sep)
            if (idx in 3..48) {
                return rawLine.substring(0, idx).trim()
            }
        }
        return rawLine.take(48).trim()
    }
}
