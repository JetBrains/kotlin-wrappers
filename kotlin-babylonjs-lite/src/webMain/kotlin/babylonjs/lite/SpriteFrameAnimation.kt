// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A single frame-range animation playing on a {@link SpriteAnimationTarget}. */

@JsPlainObject
external interface SpriteFrameAnimation {
    val target: SpriteAnimationTarget
    var from: Double
    var to: Double
    var current: Double
    var loop: Boolean
    var delayMs: Double
    var accumulatedMs: Double
    var animationStarted: Boolean

    /** Optional. Called once when a non-looping animation reaches its last frame. */

    var onEnd: (() -> Unit)?
    var removeWhenFinished: Boolean
}
