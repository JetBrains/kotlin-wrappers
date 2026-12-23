// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Vertex attribute names a ShaderMaterial can bind. `joints`/`weights` (and `joints1`/`weights1`
 *  for \>4 bones/vertex) are the skinning attributes — bound from the mesh's skeleton/VAT buffers,
 *  letting a custom material do vertex skinning (e.g. baked vertex-animation). */

@JsUnion
sealed /* union */
external interface ShaderAttributeName

inline val ShaderAttributeName.Companion.position: ShaderAttributeName
    get() = unsafeCast("position")

inline val ShaderAttributeName.Companion.normal: ShaderAttributeName
    get() = unsafeCast("normal")

inline val ShaderAttributeName.Companion.uv: ShaderAttributeName
    get() = unsafeCast("uv")

inline val ShaderAttributeName.Companion.uv2: ShaderAttributeName
    get() = unsafeCast("uv2")

inline val ShaderAttributeName.Companion.tangent: ShaderAttributeName
    get() = unsafeCast("tangent")

inline val ShaderAttributeName.Companion.color: ShaderAttributeName
    get() = unsafeCast("color")

inline val ShaderAttributeName.Companion.joints: ShaderAttributeName
    get() = unsafeCast("joints")

inline val ShaderAttributeName.Companion.weights: ShaderAttributeName
    get() = unsafeCast("weights")

inline val ShaderAttributeName.Companion.joints1: ShaderAttributeName
    get() = unsafeCast("joints1")

inline val ShaderAttributeName.Companion.weights1: ShaderAttributeName
    get() = unsafeCast("weights1")

