// Automatically generated - do not modify!

package web.rtc

import js.promise.await
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.DOMExceptionType.NotFoundError
import web.errors.JsThrows

/**
 * The **`generateKeyFrame()`** method of the RTCRtpScriptTransformer interface causes a video encoder to generate a key frame.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCRtpScriptTransformer/generateKeyFrame)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotFoundError::class)
suspend inline fun <T : RTCEncodedFrame> RTCRtpScriptTransformer<T>.generateKeyFrame() {
    generateKeyFrameAsync().await()
}

/**
 * The **`generateKeyFrame()`** method of the RTCRtpScriptTransformer interface causes a video encoder to generate a key frame.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCRtpScriptTransformer/generateKeyFrame)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotFoundError::class)
suspend inline fun <T : RTCEncodedFrame> RTCRtpScriptTransformer<T>.generateKeyFrame(rid: String) {
    generateKeyFrameAsync(
        rid = rid,
    ).await()
}

/**
 * The **`sendKeyFrameRequest()`** method of the RTCRtpScriptTransformer interface may be called by a WebRTC Encoded Transform that is processing incoming encoded video frames, in order to request a key frame from the sender.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCRtpScriptTransformer/sendKeyFrameRequest)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun <T : RTCEncodedFrame> RTCRtpScriptTransformer<T>.sendKeyFrameRequest() {
    sendKeyFrameRequestAsync().await()
}
