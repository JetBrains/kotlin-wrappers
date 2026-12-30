// Automatically generated - do not modify!

package web.permissions

import js.promise.await
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.JsThrows

/**
 * The **`query()`** method of the Permissions interface returns the state of a user permission on the global scope.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Permissions/query)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun Permissions.query(permissionDesc: PermissionDescriptor): PermissionStatus {
    return queryAsync(
        permissionDesc = permissionDesc,
    ).await()
}
