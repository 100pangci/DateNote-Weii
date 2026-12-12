package com.datenote.app.ui.navigation

import androidx.navigationevent.NavigationEvent
import org.junit.Assert.assertEquals
import org.junit.Test

class BackMotionTest {
    @Test
    fun swipeEdgeOverridesLayoutDirection() {
        for (layout in listOf(1, -1)) {
            val left = BackMotion(NavigationEvent.EDGE_LEFT, layout)
            val right = BackMotion(NavigationEvent.EDGE_RIGHT, layout)
            assertEquals(-45, left.enterOffset(1080))
            assertEquals(135, left.exitOffset(1080))
            assertEquals(45, right.enterOffset(1080))
            assertEquals(-135, right.exitOffset(1080))
        }
    }

    @Test
    fun regularBackUsesLayoutDirectionAndShorterExit() {
        for (edge in listOf(null, NavigationEvent.EDGE_NONE)) {
            val ltr = BackMotion(edge, 1)
            val rtl = BackMotion(edge, -1)
            assertEquals(-45, ltr.enterOffset(1080))
            assertEquals(67, ltr.exitOffset(1080))
            assertEquals(45, rtl.enterOffset(1080))
            assertEquals(-67, rtl.exitOffset(1080))
        }
    }
}
