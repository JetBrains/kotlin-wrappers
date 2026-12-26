// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** CPU-side data backing a thin-instanced mesh: world matrices, optional colors, and GPU sync state. */

@JsPlainObject
external interface ThinInstanceData {
    /** CPU-side instance world matrices (16 floats per instance). Storage may
     *  be Float32Array (default) or Float64Array (after an HPM engine is
     *  constructed; the caller built the slab via `allocateMat4()`). The GPU
     *  upload path in thin-instance-gpu.ts handles both (REQ-API-3, D5). */

    var matrices: JsAny /* Float32Array | Float64Array */

    /** Active instance count. */

    var count: Double

    /** Optional per-instance RGBA colors (4 floats per instance). */

    var colors: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)?
}
