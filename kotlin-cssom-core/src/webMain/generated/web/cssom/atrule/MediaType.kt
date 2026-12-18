// Automatically generated - do not modify!

package web.cssom.atrule

import js.reflect.unsafeCast
import js.union.JsUnion
import web.cssom.MediaQuery

@JsUnion
sealed /* union */
external interface MediaType : MediaQuery

inline val MediaType.Companion.all: MediaType
    get() = unsafeCast("all")

inline val MediaType.Companion.print: MediaType
    get() = unsafeCast("print")

inline val MediaType.Companion.screen: MediaType
    get() = unsafeCast("screen")
