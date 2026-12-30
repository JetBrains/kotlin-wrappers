// Automatically generated - do not modify!

package web.device

import js.promise.await
import web.errors.DOMExceptionType.NotAllowedError
import web.errors.JsThrows
import web.permissions.PermissionState

/**
 * The **`requestPermission()`** static method of the DeviceOrientationEvent interface requests the user's permission to access device orientation data from the accelerometer and gyroscope sensors. It can also request permission to access magnetometer data when absolute orientation is needed. This method requires transient activation, meaning that it must be triggered by a UI event such as a button click.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/DeviceOrientationEvent/requestPermission_static)
 */
@JsThrows(NotAllowedError::class)
suspend inline fun DeviceOrientationEvent.Companion.requestPermission(): PermissionState {
    return requestPermissionAsync().await()
}
