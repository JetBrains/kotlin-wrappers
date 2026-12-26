// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for the display-only camera gizmo. */

@JsPlainObject
external interface CameraGizmoOptions {
    /** RGB color for the camera body + frustum material.  Defaults to grey. */

    var color: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** RGB color for the frustum wireframe edges (alias of `color` kept for
     *  backward compatibility with the previous tube-body variant). */

    var frustumColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Set to false to omit the frustum wireframe.  Defaults to true. */

    var displayFrustum: Boolean?

    /** Set to false to omit the camera body mesh (box + cylinders). Default true. */

    var displayBody: Boolean?
}
