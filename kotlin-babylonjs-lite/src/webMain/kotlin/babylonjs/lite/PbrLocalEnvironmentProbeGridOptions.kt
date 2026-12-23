// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

external interface PbrLocalEnvironmentProbeGridOptions {
    /** Inclusive world-space minimum corner. */

    val minimum: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** World-space maximum corner. Dimensions are rounded up to whole cells. */

    val maximum: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Uniform voxel edge length. */

    val cellSize: Double
}
