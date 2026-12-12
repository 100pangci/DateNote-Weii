package com.datenote.app.ui.navigation

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.navigationevent.NavigationEvent
import androidx.navigationevent.NavigationEventDispatcher
import androidx.navigationevent.NavigationEventTransitionState

// Navigation Compose 2.9 drives the pop transition for both gestures and button presses.
// Sample the edge when the transition starts and leave seeking and cancellation to NavHost.
internal fun NavigationEventDispatcher?.backMotion(layoutDirection: Int): BackMotion {
    val gesture = this?.transitionState?.value as? NavigationEventTransitionState.InProgress
    return BackMotion(gesture?.latestEvent?.swipeEdge, layoutDirection)
}

internal class BackMotion(edge: Int?, layoutDirection: Int) {
    private val direction = when (edge) {
        NavigationEvent.EDGE_LEFT -> 1
        NavigationEvent.EDGE_RIGHT -> -1
        else -> layoutDirection
    }
    private val predictive = edge == NavigationEvent.EDGE_LEFT || edge == NavigationEvent.EDGE_RIGHT
    private val easing = if (predictive) LinearEasing else LinearOutSlowInEasing

    fun enterOffset(width: Int) = -width / 24 * direction
    fun exitOffset(width: Int) = width / (if (predictive) 8 else 16) * direction

    fun enter() = fadeIn(tween(180, easing = easing)) +
        slideInHorizontally(tween(180, easing = easing), ::enterOffset)

    fun exit() = fadeOut(tween(180, easing = easing)) +
        slideOutHorizontally(tween(180, easing = easing), ::exitOffset)
}
