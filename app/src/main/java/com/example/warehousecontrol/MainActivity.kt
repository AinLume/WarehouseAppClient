package com.example.warehousecontrol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.warehousecontrol.data.preferences.ThemeManager
import com.example.warehousecontrol.data.preferences.ThemeMode
import com.example.warehousecontrol.presentation.navigation.AppNavGraph
import com.example.warehousecontrol.presentation.theme.WarehouseControlTheme

class MainActivity : ComponentActivity() {

    private lateinit var themeManager: ThemeManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        themeManager = ThemeManager(this)

        setContent {
            var themeMode by remember { mutableStateOf(themeManager.getThemeMode()) }

            val darkTheme = when (themeMode) {
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
                ThemeMode.SYSTEM -> followsSystemTheme()
            }

            WarehouseControlTheme(darkTheme = darkTheme) {
                AppNavGraph(
                    onThemeChanged = { newMode ->
                        themeMode = newMode
                        themeManager.setThemeMode(newMode)
                    }
                )
            }
        }
    }

    private fun followsSystemTheme(): Boolean {
        val nightMode = resources.configuration.uiMode and android.content.res.Configuration.UI_MODE_NIGHT_MASK
        return nightMode == android.content.res.Configuration.UI_MODE_NIGHT_YES
    }
}
