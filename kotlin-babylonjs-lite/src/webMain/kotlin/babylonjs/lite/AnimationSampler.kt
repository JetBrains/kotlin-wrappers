// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Parsed keyframe sampler — times + values + interpolation. */

@JsPlainObject
external interface AnimationSampler {
    /** Keyframe timestamps in seconds (monotonically increasing). */

    val input: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>

    /** Keyframe output values (vec3/quat/scalar packed sequentially).
     *  For CUBICSPLINE: [inTangent, value, outTangent] per keyframe. */

    val output: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val interpolation: InterpMode
}
