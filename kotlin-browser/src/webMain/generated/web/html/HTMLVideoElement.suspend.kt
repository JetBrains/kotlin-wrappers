// Automatically generated - do not modify!

package web.html

import js.promise.await
import web.errors.DOMExceptionType.*
import web.errors.JsThrows
import web.pip.PictureInPictureWindow

/**
 * The **`requestPictureInPicture()`** method of the HTMLVideoElement interface issues an asynchronous request to display the video in picture-in-picture mode.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/HTMLVideoElement/requestPictureInPicture)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
@JsThrows(NotSupportedError::class)
@JsThrows(SecurityError::class)
suspend inline fun HTMLVideoElement.requestPictureInPicture(): PictureInPictureWindow {
    return requestPictureInPictureAsync().await()
}
