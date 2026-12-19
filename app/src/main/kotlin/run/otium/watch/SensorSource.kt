package run.otium.watch

import java.time.Instant

/** One derived reading from a sensor capture. */
data class WatchReading(
    val heartRateBpm: Int,
    val hrvMs: Double,
    val capturedAt: Instant,
)

/**
 * Seam for sensor capture: [DemoSensorSource] stands in until the Samsung Health Sensor SDK
 * source arrives.
 */
interface SensorSource {
    /** Shown in the UI so the active source is obvious. */
    val displayName: String

    /** Captures one PPG-derived reading. */
    suspend fun capture(): WatchReading
}
