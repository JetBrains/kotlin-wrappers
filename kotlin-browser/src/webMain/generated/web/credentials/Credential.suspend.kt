// Automatically generated - do not modify!

package web.credentials

import js.promise.await

/**
 * The **`isConditionalMediationAvailable()`** static method of the Credential interface returns a Promise which resolves to false.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Credential/isConditionalMediationAvailable_static)
 */
suspend inline fun Credential.Companion.isConditionalMediationAvailable(): Boolean {
    return isConditionalMediationAvailableAsync().await().toBoolean()
}
