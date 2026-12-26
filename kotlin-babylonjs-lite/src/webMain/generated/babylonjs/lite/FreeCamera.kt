// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** FreeCamera — positioned in world space, looking at a target point.
 *  Matches Babylon.js FreeCamera: position + target, left-handed.
 *  Plain data + methods. Does NOT know about the scene.
 *
 *  Push-based dirty tracking: position and target use ObservableVec3,
 *  _yaw/_pitch use Object.defineProperty. */

@JsPlainObject
external interface FreeCamera : Camera, IWorldMatrixProvider, IParentable {
    val position: ObservableVec3
    val target: ObservableVec3

    /** Movement speed. Default 2.0 (matches BJS). */

    var speed: Double

    /** Mouse rotation sensitivity (higher = less sensitive). Default 2000 (matches BJS). */

    var angularSensitivity: Double

    /** Inertia damping factor (0 = instant stop, 0.9 = smooth). Default 0.9 (matches BJS). */

    var inertia: Double
}
