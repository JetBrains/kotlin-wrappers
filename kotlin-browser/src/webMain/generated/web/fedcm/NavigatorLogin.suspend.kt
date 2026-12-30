// Automatically generated - do not modify!

package web.fedcm

import js.promise.await
import web.errors.DOMExceptionType.SecurityError
import web.errors.JsThrows

/**
 * The **`setStatus()`** method of the NavigatorLogin interface sets the login status of a federated identity provider (IdP), when called from the IdP's origin. By this, we mean "whether any users are logged into the IdP on the current browser or not". This should be called by the IdP site following a user login or logout.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/NavigatorLogin/setStatus)
 */
@JsThrows(SecurityError::class)
suspend inline fun NavigatorLogin.setStatus(status: LoginStatus) {
    setStatusAsync(
        status = status,
    ).await()
}
