package run.otium.watch

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.assertj.core.api.Assertions.assertThat
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import java.time.Instant

@RunWith(RobolectricTestRunner::class)
class AppScreenTest {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun `screen shows the latest heart rate and hrv`() {
        // arrange
        val state =
            AppState(
                sourceName = "Demo source · simulated",
                reading =
                WatchReading(
                    heartRateBpm = 64,
                    hrvMs = 42.5,
                    capturedAt = Instant.parse("2026-12-18T12:00:00Z"),
                ),
            )
        // act
        compose.setContent { AppScreen(state = state, onCapture = {}) }
        // assert
        compose.onNodeWithText("64").assertIsDisplayed()
        compose.onNodeWithText("bpm").assertIsDisplayed()
        compose.onNodeWithText("HRV 42.5 ms").assertIsDisplayed()
        compose.onNodeWithText("Demo source · simulated").assertIsDisplayed()
    }

    @Test
    fun `screen asks for a reading before one exists`() {
        // arrange
        val state = AppState(sourceName = "Demo source · simulated")
        // act
        compose.setContent { AppScreen(state = state, onCapture = {}) }
        // assert
        compose.onNodeWithText("No reading yet").assertIsDisplayed()
    }

    @Test
    fun `button triggers capture`() {
        // arrange
        var captures = 0
        compose.setContent {
            AppScreen(state = AppState(sourceName = "Demo"), onCapture = { captures += 1 })
        }
        // act
        compose.onNodeWithText("Simulate").performClick()
        // assert
        assertThat(captures).isEqualTo(1)
    }
}
