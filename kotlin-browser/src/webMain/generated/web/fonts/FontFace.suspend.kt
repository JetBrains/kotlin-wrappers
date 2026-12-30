// Automatically generated - do not modify!

package web.fonts

import js.promise.await
import web.errors.DOMExceptionType.NetworkError
import web.errors.JsThrows

/**
 * The **`load()`** method of the FontFace interface requests and loads a font whose source was specified as a URL. It returns a Promise that resolves with the current FontFace object.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/FontFace/load)
 */
@JsThrows(NetworkError::class)
suspend inline fun FontFace.load(): FontFace {
    return loadAsync().await()
}
