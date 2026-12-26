// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A single collision event reported by Havok after a physics step. */

@JsPlainObject
external interface PhysicsCollisionInfo {
    /** First participating body, corresponding to the reported contact point and normal. */

    var collider: PhysicsBody

    /** Thin-instance index of `collider`; `0` for an ordinary body. */

    var colliderIndex: Double

    /** Second participating body. */

    var collidedAgainst: PhysicsBody

    /** Thin-instance index of `collidedAgainst`; `0` for an ordinary body. */

    var collidedAgainstIndex: Double

    /** Phase of the contact: a new contact, an ongoing contact, or a contact that just ended. */

    var type: String /* "STARTED" | "CONTINUED" | "FINISHED" */

    /** World-space contact point (closest point on the first body). */

    var point: Vec3

    /** World-space contact normal at the contact point. */

    var normal: Vec3

    /** Magnitude of the impulse applied to resolve the contact (0 for `FINISHED`). */

    var impulse: Double

    /** Signed separation along the first contact normal; negative values indicate penetration. */

    var distance: Double
}
