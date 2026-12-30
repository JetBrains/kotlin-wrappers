// Automatically generated - do not modify!

package web.mediaencrypted

import js.buffer.BufferSource
import js.promise.await
import web.errors.DOMExceptionType.NotSupportedError
import web.errors.JsThrows

/**
 * The **`getStatusForPolicy()`** method of the MediaKeys interface is used to check whether the Content Decryption Module (CDM) would allow the presentation of encrypted media data using the keys, based on the specified policy requirements.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaKeys/getStatusForPolicy)
 */
@JsThrows(NotSupportedError::class)
suspend inline fun MediaKeys.getStatusForPolicy(): MediaKeyStatus {
    return getStatusForPolicyAsync().await()
}

/**
 * The **`getStatusForPolicy()`** method of the MediaKeys interface is used to check whether the Content Decryption Module (CDM) would allow the presentation of encrypted media data using the keys, based on the specified policy requirements.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaKeys/getStatusForPolicy)
 */
@JsThrows(NotSupportedError::class)
suspend inline fun MediaKeys.getStatusForPolicy(policy: MediaKeysPolicy): MediaKeyStatus {
    return getStatusForPolicyAsync(
        policy = policy,
    ).await()
}

/**
 * The **`setServerCertificate()`** method of the MediaKeys interface provides a server certificate to be used to encrypt messages to the license server.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaKeys/setServerCertificate)
 */
suspend inline fun MediaKeys.setServerCertificate(serverCertificate: BufferSource): Boolean {
    return setServerCertificateAsync(
        serverCertificate = serverCertificate,
    ).await().toBoolean()
}
