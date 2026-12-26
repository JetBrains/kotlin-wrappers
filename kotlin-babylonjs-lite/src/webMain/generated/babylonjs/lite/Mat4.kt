// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** 4x4 column-major matrix (16 elements).
 *  Layout matches WebGPU/WGSL mat4x4<f32> memory order. Opaque-by-convention:
 *  callers MUST NOT depend on the underlying storage (Float32Array vs
 *  Float64Array). Internal kernels and uploaders use the `Mat4Storage` view
 *  defined below to access the concrete typed array behind the brand. */

external interface Mat4 {
    val length: Double /* 16 */
    operator fun get(index: Double): Double
}
