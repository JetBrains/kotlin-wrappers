// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.Content
import web.cssom.Ident
import web.cssom.PropertyName
import web.cssom.Url

inline fun attr(
    name: String,
): Content =
    unsafeCast("attr($name)")

inline fun <T : JsAny> env(
    id: Ident,
): T =
    unsafeCast("env($id)")

inline fun <T : JsAny> env(
    id: Ident,
    fallback: T,
): T =
    unsafeCast("env($id,$fallback)")

inline fun url(
    value: String,
): Url =
    unsafeCast("url($value)")

inline fun <T : JsAny> `var`(
    name: PropertyName<T>,
): T =
    unsafeCast("var($name)")

inline fun <T : JsAny> `var`(
    name: PropertyName<T>,
    fallback: T,
): T =
    unsafeCast("var($name,$fallback)")
