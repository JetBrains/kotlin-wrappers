// Automatically generated - do not modify!

package web.dom

import js.promise.await
import web.errors.DOMExceptionType.NotSupportedError
import web.errors.JsThrows
import web.fullscreen.FullscreenOptions

/**
 * The **`requestFullscreen()`** method of the Element interface issues an asynchronous request to display the element in fullscreen mode.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Element/requestFullscreen)
 */
@JsThrows(NotSupportedError::class)
suspend inline fun Element.requestFullscreen() {
    requestFullscreenAsync().await()
}

/**
 * The **`requestFullscreen()`** method of the Element interface issues an asynchronous request to display the element in fullscreen mode.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Element/requestFullscreen)
 */
@JsThrows(NotSupportedError::class)
suspend inline fun Element.requestFullscreen(options: FullscreenOptions) {
    requestFullscreenAsync(
        options = options,
    ).await()
}

/**
 * The **`requestPointerLock()`** method of the Element interface lets you asynchronously ask for the pointer to be locked on the given element.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Element/requestPointerLock)
 */
suspend inline fun Element.requestPointerLock() {
    requestPointerLockAsync().await()
}

/**
 * The **`requestPointerLock()`** method of the Element interface lets you asynchronously ask for the pointer to be locked on the given element.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Element/requestPointerLock)
 */
suspend inline fun Element.requestPointerLock(options: PointerLockOptions) {
    requestPointerLockAsync(
        options = options,
    ).await()
}
