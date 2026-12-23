// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Flag a collision shape as a trigger volume (or clear the flag).
 *
 * A trigger shape detects overlaps and reports {@link PhysicsTriggerInfo} events but does
 * not produce a physical collision response — bodies pass through it. Attach the flagged
 * shape to a body in the world, then listen with {@link onPhysicsTrigger}.
 * @param world - The physics world owning the shape.
 * @param shape - The collision shape to flag.
 * @param isTrigger - `true` to make the shape a trigger volume, `false` for a solid shape.
 */

external fun setPhysicsShapeIsTrigger(world: PhysicsWorld, shape: PhysicsShape, isTrigger: Boolean)
