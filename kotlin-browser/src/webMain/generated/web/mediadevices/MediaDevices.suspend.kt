// Automatically generated - do not modify!

package web.mediadevices

import js.array.ReadonlyArray
import js.promise.await
import web.errors.DOMExceptionType.*
import web.errors.JsThrows
import web.mediastreams.MediaStream
import web.mediastreams.MediaStreamConstraints
import web.mediastreams.OverconstrainedError

/**
 * The **`enumerateDevices()`** method of the MediaDevices interface requests a list of the currently available media input and output devices, such as microphones, cameras, headsets, and so forth. The returned Promise is resolved with an array of MediaDeviceInfo objects describing the devices.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaDevices/enumerateDevices)
 */
suspend inline fun MediaDevices.enumerateDevices(): ReadonlyArray<MediaDeviceInfo> {
    return enumerateDevicesAsync().await()
}

/**
 * The **`getDisplayMedia()`** method of the MediaDevices interface prompts the user to select and grant permission to capture the contents of a display or portion thereof (such as a window) as a MediaStream.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaDevices/getDisplayMedia)
 */
@JsThrows(AbortError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
@JsThrows(NotFoundError::class)
@JsThrows(NotReadableError::class)
@JsThrows.Typed(OverconstrainedError::class)
suspend inline fun MediaDevices.getDisplayMedia(): MediaStream {
    return getDisplayMediaAsync().await()
}

/**
 * The **`getDisplayMedia()`** method of the MediaDevices interface prompts the user to select and grant permission to capture the contents of a display or portion thereof (such as a window) as a MediaStream.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaDevices/getDisplayMedia)
 */
@JsThrows(AbortError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
@JsThrows(NotFoundError::class)
@JsThrows(NotReadableError::class)
@JsThrows.Typed(OverconstrainedError::class)
suspend inline fun MediaDevices.getDisplayMedia(options: DisplayMediaStreamOptions): MediaStream {
    return getDisplayMediaAsync(
        options = options,
    ).await()
}

/**
 * The **`getUserMedia()`** method of the MediaDevices interface prompts the user for permission to use a media input which produces a MediaStream with tracks containing the requested types of media.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaDevices/getUserMedia)
 */
@JsThrows(AbortError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
@JsThrows(NotFoundError::class)
@JsThrows(NotReadableError::class)
@JsThrows(SecurityError::class)
@JsThrows.Typed(OverconstrainedError::class)
suspend inline fun MediaDevices.getUserMedia(): MediaStream {
    return getUserMediaAsync().await()
}

/**
 * The **`getUserMedia()`** method of the MediaDevices interface prompts the user for permission to use a media input which produces a MediaStream with tracks containing the requested types of media.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaDevices/getUserMedia)
 */
@JsThrows(AbortError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
@JsThrows(NotFoundError::class)
@JsThrows(NotReadableError::class)
@JsThrows(SecurityError::class)
@JsThrows.Typed(OverconstrainedError::class)
suspend inline fun MediaDevices.getUserMedia(constraints: MediaStreamConstraints): MediaStream {
    return getUserMediaAsync(
        constraints = constraints,
    ).await()
}
