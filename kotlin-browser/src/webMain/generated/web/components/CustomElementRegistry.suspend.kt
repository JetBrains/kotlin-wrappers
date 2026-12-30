// Automatically generated - do not modify!

package web.components

import js.promise.await
import web.dom.TagName
import web.errors.DOMExceptionType.SyntaxError
import web.errors.JsThrows
import web.html.HTMLElement

/**
 * The **`whenDefined()`** method of the CustomElementRegistry interface returns a Promise that resolves when the named element is defined.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CustomElementRegistry/whenDefined)
 */
@JsThrows(SyntaxError::class)
suspend inline fun <T : HTMLElement> CustomElementRegistry.whenDefined(name: TagName<T>): CustomElementConstructor<T> {
    return whenDefinedAsync(
        name = name,
    ).await()
}
