// Automatically generated - do not modify!

package web.transport

import js.buffer.BufferSource
import js.promise.await
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.JsThrows
import web.streams.WritableStream

/**
 * The **`createBidirectionalStream()`** method of the WebTransport interface asynchronously opens and returns a bidirectional stream.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/createBidirectionalStream)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun WebTransport.createBidirectionalStream(): WebTransportBidirectionalStream {
    return createBidirectionalStreamAsync().await()
}

/**
 * The **`createBidirectionalStream()`** method of the WebTransport interface asynchronously opens and returns a bidirectional stream.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/createBidirectionalStream)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun WebTransport.createBidirectionalStream(options: WebTransportSendStreamOptions): WebTransportBidirectionalStream {
    return createBidirectionalStreamAsync(
        options = options,
    ).await()
}

/**
 * The **`createUnidirectionalStream()`** method of the WebTransport interface asynchronously opens a unidirectional stream.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/createUnidirectionalStream)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun WebTransport.createUnidirectionalStream(): WritableStream<BufferSource> {
    return createUnidirectionalStreamAsync().await()
}

/**
 * The **`createUnidirectionalStream()`** method of the WebTransport interface asynchronously opens a unidirectional stream.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/createUnidirectionalStream)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun WebTransport.createUnidirectionalStream(options: WebTransportSendStreamOptions): WritableStream<BufferSource> {
    return createUnidirectionalStreamAsync(
        options = options,
    ).await()
}

/**
 * The **`getStats()`** method of the WebTransport interface asynchronously returns an object containing HTTP/3 connection statistics.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/getStats)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun WebTransport.getStats(): WebTransportConnectionStats {
    return getStatsAsync().await()
}
