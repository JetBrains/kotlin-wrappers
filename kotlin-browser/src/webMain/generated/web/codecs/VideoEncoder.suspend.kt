// Automatically generated - do not modify!

package web.codecs

import js.promise.await
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.JsThrows

/**
 * The **`flush()`** method of the VideoEncoder interface forces all pending encodes to complete.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/VideoEncoder/flush)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun VideoEncoder.flush() {
    flushAsync().await()
}

/**
 * The **`isConfigSupported()`** static method of the VideoEncoder interface checks if VideoEncoder can be successfully configured with the given config.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/VideoEncoder/isConfigSupported_static)
 */
suspend inline fun VideoEncoder.Companion.isConfigSupported(config: VideoEncoderConfig): VideoEncoderSupport {
    return isConfigSupportedAsync(
        config = config,
    ).await()
}
