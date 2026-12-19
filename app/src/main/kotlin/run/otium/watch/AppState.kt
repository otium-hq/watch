package run.otium.watch

/** UI state for [AppScreen]: the latest sensor reading from the active source. */
data class AppState(
    val sourceName: String,
    val reading: WatchReading? = null,
    val isCapturing: Boolean = false,
)
