package com.app.testpulse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.app.testpulse.ui.theme.AppTheme
import com.app.testpulse.updater.AppUpdateManager
import com.app.testpulse.updater.AutoUpdateDialog

class MainActivity : ComponentActivity() {

    private val enableUpdater: Boolean = "true".trim().equals("true", ignoreCase = true)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        if (enableUpdater) {
            AppUpdateManager.checkForUpdatesOnLaunch(this)
        }

        setContent {
            AppTheme {
                val updateState by AppUpdateManager.state.collectAsState()

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Scaffold { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Testpulse",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }

                    if (enableUpdater && updateState.shouldShowAutoUpdateDialog) {
                        AutoUpdateDialog(
                            state = updateState,
                            onDismiss = { AppUpdateManager.dismissAutoUpdateDialog() }
                        )
                    }
                }
            }
        }
    }
}
