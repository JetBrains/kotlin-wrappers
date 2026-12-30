// Automatically generated - do not modify!

package web.codecs

import js.array.ReadonlyArray
import js.buffer.AllowSharedBufferSource
import js.promise.await

/**
 * The **`copyTo()`** method of the VideoFrame interface copies the contents of the VideoFrame to an ArrayBuffer.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/VideoFrame/copyTo)
 */
suspend inline fun VideoFrame.copyTo(
    destination: AllowSharedBufferSource,
): ReadonlyArray<PlaneLayout> {
    return copyToAsync(
        destination = destination,
    ).await()
}

/**
 * The **`copyTo()`** method of the VideoFrame interface copies the contents of the VideoFrame to an ArrayBuffer.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/VideoFrame/copyTo)
 */
suspend inline fun VideoFrame.copyTo(
    destination: AllowSharedBufferSource,
    options: VideoFrameCopyToOptions,
): ReadonlyArray<PlaneLayout> {
    return copyToAsync(
        destination = destination,
        options = options,
    ).await()
}
