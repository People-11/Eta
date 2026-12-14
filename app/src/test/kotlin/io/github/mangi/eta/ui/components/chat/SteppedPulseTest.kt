package io.github.mangi.eta.ui.components.chat

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SteppedPulseTest {
    @Test
    fun pulseBreathesFromMinToFullAndBack() {
        assertEquals(0.55f, pulseAlpha(0f, minAlpha = 0.55f), 0.001f)
        assertEquals(1f, pulseAlpha(0.5f, minAlpha = 0.55f), 0.001f)
        assertEquals(pulseAlpha(0.25f, 0.55f), pulseAlpha(0.75f, 0.55f), 0.001f)
        assertTrue(pulseAlpha(0.999f, 0.55f) < 0.56f)
    }

    @Test
    fun phaseOnlyAdvancesWhenFrameCrossesThirtyFpsGrid() {
        val frame120Hz = 1_000_000_000L / 120
        // 120Hz 下每 4 帧换一次值，与刷新率无关地保持约 30fps
        val values = (0 until 120).map { steppedPhase(it * frame120Hz, periodMs = 1_600) }
        val changes = values.zipWithNext().count { (a, b) -> a != b }
        assertEquals(29, changes)
        // 低于 30Hz 时每帧都前进，不会再被分频
        val frame24Hz = 1_000_000_000L / 24
        val slow = (0 until 24).map { steppedPhase(it * frame24Hz, periodMs = 1_600) }
        assertEquals(23, slow.zipWithNext().count { (a, b) -> a != b })
    }
}
