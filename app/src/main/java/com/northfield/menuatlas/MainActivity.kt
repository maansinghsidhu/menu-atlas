package com.northfield.menuatlas

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.northfield.menuatlas.ui.MenuAtlasAppRoot
import com.northfield.menuatlas.ui.MenuAtlasViewModel
import com.northfield.menuatlas.ui.theme.MenuAtlasTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MenuAtlasViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        handleLaunchIntent(intent)

        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val lifecycleOwner = LocalLifecycleOwner.current

            DisposableEffect(lifecycleOwner) {
                val observer = LifecycleEventObserver { _, event ->
                    if (event == Lifecycle.Event.ON_RESUME) {
                        viewModel.session.onHostResume()
                    }
                }
                lifecycleOwner.lifecycle.addObserver(observer)
                onDispose {
                    lifecycleOwner.lifecycle.removeObserver(observer)
                }
            }

            MenuAtlasTheme(
                themePreference = uiState.preferences.themePreference,
                useDynamicColor = uiState.preferences.useDynamicColor,
            ) {
                MenuAtlasAppRoot(
                    uiState = uiState,
                    viewModel = viewModel,
                )
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleLaunchIntent(intent)
    }

    private fun handleLaunchIntent(launchIntent: Intent?) {
        if (launchIntent?.action == ACTION_SHOW_CHEF_CARD) {
            viewModel.openFullScreenChefCard(true)
        }
    }

    companion object {
        const val ACTION_SHOW_CHEF_CARD = "com.northfield.menuatlas.action.SHOW_CHEF_CARD"
    }
}
