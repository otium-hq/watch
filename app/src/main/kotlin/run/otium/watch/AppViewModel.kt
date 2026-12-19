package run.otium.watch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Owns [AppState] for [AppScreen].
 *
 * @param sensorSource source that produces each reading
 * @param dispatcher dispatcher that runs captures
 */
class AppViewModel(
    private val sensorSource: SensorSource,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
) : ViewModel() {
    private val mutableState = MutableStateFlow(AppState(sourceName = sensorSource.displayName))
    val state: StateFlow<AppState> = mutableState.asStateFlow()

    fun capture() {
        if (mutableState.value.isCapturing) return
        mutableState.update { it.copy(isCapturing = true) }
        viewModelScope.launch(dispatcher) {
            val reading = sensorSource.capture()
            mutableState.update { it.copy(reading = reading, isCapturing = false) }
        }
    }
}
