// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Connects a morph-target mesh to its GPU weight buffer for per-frame updates. */

@JsPlainObject
external interface MorphBinding {
    /** Node index that owns the morph targets. */

    val nodeIdx: Double

    /** GPU storage buffer written each frame with current weights (header + weights array). */

    val weightsBuffer: web.gpu.GPUBuffer

    /** CPU mirror of the current weights, used by deformation-aware picking. */

    val weights: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>

    /** Number of morph targets. */

    val targetCount: Double
    val runtimeMorphTargets: MorphTargetData?
}
