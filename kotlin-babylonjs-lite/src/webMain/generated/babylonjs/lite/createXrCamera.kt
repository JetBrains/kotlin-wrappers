// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create an XR camera for one eye. Matrices are populated each frame by
 *  {@link updateXrCameraForView}; `nearPlane`/`farPlane` are advisory only
 *  (the XR projection matrix already encodes the frustum). */

external fun createXrCamera(eye: XrEye): XrCamera
