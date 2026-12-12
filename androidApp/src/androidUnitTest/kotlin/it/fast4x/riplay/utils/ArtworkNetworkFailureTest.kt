package it.fast4x.riplay.utils

import java.io.IOException
import java.net.UnknownHostException
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ArtworkNetworkFailureTest {
    @Test
    fun detectsDnsFailuresThroughWrappedCauses() {
        val error = IOException("Image request failed", UnknownHostException("yt3.googleusercontent.com"))

        assertTrue(error.containsUnknownHostException())
    }

    @Test
    fun doesNotClassifyUnrelatedFailuresAsDnsErrors() {
        assertFalse(IOException("Image request timed out").containsUnknownHostException())
    }
}
