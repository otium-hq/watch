package run.otium.watch

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

private const val TAG = "MainActivity"

/** Entry point: wires [AppViewModel] state into [AppScreen]. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(TAG, "started, logLevel=${BuildConfig.LOG_LEVEL}")
        setContent {
            WatchTheme {
                // Seam: pass the Samsung Health Sensor SDK source here once the Galaxy Watch arrives.
                val viewModel = viewModel { AppViewModel(sensorSource = DemoSensorSource()) }
                val state by viewModel.state.collectAsState()
                AppScreen(state = state, onCapture = viewModel::capture)
            }
        }
    }
}
