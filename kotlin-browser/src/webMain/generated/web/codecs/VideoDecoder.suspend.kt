// Automatically generated - do not modify!

package web.codecs

import js.promise.await
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.JsThrows

/**
 * The **`flush()`** method of the VideoDecoder interface returns a Promise that resolves once all pending messages in the queue have been completed.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/VideoDecoder/flush)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun VideoDecoder.flush() {
    flushAsync().await()
}

/**
 * The **`isConfigSupported()`** static method of the VideoDecoder interface checks if the given config is supported (that is, if VideoDecoder objects can be successfully configured with the given config).
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/VideoDecoder/isConfigSupported_static)
 */
suspend inline fun VideoDecoder.Companion.isConfigSupported(config: VideoDecoderConfig): VideoDecoderSupport {
    return isConfigSupportedAsync(
        config = config,
    ).await()
}
