// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.Ident

inline fun <T : JsAny> env(
    id: Ident,
): T =
    unsafeCast("env($id)")

inline fun <T : JsAny> env(
    id: Ident,
    fallback: T,
): T =
    unsafeCast("env($id,$fallback)")
