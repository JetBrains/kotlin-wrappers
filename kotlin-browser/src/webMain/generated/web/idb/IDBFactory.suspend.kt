// Automatically generated - do not modify!

package web.idb

import js.array.ReadonlyArray
import js.promise.await
import web.errors.DOMExceptionType.SecurityError
import web.errors.DOMExceptionType.UnknownError
import web.errors.JsThrows

/**
 * The **`databases`** method of the IDBFactory interface returns a Promise that fulfills with an array of objects containing the name and version of all the available databases.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/IDBFactory/databases)
 */
@JsThrows(SecurityError::class)
@JsThrows(UnknownError::class)
suspend inline fun IDBFactory.databases(): ReadonlyArray<IDBDatabaseInfo> {
    return databasesAsync().await()
}
