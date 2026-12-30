// Automatically generated - do not modify!

package web.authn

import js.promise.await
import web.errors.DOMExceptionType.SecurityError
import web.errors.JsThrows

/**
 * The **`getClientCapabilities()`** static method of the PublicKeyCredential interface returns a Promise that resolves with an object that can be used to check whether or not particular WebAuthn client capabilities and extensions are supported.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PublicKeyCredential/getClientCapabilities_static)
 */
@JsThrows(SecurityError::class)
suspend inline fun PublicKeyCredential.Companion.getClientCapabilities(): PublicKeyCredentialClientCapabilities {
    return getClientCapabilitiesAsync().await()
}

/**
 * The **`isConditionalMediationAvailable()`** static method of the PublicKeyCredential interface returns a Promise which resolves to true if the device supports conditional get.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PublicKeyCredential/isConditionalMediationAvailable_static)
 */
@JsThrows(SecurityError::class)
suspend inline fun PublicKeyCredential.Companion.isConditionalMediationAvailable(): Boolean {
    return isConditionalMediationAvailableAsync().await().toBoolean()
}

/**
 * The **`isUserVerifyingPlatformAuthenticatorAvailable()`** static method of the PublicKeyCredential interface returns a Promise which resolves to true if a user-verifying platform authenticator is present.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PublicKeyCredential/isUserVerifyingPlatformAuthenticatorAvailable_static)
 */
@JsThrows(SecurityError::class)
suspend inline fun PublicKeyCredential.Companion.isUserVerifyingPlatformAuthenticatorAvailable(): Boolean {
    return isUserVerifyingPlatformAuthenticatorAvailableAsync().await().toBoolean()
}

/**
 * The **`signalAllAcceptedCredentials()`** static method of the PublicKeyCredential interface signals to the authenticator all of the valid credential IDs that the relying party (RP) server still holds for a particular user.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PublicKeyCredential/signalAllAcceptedCredentials_static)
 */
@JsThrows(SecurityError::class)
suspend inline fun PublicKeyCredential.Companion.signalAllAcceptedCredentials(options: AllAcceptedCredentialsOptions) {
    signalAllAcceptedCredentialsAsync(
        options = options,
    ).await()
}

/**
 * The **`signalCurrentUserDetails()`** static method of the PublicKeyCredential interface signals to the authenticator that a particular user has updated their user name and/or display name on the relying party (RP) server.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PublicKeyCredential/signalCurrentUserDetails_static)
 */
@JsThrows(SecurityError::class)
suspend inline fun PublicKeyCredential.Companion.signalCurrentUserDetails(options: CurrentUserDetailsOptions) {
    signalCurrentUserDetailsAsync(
        options = options,
    ).await()
}

/**
 * The **`signalUnknownCredential()`** static method of the PublicKeyCredential interface signals to the authenticator that a credential ID was not recognized by the relying party (RP) server.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PublicKeyCredential/signalUnknownCredential_static)
 */
@JsThrows(SecurityError::class)
suspend inline fun PublicKeyCredential.Companion.signalUnknownCredential(options: UnknownCredentialOptions) {
    signalUnknownCredentialAsync(
        options = options,
    ).await()
}
