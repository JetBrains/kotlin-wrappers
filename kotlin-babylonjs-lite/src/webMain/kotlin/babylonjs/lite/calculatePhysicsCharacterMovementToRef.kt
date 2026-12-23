// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Compute character movement into an existing vector.
 * @returns False when forward and up cannot form a movement frame.
 */

external fun calculatePhysicsCharacterMovementToRef(
    controller: PhysicsCharacterController,
    deltaTime: Double,
    forwardWorld: Vec3,
    surfaceNormal: Vec3,
    currentVelocity: Vec3,
    surfaceVelocity: Vec3,
    desiredVelocity: Vec3,
    upWorld: Vec3,
    result: Vec3,
): Boolean
