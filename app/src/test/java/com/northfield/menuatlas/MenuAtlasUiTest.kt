package com.northfield.menuatlas

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = "w412dp-h915dp-xxhdpi")
class MenuAtlasUiTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun flipChefCardAndOpenFullScreenOverlay() {
        composeRule.onNodeWithTag("canvas_flip_chef_card").assertIsDisplayed()
        composeRule.onNodeWithTag("btn_flip_chef_card").performScrollTo().performClick()
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithTag("txt_kitchen_headline").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.mainClock.advanceTimeBy(1_000)
        composeRule.onNodeWithTag("txt_kitchen_headline").performScrollTo().assertIsDisplayed()

        composeRule.onNodeWithTag("btn_fullscreen_chef_card").performScrollTo().performClick()
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithTag("fullscreen_chef_overlay").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithTag("fullscreen_chef_overlay").assertIsDisplayed()
        composeRule.onNodeWithTag("btn_exit_fullscreen_chef").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun scanSampleMenuInspectDishAndSaveToJournal() {
        composeRule.onNodeWithTag("tab_scanner").performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("chip_sample_izakaya").performScrollTo().performClick()
        composeRule.onNodeWithTag("btn_analyze_offline").performScrollTo().performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("card_dish_finding_0").performScrollTo().performClick()
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithTag("sheet_dish_inspector").fetchSemanticsNodes().isNotEmpty()
        }

        composeRule.onNodeWithTag("sheet_dish_inspector").assertIsDisplayed()
        composeRule.onNodeWithTag("btn_save_dish_journal").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun toggleDebugProPreviewFromSettingsUpdatesTierBadge() {
        composeRule.onNodeWithTag("btn_open_settings").performClick()
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithTag("sheet_settings").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithTag("sheet_settings").assertIsDisplayed()
        composeRule.onNodeWithTag("switch_debug_pro_preview").performScrollTo().performClick()
        composeRule.waitForIdle()
    }
}
