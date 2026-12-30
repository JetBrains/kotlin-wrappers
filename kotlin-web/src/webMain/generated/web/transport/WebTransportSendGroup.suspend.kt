// Automatically generated - do not modify!

package web.transport

import js.promise.await

/**
 * The **`getStats()`** method of the WebTransportSendGroup interface returns a Promise that resolves to an object containing statistics aggregated across all of the WebTransportSendStream objects currently associated with this group. That is, every stream whose sendGroup is set to this WebTransportSendGroup.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WebTransportSendGroup/getStats)
 */
suspend inline fun WebTransportSendGroup.getStats(): WebTransportSendStreamStats {
    return getStatsAsync().await()
}
