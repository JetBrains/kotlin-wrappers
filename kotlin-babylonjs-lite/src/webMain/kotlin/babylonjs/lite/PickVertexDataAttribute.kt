// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Existing regular-mesh vertex buffers a pick-discard rule can project into `PickDiscardInput.vertexData`. */

@JsUnion
sealed /* union */
external interface PickVertexDataAttribute

inline val PickVertexDataAttribute.Companion.normal: PickVertexDataAttribute
    get() = unsafeCast("normal")

inline val PickVertexDataAttribute.Companion.uv: PickVertexDataAttribute
    get() = unsafeCast("uv")

inline val PickVertexDataAttribute.Companion.uv2: PickVertexDataAttribute
    get() = unsafeCast("uv2")

inline val PickVertexDataAttribute.Companion.tangent: PickVertexDataAttribute
    get() = unsafeCast("tangent")

inline val PickVertexDataAttribute.Companion.color: PickVertexDataAttribute
    get() = unsafeCast("color")

