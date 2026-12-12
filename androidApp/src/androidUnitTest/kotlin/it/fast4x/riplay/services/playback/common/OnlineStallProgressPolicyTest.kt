package it.fast4x.riplay.services.playback.common

import kotlin.test.Test
import kotlin.test.assertEquals

class OnlineStallProgressPolicyTest {
    @Test
    fun onlyMeaningfulForwardMovementWhilePlayingCountsAsProgress() {
        assertEquals(
            OnlinePositionProgress.FORWARD,
            classifyOnlinePositionProgress(previousSecond = 10f, currentSecond = 11f, isPlaying = true),
        )
        assertEquals(
            OnlinePositionProgress.NONE,
            classifyOnlinePositionProgress(previousSecond = 10f, currentSecond = 10.8f, isPlaying = true),
        )
        assertEquals(
            OnlinePositionProgress.NONE,
            classifyOnlinePositionProgress(previousSecond = 10f, currentSecond = 12f, isPlaying = false),
        )
    }

    @Test
    fun seeksAndInvalidPositionsRebaseWithoutCountingAsProgress() {
        assertEquals(
            OnlinePositionProgress.DISCONTINUITY,
            classifyOnlinePositionProgress(previousSecond = 10f, currentSecond = 9f, isPlaying = true),
        )
        assertEquals(
            OnlinePositionProgress.DISCONTINUITY,
            classifyOnlinePositionProgress(previousSecond = 10f, currentSecond = 15f, isPlaying = true),
        )
        assertEquals(
            OnlinePositionProgress.NONE,
            classifyOnlinePositionProgress(previousSecond = 10f, currentSecond = Float.NaN, isPlaying = true),
        )
    }
}
