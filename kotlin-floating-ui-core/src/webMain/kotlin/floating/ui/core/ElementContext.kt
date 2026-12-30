package floating.ui.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ElementContext

inline val ElementContext.Companion.reference: ElementContext
    get() = unsafeCast("reference")

inline val ElementContext.Companion.floating: ElementContext
    get() = unsafeCast("floating")
