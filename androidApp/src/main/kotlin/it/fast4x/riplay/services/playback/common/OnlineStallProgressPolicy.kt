package it.fast4x.riplay.services.playback.common

const val ONLINE_STALL_MIN_PROGRESS_SECONDS = 1f
const val ONLINE_STALL_POSITION_JUMP_SECONDS = 5f

enum class OnlinePositionProgress {
    NONE,
    FORWARD,
    DISCONTINUITY,
}

fun classifyOnlinePositionProgress(
    previousSecond: Float,
    currentSecond: Float,
    isPlaying: Boolean,
): OnlinePositionProgress {
    if (!previousSecond.isFinite() || !currentSecond.isFinite() || currentSecond < 0f) {
        return OnlinePositionProgress.NONE
    }

    val delta = currentSecond - previousSecond
    return when {
        delta <= -ONLINE_STALL_MIN_PROGRESS_SECONDS ||
            delta >= ONLINE_STALL_POSITION_JUMP_SECONDS -> OnlinePositionProgress.DISCONTINUITY
        isPlaying && delta >= ONLINE_STALL_MIN_PROGRESS_SECONDS -> OnlinePositionProgress.FORWARD
        else -> OnlinePositionProgress.NONE
    }
}
