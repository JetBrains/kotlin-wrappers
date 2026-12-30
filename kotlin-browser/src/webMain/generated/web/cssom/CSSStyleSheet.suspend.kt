// Automatically generated - do not modify!

package web.cssom

import js.promise.await
import web.errors.DOMExceptionType.NotAllowedError
import web.errors.JsThrows

/**
 * The **`replace()`** method of the CSSStyleSheet interface asynchronously replaces the content of the stylesheet with the content passed into it. The method returns a promise that resolves with the CSSStyleSheet object.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSStyleSheet/replace)
 */
@JsThrows(NotAllowedError::class)
suspend inline fun CSSStyleSheet.replace(text: String): CSSStyleSheet {
    return replaceAsync(
        text = text,
    ).await()
}
