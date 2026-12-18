// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ImageRendering

inline val ImageRendering.Companion.crispEdges: ImageRendering
    get() = unsafeCast("crisp-edges")

inline val ImageRendering.Companion.pixelated: ImageRendering
    get() = unsafeCast("pixelated")

inline val ImageRendering.Companion.smooth: ImageRendering
    get() = unsafeCast("smooth")
