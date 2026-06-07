package com.test.minicashier

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.test.minicashier.ui.navigation.AppNavigation
import com.test.minicashier.ui.theme.MiniCashierTheme
import com.test.minicashier.utils.SharedPrefsManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var prefsManager: SharedPrefsManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiniCashierTheme {
                AppNavigation(prefsManager = prefsManager)
            }
        }
    }
}