// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.PropertyName

inline fun <T : JsAny> `var`(
    name: PropertyName<T>,
): T =
    unsafeCast("var($name)")

inline fun <T : JsAny> `var`(
    name: PropertyName<T>,
    fallback: T,
): T =
    unsafeCast("var($name,$fallback)")
