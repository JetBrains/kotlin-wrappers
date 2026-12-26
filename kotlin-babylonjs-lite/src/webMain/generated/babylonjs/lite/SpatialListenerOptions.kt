// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Spatial listener options. The listener orientation is derived from its rotation quaternion. */

@JsPlainObject
external interface SpatialListenerOptions {
    /** Listener world position. Defaults to `(0, 0, 0)`. */

    var position: Vec3?

    /** Listener rotation. Drives the listener forward/up vectors. */

    var rotationQuaternion: Quat?

    /** Follow a world transform. */

    var attachedTo: SpatialTarget?

    /** Which transform components to follow. Defaults to `"positionAndRotation"`. */

    var attachmentType: SpatialAttachmentType?
}
