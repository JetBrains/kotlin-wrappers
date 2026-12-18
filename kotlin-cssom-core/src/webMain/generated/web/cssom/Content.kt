// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Content

inline val Content.Companion.closeQuote: Content
    get() = unsafeCast("close-quote")

inline val Content.Companion.noCloseQuote: Content
    get() = unsafeCast("no-close-quote")

inline val Content.Companion.noOpenQuote: Content
    get() = unsafeCast("no-open-quote")

inline val Content.Companion.openQuote: Content
    get() = unsafeCast("open-quote")
