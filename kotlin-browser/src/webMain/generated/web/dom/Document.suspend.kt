// Automatically generated - do not modify!

package web.dom

import js.promise.await
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.DOMExceptionType.NotAllowedError
import web.errors.JsThrows

/**
 * The Document method **`exitFullscreen()`** requests that the element on this document which is currently being presented in fullscreen mode be taken out of fullscreen mode, restoring the previous state of the screen. This usually reverses the effects of a previous call to Element.requestFullscreen().
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Document/exitFullscreen)
 */
suspend inline fun Document.exitFullscreen() {
    exitFullscreenAsync().await()
}

/**
 * The **`exitPictureInPicture()`** method of the Document interface requests that a video contained in this document, which is currently floating, be taken out of picture-in-picture mode.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Document/exitPictureInPicture)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun Document.exitPictureInPicture() {
    exitPictureInPictureAsync().await()
}

/**
 * The **`hasStorageAccess()`** method of the Document interface returns a Promise that resolves with a boolean value indicating whether the document has access to third-party, unpartitioned cookies.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Document/hasStorageAccess)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun Document.hasStorageAccess(): Boolean {
    return hasStorageAccessAsync().await().toBoolean()
}

/**
 * The **`requestStorageAccess()`** method of the Document interface allows content loaded in a third-party context (i.e., embedded in an <iframe>) to request access to third-party cookies and unpartitioned state. This is relevant to user agents that, by default, block access to third-party, unpartitioned cookies to improve privacy (e.g., to prevent tracking), and is part of the Storage Access API.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Document/requestStorageAccess)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
suspend inline fun Document.requestStorageAccess() {
    requestStorageAccessAsync().await()
}
