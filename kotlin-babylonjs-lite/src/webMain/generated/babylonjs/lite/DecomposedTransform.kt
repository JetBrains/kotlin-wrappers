// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Result of {@link decomposeMat4}: a TRS triple. */

@JsPlainObject
external interface DecomposedTransform {
    /** Translation (matrix columns 12/13/14). */

    var translation: Vec3

    /** Rotation as a unit quaternion. */

    var rotation: Quat

    /** Per-axis scale (lengths of the basis columns). */

    var scale: Vec3
}
