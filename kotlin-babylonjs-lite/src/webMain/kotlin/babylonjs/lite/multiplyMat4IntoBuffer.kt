// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Multiply `a[i..i+16] * b[j..j+16]` (column-major, same order as `multiplyMat4(a, b)`) into
 * `dst[d..d+16]` without allocating. Every source and the destination may be F32- or F64-backed,
 * and the offsets let all three matrices live inside larger packed buffers.
 *
 * `dst` may alias `a` or `b` when the matching offsets are equal (for example `dst === a, d === i`),
 * so `multiplyMat4IntoBuffer(m, 0, m, 0, other, 0)` updates `m` in place. Partially overlapping
 * ranges are not supported.
 */

external fun multiplyMat4IntoBuffer(
    dst: JsAny, /* Float32Array | Float64Array */
    d: Double,
    a: JsAny, /* Mat4 | Float32Array | Float64Array */
    i: Double,
    b: JsAny, /* Mat4 | Float32Array | Float64Array */
    j: Double,
)
