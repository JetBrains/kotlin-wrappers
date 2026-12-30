// Automatically generated - do not modify!

package web.remoteplayback

import js.numbers.JsNumbers.toKotlinInt
import js.promise.await
import web.errors.DOMExceptionType.*
import web.errors.JsThrows

/**
 * The **`cancelWatchAvailability()`** method of the RemotePlayback interface cancels the request to watch for one or all available devices.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RemotePlayback/cancelWatchAvailability)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotFoundError::class)
suspend inline fun RemotePlayback.cancelWatchAvailability() {
    cancelWatchAvailabilityAsync().await()
}

/**
 * The **`cancelWatchAvailability()`** method of the RemotePlayback interface cancels the request to watch for one or all available devices.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RemotePlayback/cancelWatchAvailability)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotFoundError::class)
suspend inline fun RemotePlayback.cancelWatchAvailability(id: Int) {
    cancelWatchAvailabilityAsync(
        id = id,
    ).await()
}

/**
 * The **`prompt()`** method of the RemotePlayback interface prompts the user to select an available remote playback device and give permission for the current media to be played using that device.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RemotePlayback/prompt)
 */
@JsThrows(InvalidAccessError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
@JsThrows(NotFoundError::class)
@JsThrows(NotSupportedError::class)
@JsThrows(OperationError::class)
suspend inline fun RemotePlayback.prompt() {
    promptAsync().await()
}

/**
 * The **`watchAvailability()`** method of the RemotePlayback interface watches the list of available remote playback devices and returns a Promise that resolves with the callbackId of a remote playback device.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RemotePlayback/watchAvailability)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotSupportedError::class)
suspend inline fun RemotePlayback.watchAvailability(noinline callback: RemotePlaybackAvailabilityCallback): Int {
    return watchAvailabilityAsync(
        callback = callback,
    ).await().toKotlinInt()
}
