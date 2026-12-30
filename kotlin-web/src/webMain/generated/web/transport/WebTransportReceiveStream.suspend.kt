// Automatically generated - do not modify!

package web.transport

import js.promise.await

/**
 * The **`getStats()`** method of the WebTransportReceiveStream interface asynchronously returns an object containing statistics for the current stream.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransportReceiveStream/getStats)
 */
suspend inline fun WebTransportReceiveStream.getStats(): WebTransportReceiveStreamStats {
    return getStatsAsync().await()
}
