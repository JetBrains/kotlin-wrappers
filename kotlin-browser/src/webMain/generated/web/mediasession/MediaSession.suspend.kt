// Automatically generated - do not modify!

package web.mediasession

import js.promise.await

/**
 * The **`setCameraActive()`** method of the MediaSession interface is used to indicate to the user agent whether the user's camera is considered to be active.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaSession/setCameraActive)
 */
suspend inline fun MediaSession.setCameraActive(active: Boolean) {
    setCameraActiveAsync(
        active = active,
    ).await()
}

/**
 * The **`setMicrophoneActive()`** method of the MediaSession interface is used to indicate to the user agent whether the user's microphone is considered to be currently muted.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaSession/setMicrophoneActive)
 */
suspend inline fun MediaSession.setMicrophoneActive(active: Boolean) {
    setMicrophoneActiveAsync(
        active = active,
    ).await()
}
