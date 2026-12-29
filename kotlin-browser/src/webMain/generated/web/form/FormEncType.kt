// Automatically generated - do not modify!

package web.form

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface FormEncType

inline val FormEncType.Companion.`application/x-www-form-urlencoded`: FormEncType
    get() = unsafeCast("application/x-www-form-urlencoded")

inline val FormEncType.Companion.`multipart/form-data`: FormEncType
    get() = unsafeCast("multipart/form-data")

inline val FormEncType.Companion.`application/json`: FormEncType
    get() = unsafeCast("application/json")

inline val FormEncType.Companion.`text/plain`: FormEncType
    get() = unsafeCast("text/plain")
