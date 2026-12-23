// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Scalar types supported by typed compute-uniform writers. */

@JsUnion
sealed /* union */
external interface ComputeUniformScalarType

inline val ComputeUniformScalarType.Companion.f32: ComputeUniformScalarType
    get() = unsafeCast("f32")

inline val ComputeUniformScalarType.Companion.u32: ComputeUniformScalarType
    get() = unsafeCast("u32")

inline val ComputeUniformScalarType.Companion.i32: ComputeUniformScalarType
    get() = unsafeCast("i32")

inline val ComputeUniformScalarType.Companion.f16: ComputeUniformScalarType
    get() = unsafeCast("f16")

