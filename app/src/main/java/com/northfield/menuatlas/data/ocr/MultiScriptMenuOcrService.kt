package com.northfield.menuatlas.data.ocr

import android.graphics.Bitmap
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.chinese.ChineseTextRecognizerOptions
import com.google.mlkit.vision.text.devanagari.DevanagariTextRecognizerOptions
import com.google.mlkit.vision.text.japanese.JapaneseTextRecognizerOptions
import com.google.mlkit.vision.text.korean.KoreanTextRecognizerOptions
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

enum class OcrScriptMode {
    LATIN,
    JAPANESE,
    KOREAN,
    CHINESE,
    DEVANAGARI,
}

class MultiScriptMenuOcrService {

    suspend fun recognizeBitmapText(
        bitmap: Bitmap,
        languageCode: String,
    ): Result<String> = withContext(Dispatchers.Default) {
        runCatching {
            val mode = scriptModeForLanguage(languageCode)
            val recognizer = createRecognizer(mode)
            try {
                val inputImage = InputImage.fromBitmap(bitmap, 0)
                val result = recognizer.process(inputImage).await()
                val extracted = result.textBlocks
                    .flatMap { block -> block.lines }
                    .map { it.text.trim() }
                    .filter { it.length >= 2 }
                    .distinct()
                    .joinToString("\n")
                extracted
            } finally {
                recognizer.close()
            }
        }
    }

    internal fun scriptModeForLanguage(languageCode: String): OcrScriptMode {
        return when (languageCode.lowercase()) {
            "ja" -> OcrScriptMode.JAPANESE
            "ko" -> OcrScriptMode.KOREAN
            "zh", "zh-cn" -> OcrScriptMode.CHINESE
            "hi" -> OcrScriptMode.DEVANAGARI
            else -> OcrScriptMode.LATIN
        }
    }

    private fun createRecognizer(mode: OcrScriptMode) = when (mode) {
        OcrScriptMode.LATIN ->
            TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
        OcrScriptMode.JAPANESE ->
            TextRecognition.getClient(JapaneseTextRecognizerOptions.Builder().build())
        OcrScriptMode.KOREAN ->
            TextRecognition.getClient(KoreanTextRecognizerOptions.Builder().build())
        OcrScriptMode.CHINESE ->
            TextRecognition.getClient(ChineseTextRecognizerOptions.Builder().build())
        OcrScriptMode.DEVANAGARI ->
            TextRecognition.getClient(DevanagariTextRecognizerOptions.Builder().build())
    }
}
