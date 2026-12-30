// Automatically generated - do not modify!

package web.codecs

import js.promise.await
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.JsThrows

/**
 * The **`flush()`** method of the AudioDecoder interface returns a Promise that resolves once all pending messages in the queue have been completed.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/AudioDecoder/flush)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun AudioDecoder.flush() {
    flushAsync().await()
}

/**
 * The **`isConfigSupported()`** static method of the AudioDecoder interface checks if the given config is supported (that is, if AudioDecoder objects can be successfully configured with the given config).
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/AudioDecoder/isConfigSupported_static)
 */
suspend inline fun AudioDecoder.Companion.isConfigSupported(config: AudioDecoderConfig): AudioDecoderSupport {
    return isConfigSupportedAsync(
        config = config,
    ).await()
}
