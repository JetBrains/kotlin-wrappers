// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Procedural dust motes lit by a volumetric fog; draws into the fog's scene target. */

external interface VolumetricFogDustTask : Task {
    val fog: VolumetricFog

    /** The fog's scene colour target, which the task adds the motes to (depth-tested, read-only depth). */

    val outputTexture: RenderTarget
    var count: Double
    var radius: Double
    var size: Double
    var intensity: Double
    var drift: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var turbulence: Double
    var twinkle: Double
    var timeScale: Double

    /** Animation time, seconds. Advanced by `timeScale ×` the frame delta (at most 0.1 s) on each execution. */

    var time: Double
}
