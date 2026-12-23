// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Apply a one-shot linear impulse (kg·m/s) to a body at a world `point` (defaults to the body's
 * current position / centre of mass), waking it if asleep. Used to shoot, throw, or shove a prop.
 * @param world - The physics world.
 * @param body - The body to push.
 * @param impulse - World-space impulse vector (kg·m/s).
 * @param point - World point of application; defaults to the body's current position.
 */

external fun applyPhysicsImpulse(
    world: PhysicsWorld,
    body: PhysicsBody,
    impulse: Vec3,
    point: Vec3? = definedExternally,
)
