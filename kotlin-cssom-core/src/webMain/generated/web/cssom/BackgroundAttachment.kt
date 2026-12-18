// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface BackgroundAttachment

inline val BackgroundAttachment.Companion.fixed: BackgroundAttachment
    get() = unsafeCast("fixed")

inline val BackgroundAttachment.Companion.local: BackgroundAttachment
    get() = unsafeCast("local")

inline val BackgroundAttachment.Companion.scroll: BackgroundAttachment
    get() = unsafeCast("scroll")
