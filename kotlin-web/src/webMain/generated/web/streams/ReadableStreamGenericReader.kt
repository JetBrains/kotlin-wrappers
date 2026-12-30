// Automatically generated - do not modify!

package web.streams

import js.errors.JsError
import js.internal.InternalApi
import js.promise.Promise
import js.void.Void

/* mixin */
@SubclassOptInRequired(InternalApi::class)
external interface ReadableStreamGenericReader {
    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ReadableStreamBYOBReader/closed)
     */
    val closed: Promise<Void>

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ReadableStreamBYOBReader/cancel)
     */
    @JsName("cancel")
    fun cancelAsync(reason: JsError? = definedExternally): Promise<Void>
}
