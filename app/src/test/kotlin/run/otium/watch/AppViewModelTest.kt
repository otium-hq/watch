package run.otium.watch

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.assertj.core.api.Assertions.assertThat
import org.junit.Test
import java.time.Instant

@OptIn(ExperimentalCoroutinesApi::class)
class AppViewModelTest {
    @Test
    fun `capture stores the reading from the sensor source`() = runTest {
        // arrange
        val dispatcher = StandardTestDispatcher(testScheduler)
        Dispatchers.setMain(dispatcher)
        try {
            val expected = WatchReading(66, 41.5, Instant.parse("2026-12-18T12:00:00Z"))
            val viewModel = AppViewModel(sensorSource = FakeSensorSource(expected), dispatcher = dispatcher)
            // act
            viewModel.capture()
            advanceUntilIdle()
            // assert
            assertThat(viewModel.state.value.reading).isEqualTo(expected)
            assertThat(viewModel.state.value.isCapturing).isFalse()
            assertThat(viewModel.state.value.sourceName).isEqualTo("Fake sensor")
        } finally {
            Dispatchers.resetMain()
        }
    }

    private class FakeSensorSource(
        private val reading: WatchReading,
    ) : SensorSource {
        override val displayName: String = "Fake sensor"

        override suspend fun capture(): WatchReading = reading
    }
}
