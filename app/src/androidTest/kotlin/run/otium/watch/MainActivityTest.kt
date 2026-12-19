package run.otium.watch

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun launchShowsTheDemo() {
        // arrange: activity launched by the rule
        // act: nothing, launch is the action
        // assert
        compose.onNodeWithText("Demo source · simulated").assertIsDisplayed()
        compose.onNodeWithText("Simulate").assertIsDisplayed()
    }
}
