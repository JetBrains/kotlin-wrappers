// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.PropertyName

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/var)
 */
inline fun <T : JsAny> `var`(
    name: PropertyName<T>,
): T =
    unsafeCast("var($name)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/var)
 */
inline fun <T : JsAny> `var`(
    name: PropertyName<T>,
    fallback: T,
): T =
    unsafeCast("var($name,$fallback)")
