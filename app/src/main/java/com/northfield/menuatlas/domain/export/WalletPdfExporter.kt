package com.northfield.menuatlas.domain.export

import android.content.Context
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import com.northfield.menuatlas.domain.model.ChefCardPayload
import java.io.File
import java.io.FileOutputStream

object WalletPdfExporter {

    private const val PAGE_WIDTH = 595
    private const val PAGE_HEIGHT = 842

    fun exportChefCardPack(
        context: Context,
        cards: List<ChefCardPayload>,
    ): File {
        val exportDir = File(context.cacheDir, "exports").apply { mkdirs() }
        val outFile = File(exportDir, "menuatlas_wallet_allergen_pack.pdf")

        val document = PdfDocument()
        try {
            val pages = cards.ifEmpty { return outFile }.chunked(2)
            pages.forEachIndexed { pageIndex, pair ->
                val pageInfo = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageIndex + 1).create()
                val page = document.startPage(pageInfo)
                drawWalletPage(page.canvas, pair)
                document.finishPage(page)
            }
            FileOutputStream(outFile).use { stream ->
                document.writeTo(stream)
            }
        } finally {
            document.close()
        }
        return outFile
    }

    private fun drawWalletPage(
        canvas: android.graphics.Canvas,
        cardsOnPage: List<ChefCardPayload>,
    ) {
        val bgPaint = Paint().apply { color = Color.parseColor("#FDFBF7") }
        val borderPaint = Paint().apply {
            color = Color.parseColor("#9A4600")
            style = Paint.Style.STROKE
            strokeWidth = 3f
        }
        val titlePaint = Paint().apply {
            color = Color.parseColor("#B91C1C")
            textSize = 15f
            isFakeBoldText = true
        }
        val bodyPaint = Paint().apply {
            color = Color.parseColor("#1C1712")
            textSize = 11.5f
        }
        val mutedPaint = Paint().apply {
            color = Color.parseColor("#4B4035")
            textSize = 10f
        }

        canvas.drawRect(0f, 0f, PAGE_WIDTH.toFloat(), PAGE_HEIGHT.toFloat(), bgPaint)

        cardsOnPage.forEachIndexed { idx, card ->
            val top = 36f + idx * 390f
            val left = 36f
            val right = PAGE_WIDTH - 36f
            val bottom = top + 360f
            canvas.drawRect(left, top, right, bottom, borderPaint)

            var y = top + 28f
            canvas.drawText(
                "MenuAtlas · ${card.travelerName} (${card.language.nativeName})",
                left + 16f,
                y,
                mutedPaint,
            )
            y += 22f
            canvas.drawText(card.emergencyHeadline.take(64), left + 16f, y, titlePaint)
            y += 20f
            canvas.drawText(card.severeWarningLine.take(78), left + 16f, y, bodyPaint)
            y += 24f

            card.translatedAllergens.take(8).forEach { (allergen, localized) ->
                canvas.drawText("• [${allergen.code}] $localized", left + 20f, y, bodyPaint)
                y += 18f
            }
            if (card.customTriggers.isNotEmpty()) {
                canvas.drawText(
                    "• Extra: ${card.customTriggers.joinToString(", ").take(64)}",
                    left + 20f,
                    y,
                    mutedPaint,
                )
                y += 18f
            }
            y += 8f
            card.crossContamRules.forEach { rule ->
                canvas.drawText("✓ ${rule.localizedRule.take(74)}", left + 16f, y, mutedPaint)
                y += 16f
            }
        }
    }
}
