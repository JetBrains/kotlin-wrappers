package web.html

import js.coroutines.resumeWithError
import kotlinx.coroutines.suspendCancellableCoroutine
import web.blob.Blob
import web.errors.DOMException
import web.errors.DOMExceptionName
import web.errors.OperationError
import web.mime.MimeType
import kotlin.coroutines.Continuation
import kotlin.coroutines.resume

private fun BlobCallback(
    continuation: Continuation<Blob>,
): BlobCallback = { blob ->
    if (blob != null) {
        continuation.resume(blob)
    } else {
        val error = DOMException(
            message = "Unable to create blob from canvas",
            name = DOMExceptionName.OperationError,
        )

        continuation.resumeWithError(error)
    }
}

/**
 * The **`HTMLCanvasElement.toBlob()`** method creates a Blob object representing the image contained in the canvas. This file may be cached on the disk or stored in memory at the discretion of the user agent.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/HTMLCanvasElement/toBlob)
 */
suspend fun HTMLCanvasElement.toBlob(): Blob =
    suspendCancellableCoroutine { continuation ->
        toBlobWithCallback(
            callback = BlobCallback(continuation),
        )
    }

/**
 * The **`HTMLCanvasElement.toBlob()`** method creates a Blob object representing the image contained in the canvas. This file may be cached on the disk or stored in memory at the discretion of the user agent.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/HTMLCanvasElement/toBlob)
 */
suspend fun HTMLCanvasElement.toBlob(
    type: MimeType,
): Blob =
    suspendCancellableCoroutine { continuation ->
        toBlobWithCallback(
            callback = BlobCallback(continuation),
            type = type,
        )
    }

/**
 * The **`HTMLCanvasElement.toBlob()`** method creates a Blob object representing the image contained in the canvas. This file may be cached on the disk or stored in memory at the discretion of the user agent.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/HTMLCanvasElement/toBlob)
 */
suspend fun HTMLCanvasElement.toBlob(
    type: MimeType,
    quality: Double,
): Blob =
    suspendCancellableCoroutine { continuation ->
        toBlobWithCallback(
            callback = BlobCallback(continuation),
            type = type,
            quality = quality,
        )
    }
