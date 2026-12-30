// Automatically generated - do not modify!

package web.fs

import js.numbers.UInt53
import js.promise.await
import web.errors.DOMExceptionType.NotAllowedError
import web.errors.JsThrows
import web.errors.QuotaExceededError

/**
 * The **`seek()`** method of the FileSystemWritableFileStream interface updates the current file cursor offset to the position (in bytes) specified when calling the method.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/FileSystemWritableFileStream/seek)
 */
@JsThrows(NotAllowedError::class)
suspend inline fun FileSystemWritableFileStream.seek(position: UInt53) {
    seekAsync(
        position = position,
    ).await()
}

/**
 * The **`truncate()`** method of the FileSystemWritableFileStream interface resizes the file associated with the stream to the specified size in bytes.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/FileSystemWritableFileStream/truncate)
 */
@JsThrows(NotAllowedError::class)
@JsThrows.Typed(QuotaExceededError::class)
suspend inline fun FileSystemWritableFileStream.truncate(size: UInt53) {
    truncateAsync(
        size = size,
    ).await()
}

/**
 * The **`write()`** method of the FileSystemWritableFileStream interface writes content into the file the method is called on, at the current file cursor offset.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/FileSystemWritableFileStream/write)
 */
@JsThrows(NotAllowedError::class)
@JsThrows.Typed(QuotaExceededError::class)
suspend inline fun FileSystemWritableFileStream.write(data: FileSystemWriteChunkType) {
    writeAsync(
        data = data,
    ).await()
}
