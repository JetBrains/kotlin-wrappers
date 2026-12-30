// Automatically generated - do not modify!

package web.dpip

import js.promise.await
import web.errors.DOMExceptionType.NotAllowedError
import web.errors.DOMExceptionType.NotSupportedError
import web.errors.JsThrows
import web.window.Window

/**
 * The **`requestWindow()`** method of the DocumentPictureInPicture interface opens the Picture-in-Picture window for the current main browsing context. It returns a Promise that fulfills with a Window instance representing the browsing context inside the Picture-in-Picture window.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/DocumentPictureInPicture/requestWindow)
 */
@JsThrows(NotAllowedError::class)
@JsThrows(NotSupportedError::class)
suspend inline fun DocumentPictureInPicture.requestWindow(): Window {
    return requestWindowAsync().await()
}

/**
 * The **`requestWindow()`** method of the DocumentPictureInPicture interface opens the Picture-in-Picture window for the current main browsing context. It returns a Promise that fulfills with a Window instance representing the browsing context inside the Picture-in-Picture window.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/DocumentPictureInPicture/requestWindow)
 */
@JsThrows(NotAllowedError::class)
@JsThrows(NotSupportedError::class)
suspend inline fun DocumentPictureInPicture.requestWindow(options: DocumentPictureInPictureOptions): Window {
    return requestWindowAsync(
        options = options,
    ).await()
}
