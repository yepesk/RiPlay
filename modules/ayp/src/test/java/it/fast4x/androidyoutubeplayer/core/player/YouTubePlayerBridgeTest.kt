package it.fast4x.androidyoutubeplayer.core.player

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class YouTubePlayerBridgeTest {
  @Test
  fun loadedFractionIgnoresNullAndInvalidValues() {
    assertNull(parseVideoLoadedFraction(null))
    assertNull(parseVideoLoadedFraction("not-a-number"))
    assertNull(parseVideoLoadedFraction("NaN"))
    assertNull(parseVideoLoadedFraction("1.1"))
  }

  @Test
  fun loadedFractionAcceptsValidYouTubeValues() {
    assertEquals(0f, parseVideoLoadedFraction("0"))
    assertEquals(0.75f, parseVideoLoadedFraction("0.75"))
    assertEquals(1f, parseVideoLoadedFraction("1"))
  }
}
