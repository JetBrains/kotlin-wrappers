// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Write the inverse of `input` into `result` without allocating, and return whether it succeeded.
 *
 * Returns `false` when `input` is singular relative to its own magnitude or when the inverse is not
 * finite. On `false`, the contents of `result` are unspecified; keep a copy if you need a fallback.
 * `result` may alias `input` for an in-place inverse.
 *
 * Precision: the determinant is computed in double precision without rescaling, so small-scale
 * matrices invert only while it stays representable (a diagonal `1e-4 * I` inverts; `1e-100 * I`
 * reports `false` even though its inverse fits in Float64). Success is judged on the
 * double-precision inverse before it is stored, so writing a Float64 input into Float32 `result`
 * storage can underflow or overflow at extreme scales (for example `1e46 * I` stores zeros and
 * still returns `true`). Use Float64 `result` storage when such scales matter.
 */

external fun tryInvertMat4ToRef(
    input: JsAny, /* Mat4 | Float32Array | Float64Array */
    result: JsAny, /* Float32Array | Float64Array */
): Boolean
