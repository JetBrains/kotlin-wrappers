// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface WhiteSpaceCollapse

inline val WhiteSpaceCollapse.Companion.breakSpaces: WhiteSpaceCollapse
    get() = unsafeCast("break-spaces")

inline val WhiteSpaceCollapse.Companion.collapse: WhiteSpaceCollapse
    get() = unsafeCast("collapse")

inline val WhiteSpaceCollapse.Companion.preserve: WhiteSpaceCollapse
    get() = unsafeCast("preserve")

inline val WhiteSpaceCollapse.Companion.preserveBreaks: WhiteSpaceCollapse
    get() = unsafeCast("preserve-breaks")

inline val WhiteSpaceCollapse.Companion.preserveSpaces: WhiteSpaceCollapse
    get() = unsafeCast("preserve-spaces")
