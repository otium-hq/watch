package run.otium.watch

import kotlinx.coroutines.test.runTest
import org.assertj.core.api.Assertions.assertThat
import org.junit.Test
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset

class DemoSensorSourceTest {
    @Test
    fun `capture cycles through deterministic demo readings`() = runTest {
        // arrange
        val now = Instant.parse("2026-12-18T12:00:00Z")
        val source = DemoSensorSource(Clock.fixed(now, ZoneOffset.UTC))
        // act
        val first = source.capture()
        val second = source.capture()
        // assert
        assertThat(first).isEqualTo(WatchReading(heartRateBpm = 62, hrvMs = 42.5, capturedAt = now))
        assertThat(second).isEqualTo(WatchReading(heartRateBpm = 68, hrvMs = 38.0, capturedAt = now))
    }

    @Test
    fun `display name says the source is simulated`() {
        // arrange
        val source = DemoSensorSource()
        // act
        val actual = source.displayName
        // assert
        assertThat(actual).contains("Demo")
    }
}
