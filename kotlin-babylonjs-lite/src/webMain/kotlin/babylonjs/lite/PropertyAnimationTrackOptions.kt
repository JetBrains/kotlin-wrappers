// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Options describing one animated property track passed to {@link createPropertyAnimationClip}. */

external interface PropertyAnimationTrackOptions {
    val path: String
    val keys: js.array.ReadonlyArray<AnimationKeyframe>
    val frameRate: Double?
    val interpolation: PropertyAnimationInterpolation?
    val quaternion: Boolean?

    /** Optional transform of normalized progress within each non-STEP segment. */

    val easing: AnimationEasing?
}
