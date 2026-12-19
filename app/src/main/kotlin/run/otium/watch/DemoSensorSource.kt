package run.otium.watch

import java.time.Clock

private const val DEMO_SOURCE_NAME = "Demo source · simulated"
private val DEMO_HEART_RATES_BPM = listOf(62, 68, 71, 65)
private val DEMO_HRV_MS = listOf(42.5, 38.0, 45.2, 40.1)

/**
 * Synthetic sensor source so the demo runs without watch hardware.
 *
 * @param clock time source for each reading's capture timestamp
 */
class DemoSensorSource(
    private val clock: Clock = Clock.systemUTC(),
) : SensorSource {
    override val displayName: String = DEMO_SOURCE_NAME
    private var captureCount: Int = 0

    override suspend fun capture(): WatchReading {
        val index = captureCount % DEMO_HEART_RATES_BPM.size
        captureCount += 1
        return WatchReading(
            heartRateBpm = DEMO_HEART_RATES_BPM[index],
            hrvMs = DEMO_HRV_MS[index],
            capturedAt = clock.instant(),
        )
    }
}
