// Automatically generated - do not modify!

package web.html

import js.promise.await
import web.errors.DOMExceptionType.*
import web.errors.JsThrows
import web.errors.QuotaExceededError
import web.mediaencrypted.MediaKeys

/**
 * The HTMLMediaElement **`play()`** method attempts to begin playback of the media. It returns a Promise which is resolved when playback has been successfully started.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/HTMLMediaElement/play)
 */
@JsThrows(NotAllowedError::class)
@JsThrows(NotSupportedError::class)
suspend inline fun HTMLMediaElement.play() {
    playAsync().await()
}

/**
 * The **`setMediaKeys()`** method of the HTMLMediaElement interface sets the MediaKeys that will be used to decrypt media during playback.
 * Available only in secure contexts.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/HTMLMediaElement/setMediaKeys)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotSupportedError::class)
@JsThrows.Typed(QuotaExceededError::class)
suspend inline fun HTMLMediaElement.setMediaKeys(mediaKeys: MediaKeys?) {
    setMediaKeysAsync(
        mediaKeys = mediaKeys,
    ).await()
}

/**
 * The **`setSinkId()`** method of the HTMLMediaElement interface sets the ID of the audio device to use for output and returns a Promise.
 * Available only in secure contexts.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/HTMLMediaElement/setSinkId)
 */
@JsThrows(AbortError::class)
@JsThrows(NotAllowedError::class)
@JsThrows(NotFoundError::class)
suspend inline fun HTMLMediaElement.setSinkId(sinkId: String) {
    setSinkIdAsync(
        sinkId = sinkId,
    ).await()
}
