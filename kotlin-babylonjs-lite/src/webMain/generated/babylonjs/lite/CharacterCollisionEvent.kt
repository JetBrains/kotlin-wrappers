// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Collision event fired by {@link PhysicsCharacterController.onTriggerCollisionObservable}
 * for every dynamic body the character pushes during a step. Mirrors Babylon.js'
 * `onTriggerCollisionObservable` payload, including the thin-instance collider index.
 */

@JsPlainObject
external interface CharacterCollisionEvent {
    /** The dynamic physics body the character contacted. Its `.node.name` identifies the collider. */

    var collider: PhysicsBody

    /** Thin-instance index of the collider; `0` for an ordinary body. */

    var colliderIndex: Double

    /** Impulse (world space) the character applied to the collider at the contact point. */

    var impulse: Vec3

    /** World-space position of the contact at which the impulse was applied. */

    var impulsePosition: Vec3
}
