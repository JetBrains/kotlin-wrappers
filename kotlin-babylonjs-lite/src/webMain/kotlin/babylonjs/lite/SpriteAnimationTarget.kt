// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Abstracts the sprite a frame animation drives, decoupling the animation core from each sprite family. */

@JsPlainObject
external interface SpriteAnimationTarget {
    /** Sets the target's current atlas frame. */

    val setFrame: (frame: Double) -> Unit

    /** Optional. Removes the target from its system, used when `removeWhenFinished` is set. */

    val remove: (() -> Unit)?

    /** Optional. Returns `false` when the target no longer exists, stopping the animation. */

    val isAlive: (() -> Boolean)?
}
