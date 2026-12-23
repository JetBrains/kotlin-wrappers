// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a Havok physics character controller.
 *
 * The controller adds a kinematic capsule body to `world` and resolves collisions by sweeping
 * that capsule each step. Drive it from a per-physics-step callback (e.g. `onPhysicsAfterStep`)
 * by calling {@link PhysicsCharacterController.moveWithCollisions} with the desired displacement,
 * then read {@link PhysicsCharacterController.getPosition} to update your display mesh.
 * @param world - The physics world to add the character to.
 * @param position - Initial world-space position of the character.
 * @param options - Capsule dimensions.
 * @returns The character controller instance.
 */

external fun createPhysicsCharacterController(
    world: PhysicsWorld,
    position: Vec3,
    options: PhysicsCharacterControllerOptions,
): PhysicsCharacterController
