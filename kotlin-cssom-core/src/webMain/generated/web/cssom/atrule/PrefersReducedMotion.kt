// Automatically generated - do not modify!

package web.cssom.atrule

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface PrefersReducedMotion

inline val PrefersReducedMotion.Companion.noPreference: PrefersReducedMotion
    get() = unsafeCast("no-preference")

inline val PrefersReducedMotion.Companion.reduce: PrefersReducedMotion
    get() = unsafeCast("reduce")
