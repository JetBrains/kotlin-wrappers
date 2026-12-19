// Automatically generated - do not modify!

package actions.http.client

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Headers

inline val Headers.Companion.Accept: Headers
    get() = unsafeCast("accept")

inline val Headers.Companion.ContentType: Headers
    get() = unsafeCast("content-type")
