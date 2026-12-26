// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A detached keyframe snapshot, aligned with an entry in `targetedAnimations`. */

@JsPlainObject
external interface AnimationCurveTrack {
    val target: TargetedAnimation

    /** Runtime source that owns the sampler. */

    val source: String /* "gltf" | "property" */

    /** Current sampler mode (`linear`, `step`, or `cubicSpline`). */

    val interpolation: String
    val componentCount: Double
    val quaternion: Boolean

    /** Property-track easing applied by Lite playback. */

    val easing: AnimationEasing?

    /** True when another channel in this glTF clip references the same sampler. */

    val sharedSampler: Boolean
    val keys: js.array.ReadonlyArray<AnimationCurveKey>
}
