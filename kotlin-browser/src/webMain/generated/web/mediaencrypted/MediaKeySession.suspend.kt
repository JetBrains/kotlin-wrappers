// Automatically generated - do not modify!

package web.mediaencrypted

import js.buffer.BufferSource
import js.promise.await
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.DOMExceptionType.NotSupportedError
import web.errors.JsThrows
import web.errors.QuotaExceededError

/**
 * The **`close()`** method of the MediaKeySession interface notifies that the current media session is no longer needed, and that the content decryption module should release any resources associated with this object and close it. Then, it returns a Promise.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaKeySession/close)
 */
suspend inline fun MediaKeySession.close() {
    closeAsync().await()
}

/**
 * The **`generateRequest()`** method of the MediaKeySession interface returns a Promise after generating a license request based on initialization data.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaKeySession/generateRequest)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotSupportedError::class)
@JsThrows.Typed(QuotaExceededError::class)
suspend inline fun MediaKeySession.generateRequest(
    initDataType: String,
    initData: BufferSource,
) {
    generateRequestAsync(
        initDataType = initDataType,
        initData = initData,
    ).await()
}

/**
 * The **`load()`** method of the MediaKeySession interface returns a Promise that resolves to a boolean value after loading data for a specified session object.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaKeySession/load)
 */
suspend inline fun MediaKeySession.load(sessionId: String): Boolean {
    return loadAsync(
        sessionId = sessionId,
    ).await().toBoolean()
}

/**
 * The **`remove()`** method of the MediaKeySession interface returns a Promise after removing any session data associated with the current object.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaKeySession/remove)
 */
suspend inline fun MediaKeySession.remove() {
    removeAsync().await()
}

/**
 * The **`update()`** method of the MediaKeySession interface loads messages and licenses to the CDM, and then returns a Promise.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaKeySession/update)
 */
suspend inline fun MediaKeySession.update(response: BufferSource) {
    updateAsync(
        response = response,
    ).await()
}
