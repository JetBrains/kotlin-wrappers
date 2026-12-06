// Automatically generated - do not modify!

package web.transport

import js.buffer.BufferSource
import js.promise.Promise
import js.promise.await
import js.void.Void
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.JsThrows
import web.http.Headers
import web.streams.ReadableStream
import web.streams.WritableStream
import web.url.URL

/**
 * The **`WebTransport`** interface of the WebTransport API provides functionality to enable a user agent to connect to an HTTP/3 server, initiate reliable and unreliable transport in either or both directions, and close the connection once it is no longer needed.
 * Available only in secure contexts.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport)
 */
open external class WebTransport(
    url: String,
    options: WebTransportOptions = definedExternally,
) {
    constructor(
        url: URL,
        options: WebTransportOptions = definedExternally,
    )

    open var anticipatedConcurrentIncomingBidirectionalStreams: Short?
    open var anticipatedConcurrentIncomingUnidirectionalStreams: Short?

    /**
     * The **`closed`** read-only property of the WebTransport interface returns a promise that resolves when the transport is closed.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/closed)
     */
    open val closed: Promise<WebTransportCloseInfo>

    /**
     * The **`congestionControl`** read-only property of the WebTransport interface indicates the application's preference for either high throughput or low-latency when sending data.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/congestionControl)
     */
    open val congestionControl: WebTransportCongestionControl

    /**
     * The **`datagrams`** read-only property of the WebTransport interface returns a WebTransportDatagramDuplexStream instance that can be used to send and receive datagrams — unreliable data transmission.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/datagrams)
     */
    open val datagrams: WebTransportDatagramDuplexStream

    /**
     * The **`draining`** read-only property of the WebTransport interface returns a Promise that fulfills when the server indicates that it would like the transport session to start draining, prior to closing it.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/draining)
     */
    open val draining: Promise<Void>

    /**
     * The **`incomingBidirectionalStreams`** read-only property of the WebTransport interface represents one or more bidirectional streams opened by the server. Returns a ReadableStream of WebTransportBidirectionalStream objects. Each one can be used to reliably read data from the server and write data back to it.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/incomingBidirectionalStreams)
     */
    open val incomingBidirectionalStreams: ReadableStream<WebTransportBidirectionalStream>

    /**
     * The **`incomingUnidirectionalStreams`** read-only property of the WebTransport interface represents one or more unidirectional streams opened by the server. Returns a ReadableStream of WebTransportReceiveStream objects. Each one can be used to reliably read data from the server.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/incomingUnidirectionalStreams)
     */
    open val incomingUnidirectionalStreams: ReadableStream<WebTransportReceiveStream>

    /**
     * The **`protocol`** read-only property of the WebTransport interface returns the application-specific protocol selected by the server.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/protocol)
     */
    open val protocol: String

    /**
     * The **`ready`** read-only property of the WebTransport interface returns a promise that resolves when the transport is ready to use.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/ready)
     */
    open val ready: Promise<Void>

    /**
     * The **`reliability`** read-only property of the WebTransport interface indicates whether the connection supports reliable transports only, or whether it also supports unreliable transports (such as UDP).
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/reliability)
     */
    open val reliability: WebTransportReliabilityMode
    open val responseHeaders: Headers?

    /**
     * The **`close()`** method of the WebTransport interface closes an ongoing WebTransport session.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/close)
     */
    @JsThrows.Typed(WebTransportError::class)
    open fun close(closeInfo: WebTransportCloseInfo = definedExternally)

    /**
     * The **`createBidirectionalStream()`** method of the WebTransport interface asynchronously opens and returns a bidirectional stream.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/createBidirectionalStream)
     */
    @JsThrows(InvalidStateError::class)
    @JsName("createBidirectionalStream")
    open fun createBidirectionalStreamAsync(options: WebTransportSendStreamOptions = definedExternally): Promise<WebTransportBidirectionalStream>

    /**
     * The **`createSendGroup()`** method of the WebTransport interface creates and returns a WebTransportSendGroup.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/createSendGroup)
     */
    @JsThrows(InvalidStateError::class)
    open fun createSendGroup(): WebTransportSendGroup

    /**
     * The **`createUnidirectionalStream()`** method of the WebTransport interface asynchronously opens a unidirectional stream.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/createUnidirectionalStream)
     */
    @JsThrows(InvalidStateError::class)
    @JsName("createUnidirectionalStream")
    open fun createUnidirectionalStreamAsync(options: WebTransportSendStreamOptions = definedExternally): Promise<WritableStream<BufferSource>>

    /**
     * The **`getStats()`** method of the WebTransport interface asynchronously returns an object containing HTTP/3 connection statistics.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/getStats)
     */
    @JsThrows(InvalidStateError::class)
    @JsName("getStats")
    open fun getStatsAsync(): Promise<WebTransportConnectionStats>

    companion object {
        /**
         * The **`supportsReliableOnly`** static read-only property of the WebTransport interface returns a boolean value that indicates whether the browser supports WebTransport sessions over exclusively reliable transports, such as HTTP/2. Such sessions can't send unreliable datagrams, which need HTTP/3 over QUIC.
         *
         * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransport/supportsReliableOnly_static)
         */
        val supportsReliableOnly: Boolean
    }
}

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
