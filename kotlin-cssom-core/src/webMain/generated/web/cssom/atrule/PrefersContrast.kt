// Automatically generated - do not modify!

package web.cssom.atrule

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface PrefersContrast

inline val PrefersContrast.Companion.noPreference: PrefersContrast
    get() = unsafeCast("no-preference")

inline val PrefersContrast.Companion.more: PrefersContrast
    get() = unsafeCast("more")

inline val PrefersContrast.Companion.less: PrefersContrast
    get() = unsafeCast("less")

inline val PrefersContrast.Companion.custom: PrefersContrast
    get() = unsafeCast("custom")
