// Automatically generated - do not modify!

package web.mediaencrypted

import js.promise.await

/**
 * The **`MediaKeySystemAccess.createMediaKeys()`** method returns a Promise that resolves to a new MediaKeys object.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaKeySystemAccess/createMediaKeys)
 */
suspend inline fun MediaKeySystemAccess.createMediaKeys(): MediaKeys {
    return createMediaKeysAsync().await()
}
