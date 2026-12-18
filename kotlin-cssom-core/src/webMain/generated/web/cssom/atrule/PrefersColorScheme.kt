// Automatically generated - do not modify!

package web.cssom.atrule

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface PrefersColorScheme

inline val PrefersColorScheme.Companion.light: PrefersColorScheme
    get() = unsafeCast("light")

inline val PrefersColorScheme.Companion.dark: PrefersColorScheme
    get() = unsafeCast("dark")
