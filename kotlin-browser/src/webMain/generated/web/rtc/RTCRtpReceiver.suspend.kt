// Automatically generated - do not modify!

package web.rtc

import js.promise.await

/**
 * The RTCRtpReceiver method **`getStats()`** asynchronously requests an RTCStatsReport object which provides statistics about incoming traffic on the owning RTCPeerConnection, returning a Promise whose fulfillment handler will be called once the results are available.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCRtpReceiver/getStats)
 */
suspend inline fun RTCRtpReceiver.getStats(): RTCStatsReport {
    return getStatsAsync().await()
}
