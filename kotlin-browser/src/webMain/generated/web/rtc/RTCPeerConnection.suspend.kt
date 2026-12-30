// Automatically generated - do not modify!

package web.rtc

import js.promise.await
import web.crypto.Algorithm
import web.errors.DOMExceptionType.*
import web.errors.JsThrows
import web.mediastreams.MediaStreamTrack

/**
 * The **`addIceCandidate()`** method of the RTCPeerConnection interface adds a new remote candidate to the connection's remote description, which describes the state of the remote end of the connection.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCPeerConnection/addIceCandidate)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(OperationError::class)
suspend inline fun RTCPeerConnection.addIceCandidate() {
    addIceCandidateAsync().await()
}

/**
 * The **`addIceCandidate()`** method of the RTCPeerConnection interface adds a new remote candidate to the connection's remote description, which describes the state of the remote end of the connection.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCPeerConnection/addIceCandidate)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(OperationError::class)
suspend inline fun RTCPeerConnection.addIceCandidate(candidate: RTCIceCandidateInit?) {
    addIceCandidateAsync(
        candidate = candidate,
    ).await()
}

/**
 * The **`createAnswer()`** method of the RTCPeerConnection interface creates an SDP answer to an offer received from a remote peer during the offer/answer negotiation of a WebRTC connection.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCPeerConnection/createAnswer)
 */
@JsThrows(NotReadableError::class)
@JsThrows(OperationError::class)
suspend inline fun RTCPeerConnection.createAnswer(): RTCSessionDescriptionInit {
    return createAnswerAsync().await()
}

/**
 * The **`createAnswer()`** method of the RTCPeerConnection interface creates an SDP answer to an offer received from a remote peer during the offer/answer negotiation of a WebRTC connection.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCPeerConnection/createAnswer)
 */
@JsThrows(NotReadableError::class)
@JsThrows(OperationError::class)
suspend inline fun RTCPeerConnection.createAnswer(options: RTCAnswerOptions): RTCSessionDescriptionInit {
    return createAnswerAsync(
        options = options,
    ).await()
}

/**
 * The **`createOffer()`** method of the RTCPeerConnection interface initiates the creation of an SDP offer for the purpose of starting a new WebRTC connection to a remote peer.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCPeerConnection/createOffer)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotReadableError::class)
@JsThrows(OperationError::class)
suspend inline fun RTCPeerConnection.createOffer(): RTCSessionDescriptionInit {
    return createOfferAsync().await()
}

/**
 * The **`createOffer()`** method of the RTCPeerConnection interface initiates the creation of an SDP offer for the purpose of starting a new WebRTC connection to a remote peer.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCPeerConnection/createOffer)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotReadableError::class)
@JsThrows(OperationError::class)
suspend inline fun RTCPeerConnection.createOffer(options: RTCOfferOptions): RTCSessionDescriptionInit {
    return createOfferAsync(
        options = options,
    ).await()
}

/**
 * The **`getStats()`** method of the RTCPeerConnection interface returns a promise which resolves with data providing statistics about either the overall connection or about the specified MediaStreamTrack.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCPeerConnection/getStats)
 */
@JsThrows(InvalidAccessError::class)
suspend inline fun RTCPeerConnection.getStats(): RTCStatsReport {
    return getStatsAsync().await()
}

/**
 * The **`getStats()`** method of the RTCPeerConnection interface returns a promise which resolves with data providing statistics about either the overall connection or about the specified MediaStreamTrack.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCPeerConnection/getStats)
 */
@JsThrows(InvalidAccessError::class)
suspend inline fun RTCPeerConnection.getStats(selector: MediaStreamTrack?): RTCStatsReport {
    return getStatsAsync(
        selector = selector,
    ).await()
}

/**
 * The **`setLocalDescription()`** method of the RTCPeerConnection interface changes the local description associated with the connection. This description specifies the properties of the local end of the connection, including the media format. The method takes a single parameter—the session description—and it returns a Promise which is fulfilled once the description has been changed, asynchronously.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCPeerConnection/setLocalDescription)
 */
suspend inline fun RTCPeerConnection.setLocalDescription() {
    setLocalDescriptionAsync().await()
}

/**
 * The **`setLocalDescription()`** method of the RTCPeerConnection interface changes the local description associated with the connection. This description specifies the properties of the local end of the connection, including the media format. The method takes a single parameter—the session description—and it returns a Promise which is fulfilled once the description has been changed, asynchronously.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCPeerConnection/setLocalDescription)
 */
suspend inline fun RTCPeerConnection.setLocalDescription(description: RTCLocalSessionDescriptionInit) {
    setLocalDescriptionAsync(
        description = description,
    ).await()
}

/**
 * The **`setRemoteDescription()`** method of the RTCPeerConnection interface sets the specified session description as the remote peer's current offer or answer. The description specifies the properties of the remote end of the connection, including the media format. The method takes a single parameter—the session description—and it returns a Promise which is fulfilled once the description has been changed, asynchronously.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCPeerConnection/setRemoteDescription)
 */
@JsThrows(InvalidAccessError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(OperationError::class)
@JsThrows.Typed(RTCError::class)
suspend inline fun RTCPeerConnection.setRemoteDescription(description: RTCSessionDescriptionInit) {
    setRemoteDescriptionAsync(
        description = description,
    ).await()
}

/**
 * The **`generateCertificate()`** static function of the RTCPeerConnection interface creates an X.509 certificate and corresponding private key, returning a promise that resolves with the new RTCCertificate once it's generated.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCPeerConnection/generateCertificate_static)
 */
@JsThrows(NotSupportedError::class)
suspend inline fun RTCPeerConnection.Companion.generateCertificate(keygenAlgorithm: Algorithm): RTCCertificate {
    return generateCertificateAsync(
        keygenAlgorithm = keygenAlgorithm,
    ).await()
}

/**
 * The **`generateCertificate()`** static function of the RTCPeerConnection interface creates an X.509 certificate and corresponding private key, returning a promise that resolves with the new RTCCertificate once it's generated.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCPeerConnection/generateCertificate_static)
 */
@JsThrows(NotSupportedError::class)
suspend inline fun RTCPeerConnection.Companion.generateCertificate(keygenAlgorithm: String): RTCCertificate {
    return generateCertificateAsync(
        keygenAlgorithm = keygenAlgorithm,
    ).await()
}
