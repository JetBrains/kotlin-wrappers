// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** One animation clip (may animate many nodes). */

external interface AnimationClip {
    val name: String
    val channels: js.array.ReadonlyArray<AnimationChannel>
    val samplers: js.array.ReadonlyArray<AnimationSampler>

    /** Total playback duration in seconds. */

    val duration: Double

    /** Frame rate used by AnimationGroup goToFrame(); defaults to 60. */

    val frameRate: Double?
}
