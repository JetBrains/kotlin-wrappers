// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options describing one animated property track passed to {@link createPropertyAnimationClip}. */

@JsPlainObject
external interface PropertyAnimationTrackOptions {
    val path: String
    val keys: js.array.ReadonlyArray<AnimationKeyframe>
    val frameRate: Double?
    val interpolation: PropertyAnimationInterpolation?
    val quaternion: Boolean?

    /** Optional transform of normalized progress within each non-STEP segment. */

    val easing: AnimationEasing?
}
