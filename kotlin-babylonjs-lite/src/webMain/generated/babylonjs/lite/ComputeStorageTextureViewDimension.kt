// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Storage texture view dimensions supported by WGSL. */

@JsUnion
sealed /* union */
external interface ComputeStorageTextureViewDimension

inline val ComputeStorageTextureViewDimension.Companion.x1d: ComputeStorageTextureViewDimension
    get() = unsafeCast("1d")

inline val ComputeStorageTextureViewDimension.Companion.x2d: ComputeStorageTextureViewDimension
    get() = unsafeCast("2d")

inline val ComputeStorageTextureViewDimension.Companion.x2dArray: ComputeStorageTextureViewDimension
    get() = unsafeCast("2d-array")

inline val ComputeStorageTextureViewDimension.Companion.x3d: ComputeStorageTextureViewDimension
    get() = unsafeCast("3d")

