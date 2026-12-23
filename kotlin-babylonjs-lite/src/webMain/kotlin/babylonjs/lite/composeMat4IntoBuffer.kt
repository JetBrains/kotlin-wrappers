// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Compose translation * rotation (unit quaternion) * scale into `dst[off..off+16]` without
 * allocating. Writes the same 16 values as `composeMat4` and overwrites all of them. `dst` may be
 * F32- or F64-backed.
 */

external fun composeMat4IntoBuffer(
    dst: JsAny, /* Float32Array | Float64Array */
    off: Double,
    tx: Double,
    ty: Double,
    tz: Double,
    qx: Double,
    qy: Double,
    qz: Double,
    qw: Double,
    sx: Double,
    sy: Double,
    sz: Double,
)
