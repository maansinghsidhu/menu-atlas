package com.northfield.menuatlas.widget

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.northfield.menuatlas.MainActivity
import com.northfield.menuatlas.MenuAtlasApp
import com.northfield.menuatlas.R
import com.northfield.menuatlas.domain.engine.TravelCardPhrasebook
import com.northfield.menuatlas.domain.model.AllergenType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MenuAtlasGlanceWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = MenuAtlasGlanceWidget()
}

class MenuAtlasGlanceWidget : GlanceAppWidget() {

    override suspend fun provideGlance(
        context: Context,
        id: GlanceId,
    ) {
        val summary = loadActiveChefSummary(context)
        provideContent {
            GlanceTheme {
                WidgetCardContent(
                    context = context,
                    headline = summary.first,
                    allergensLine = summary.second,
                )
            }
        }
    }

    private suspend fun loadActiveChefSummary(context: Context): Pair<String, String> {
        return withContext(Dispatchers.IO) {
            val app = context.applicationContext as? MenuAtlasApp
            if (app == null) {
                return@withContext (
                    context.getString(R.string.widget_name) to
                        context.getString(R.string.widget_tap_to_show)
                    )
            }
            val prefs = app.container.preferencesRepository.getSnapshot()
            val profiles = app.container.database.profileDao().getAllOnce()
            val active = profiles.firstOrNull { it.id == prefs.activeProfileId }
                ?: profiles.firstOrNull()

            if (active == null) {
                val defaultPayload = TravelCardPhrasebook.buildChefCard(
                    travelerName = "Traveler",
                    languageCode = prefs.targetLanguageCode,
                    activeAllergens = setOf(AllergenType.PEANUTS, AllergenType.TREE_NUTS),
                    customTriggers = emptyList(),
                )
                return@withContext (
                    defaultPayload.emergencyHeadline to
                        defaultPayload.translatedAllergens.joinToString(" · ") { it.second }
                    )
            }

            val allergenSet = active.activeAllergensCsv
                .split(",")
                .mapNotNull { token -> runCatching { AllergenType.valueOf(token.trim()) }.getOrNull() }
                .toSet()

            val payload = TravelCardPhrasebook.buildChefCard(
                travelerName = active.name,
                languageCode = prefs.targetLanguageCode,
                activeAllergens = allergenSet,
                customTriggers = emptyList(),
            )
            val line = if (payload.translatedAllergens.isEmpty()) {
                context.getString(R.string.widget_no_allergens)
            } else {
                payload.translatedAllergens.take(4).joinToString(" · ") { it.second }
            }
            "${payload.travelerName} · ${payload.language.nativeName}" to line
        }
    }

    @Composable
    private fun WidgetCardContent(
        context: Context,
        headline: String,
        allergensLine: String,
    ) {
        val launchIntent = Intent(context, MainActivity::class.java).apply {
            action = MainActivity.ACTION_SHOW_CHEF_CARD
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        Column(
            modifier = GlanceModifier
                .fillMaxSize()
                .background(ColorProvider(Color(0xFFFDFBF7)))
                .clickable(actionStartActivity(launchIntent))
                .padding(14.dp),
            verticalAlignment = Alignment.Vertical.CenterVertically,
        ) {
            Row(modifier = GlanceModifier.fillMaxWidth()) {
                Text(
                    text = context.getString(R.string.widget_name).uppercase(),
                    style = TextStyle(
                        color = ColorProvider(Color(0xFFB91C1C)),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                )
            }
            Spacer(modifier = GlanceModifier.height(4.dp))
            Text(
                text = headline,
                maxLines = 2,
                style = TextStyle(
                    color = ColorProvider(Color(0xFF1C1712)),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                ),
            )
            Spacer(modifier = GlanceModifier.height(4.dp))
            Text(
                text = allergensLine,
                maxLines = 2,
                style = TextStyle(
                    color = ColorProvider(Color(0xFF9A4600)),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                ),
            )
            Spacer(modifier = GlanceModifier.height(6.dp))
            Text(
                text = context.getString(R.string.widget_tap_to_show),
                style = TextStyle(
                    color = ColorProvider(Color(0xFF15803D)),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                ),
            )
        }
    }

    companion object {
        suspend fun refreshAll(context: Context) {
            runCatching {
                val manager = GlanceAppWidgetManager(context)
                val ids = manager.getGlanceIds(MenuAtlasGlanceWidget::class.java)
                val widget = MenuAtlasGlanceWidget()
                ids.forEach { glanceId ->
                    widget.update(context, glanceId)
                }
            }
        }
    }
}
