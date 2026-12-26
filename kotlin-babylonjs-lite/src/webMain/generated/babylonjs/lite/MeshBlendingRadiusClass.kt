// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Radius class encoded in the high two bits of a mesh-blending tag. */

@JsUnion
sealed /* union */
external interface MeshBlendingRadiusClass

inline val MeshBlendingRadiusClass.Companion.Small: MeshBlendingRadiusClass
    get() = unsafeCast(0)

inline val MeshBlendingRadiusClass.Companion.Medium: MeshBlendingRadiusClass
    get() = unsafeCast(1)

inline val MeshBlendingRadiusClass.Companion.Large: MeshBlendingRadiusClass
    get() = unsafeCast(2)

inline val MeshBlendingRadiusClass.Companion.ExtraLarge: MeshBlendingRadiusClass
    get() = unsafeCast(3)

