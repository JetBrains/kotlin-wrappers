// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Single animation channel — targets one node property, or an arbitrary
 *  KHR_animation_pointer target resolved at load time to a writer function. */

@JsPlainObject
external interface AnimationChannel {
    val samplerIdx: Double

    /** For standard channels: glTF node index. For `PATH_POINTER`: unused (-1). */

    val nodeIdx: Double
    val path: TargetPath

    /** PATH_POINTER only: invoked per-frame with the interpolated sampler output.
     *  The writer is responsible for applying the value to the runtime target
     *  (node.visible, material factor, camera fov, light color, ...). */

    val pointerWriter: ((output: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>, offset: Double) -> Unit)?

    /** PATH_POINTER only: number of floats per keyframe (1, 3, 4, ...). */

    val pointerArity: Double?

    /** PATH_POINTER only: true when LINEAR interpolation should use quaternion slerp. */

    val pointerQuaternion: Boolean?
}
