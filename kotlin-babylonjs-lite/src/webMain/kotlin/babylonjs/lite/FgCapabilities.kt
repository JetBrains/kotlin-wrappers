// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Scene-owned capabilities a block may invoke WITHOUT a scene reference.
 *  Provided by the loader/animation subsystem. All optional — Phase 1 ships
 *  none; animation/interpolation blocks (Phase 3) consume these. */

@JsPlainObject
external interface FgCapabilities {
    /** Play an animation group (resolved from a glTF animation index). */

    val playAnimation: ((group: AnimationGroup, opts: FgCapabilities_14) -> Unit)?

    /** Stop a playing animation group. */

    val stopAnimation: ((group: AnimationGroup) -> Unit)?

    /** Halt a playing animation group at a specific frame (glTF `animation/stopAt`). */

    val stopAnimationAt: ((group: AnimationGroup, frame: Double) -> Unit)?

    /** Subscribe to an animation group's end; returns an unsubscribe fn. */

    val onAnimationEnd: ((group: AnimationGroup, cb: () -> Unit) -> () -> Unit)?
}
