// Automatically generated - do not modify!

package web.fs

import js.promise.await

/**
 * The **`isSameEntry()`** method of the FileSystemHandle interface compares two handles to see if the associated entries (either a file or directory) match.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/FileSystemHandle/isSameEntry)
 */
suspend inline fun FileSystemHandle.isSameEntry(other: FileSystemHandle): Boolean {
    return isSameEntryAsync(
        other = other,
    ).await().toBoolean()
}
