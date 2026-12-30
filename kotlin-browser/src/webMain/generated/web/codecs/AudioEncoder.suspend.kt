// Automatically generated - do not modify!

package web.codecs

import js.promise.await
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.JsThrows

/**
 * The **`flush()`** method of the AudioEncoder interface returns a Promise that resolves once all pending messages in the queue have been completed.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/AudioEncoder/flush)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun AudioEncoder.flush() {
    flushAsync().await()
}

/**
 * The **`isConfigSupported()`** static method of the AudioEncoder interface checks if the given config is supported (that is, if AudioEncoder objects can be successfully configured with the given config).
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/AudioEncoder/isConfigSupported_static)
 */
suspend inline fun AudioEncoder.Companion.isConfigSupported(config: AudioEncoderConfig): AudioEncoderSupport {
    return isConfigSupportedAsync(
        config = config,
    ).await()
}
