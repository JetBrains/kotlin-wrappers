// Automatically generated - do not modify!

package web.serviceworker

import js.promise.await
import web.errors.DOMExceptionType.InvalidAccessError
import web.errors.JsThrows
import web.url.URL

/**
 * The **`focus()`** method of the WindowClient interface gives user input focus to the current client and returns a Promise that resolves to the existing WindowClient.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WindowClient/focus)
 */
@JsThrows(InvalidAccessError::class)
suspend inline fun WindowClient.focus(): WindowClient {
    return focusAsync().await()
}

/**
 * The **`navigate()`** method of the WindowClient interface loads a specified URL into a controlled client page then returns a Promise that resolves to the existing WindowClient.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WindowClient/navigate)
 */
suspend inline fun WindowClient.navigate(url: String): WindowClient? {
    return navigateAsync(
        url = url,
    ).await()
}

/**
 * The **`navigate()`** method of the WindowClient interface loads a specified URL into a controlled client page then returns a Promise that resolves to the existing WindowClient.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WindowClient/navigate)
 */
suspend inline fun WindowClient.navigate(url: URL): WindowClient? {
    return navigateAsync(
        url = url,
    ).await()
}
