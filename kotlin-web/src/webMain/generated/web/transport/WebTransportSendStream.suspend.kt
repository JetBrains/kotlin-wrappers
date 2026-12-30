// Automatically generated - do not modify!

package web.transport

import js.promise.await

/**
 * The **`getStats()`** method of the WebTransportSendStream interface asynchronously returns an object containing statistics for the current stream.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransportSendStream/getStats)
 */
suspend inline fun WebTransportSendStream.getStats(): WebTransportSendStreamStats {
    return getStatsAsync().await()
}
