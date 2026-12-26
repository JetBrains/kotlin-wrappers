// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Surface information returned by {@link PhysicsCharacterController.checkSupport}. */

@JsPlainObject
external interface CharacterSurfaceInfo {
    /** Whether the supporting surface belongs to a dynamic (simulated) body. */

    var isSurfaceDynamic: Boolean

    /** Whether the character is unsupported, sliding, or supported. */

    var supportedState: CharacterSupportedState

    /** Average normal of the supporting surfaces (world space). */

    var averageSurfaceNormal: Vec3

    /** Average linear velocity induced by the supporting surfaces. */

    var averageSurfaceVelocity: Vec3

    /** Average angular velocity induced by the supporting surfaces. */

    var averageAngularSurfaceVelocity: Vec3
}
