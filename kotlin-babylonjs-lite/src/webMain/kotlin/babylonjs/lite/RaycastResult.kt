// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Result of a {@link physicsRaycast} query. */

@JsPlainObject
external interface RaycastResult {
    /** Whether the ray hit a body. */

    var hasHit: Boolean

    /** World-space contact point. */

    var hitPoint: Vec3

    /** Surface normal at the contact point. */

    var hitNormal: Vec3

    /** Distance from the ray origin (`from`) to the contact point. */

    var hitDistance: Double

    /** Index of the triangle hit on a MESH shape, or `-1` for non-mesh shapes. */

    var triangleIndex: Double

    /** The body that was hit, or `null` when nothing was hit (or the body is not tracked). */

    var body: PhysicsBody?

    /** Thin-instance index of `body`; `0` for an ordinary body and `-1` when no tracked body was resolved. */

    var bodyIndex: Double
}
