package react.dom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface PreinitAs

inline val PreinitAs.Companion.script: PreinitAs
    get() = unsafeCast("script")

inline val PreinitAs.Companion.style: PreinitAs
    get() = unsafeCast("style")
