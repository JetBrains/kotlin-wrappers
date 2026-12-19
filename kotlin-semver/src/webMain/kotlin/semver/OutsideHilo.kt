package semver

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface OutsideHilo

val OutsideHilo.Companion.greater: OutsideHilo
    get() = unsafeCast(">")

val OutsideHilo.Companion.less: OutsideHilo
    get() = unsafeCast("<")
