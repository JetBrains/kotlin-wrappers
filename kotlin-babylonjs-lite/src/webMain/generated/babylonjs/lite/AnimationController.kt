// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Drives playback of a skeletal/morph animation clip, advancing time and uploading bone matrices each tick. */

external interface AnimationController {
    /** Advance animation by deltaMs and update bone textures. */

    fun tick(deltaMs: Double, engine: EngineContext? = definedExternally)

    /** Current playback time in seconds. */

    var time: Double

    /** True if playing. */

    var playing: Boolean

    /** Playback speed multiplier (default 1). */

    var speedRatio: Double

    /** Whether animation loops (default true). */

    var loop: Boolean
}
