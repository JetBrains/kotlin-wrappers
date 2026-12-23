// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Identifies a single geometry texture supported by `createGeometryRendererTask`. */

@JsUnion
sealed /* union */
external interface GeometryTextureType

inline val GeometryTextureType.Companion.IRRADIANCE: GeometryTextureType
    get() = unsafeCast(0)

inline val GeometryTextureType.Companion.WORLD_POSITION: GeometryTextureType
    get() = unsafeCast(1)

inline val GeometryTextureType.Companion.LOCAL_POSITION: GeometryTextureType
    get() = unsafeCast(2)

inline val GeometryTextureType.Companion.REFLECTIVITY: GeometryTextureType
    get() = unsafeCast(3)

inline val GeometryTextureType.Companion.VIEW_DEPTH: GeometryTextureType
    get() = unsafeCast(4)

inline val GeometryTextureType.Companion.NORMALIZED_VIEW_DEPTH: GeometryTextureType
    get() = unsafeCast(5)

inline val GeometryTextureType.Companion.SCREENSPACE_DEPTH: GeometryTextureType
    get() = unsafeCast(6)

inline val GeometryTextureType.Companion.VIEW_NORMAL: GeometryTextureType
    get() = unsafeCast(7)

inline val GeometryTextureType.Companion.WORLD_NORMAL: GeometryTextureType
    get() = unsafeCast(8)

inline val GeometryTextureType.Companion.ALBEDO: GeometryTextureType
    get() = unsafeCast(9)

inline val GeometryTextureType.Companion.LINEAR_VELOCITY: GeometryTextureType
    get() = unsafeCast(10)

inline val GeometryTextureType.Companion.MESH_BLEND_TAG: GeometryTextureType
    get() = unsafeCast(11)

