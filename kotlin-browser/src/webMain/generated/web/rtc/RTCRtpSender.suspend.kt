// Automatically generated - do not modify!

package web.rtc

import js.promise.await
import web.errors.DOMExceptionType.*
import web.errors.JsThrows
import web.mediastreams.MediaStreamTrack

/**
 * The RTCRtpSender method **`getStats()`** asynchronously requests an RTCStatsReport object which provides statistics about outgoing traffic on the RTCPeerConnection which owns the sender, returning a Promise which is fulfilled when the results are available.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCRtpSender/getStats)
 */
suspend inline fun RTCRtpSender.getStats(): RTCStatsReport {
    return getStatsAsync().await()
}

/**
 * The RTCRtpSender method **`replaceTrack()`** replaces the track currently being used as the sender's source with a new MediaStreamTrack.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCRtpSender/replaceTrack)
 */
@JsThrows(InvalidModificationError::class)
@JsThrows(InvalidStateError::class)
suspend inline fun RTCRtpSender.replaceTrack(withTrack: MediaStreamTrack?) {
    replaceTrackAsync(
        withTrack = withTrack,
    ).await()
}

/**
 * The **`setParameters()`** method of the RTCRtpSender interface applies changes the configuration of sender's track, which is the MediaStreamTrack for which the RTCRtpSender is responsible.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCRtpSender/setParameters)
 */
@JsThrows(InvalidModificationError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(OperationError::class)
suspend inline fun RTCRtpSender.setParameters(
    parameters: RTCRtpSendParameters,
) {
    setParametersAsync(
        parameters = parameters,
    ).await()
}

/**
 * The **`setParameters()`** method of the RTCRtpSender interface applies changes the configuration of sender's track, which is the MediaStreamTrack for which the RTCRtpSender is responsible.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCRtpSender/setParameters)
 */
@JsThrows(InvalidModificationError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(OperationError::class)
suspend inline fun RTCRtpSender.setParameters(
    parameters: RTCRtpSendParameters,
    setParameterOptions: RTCSetParameterOptions,
) {
    setParametersAsync(
        parameters = parameters,
        setParameterOptions = setParameterOptions,
    ).await()
}
