// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates and enables a Havok constraint between two physics bodies.
 * @param world - The physics world.
 * @param bodyA - Parent body.
 * @param bodyB - Child body.
 * @param type - Constraint type.
 * @param options - Pivot and axis options.
 * @param limits - Optional 6DoF limits.
 */

external fun createPhysicsConstraint(
    world: PhysicsWorld,
    bodyA: PhysicsBody,
    bodyB: PhysicsBody,
    type: PhysicsConstraintType,
    options: PhysicsConstraintOptions? = definedExternally,
    limits: (js.array.ReadonlyArray<PhysicsConstraintLimit>)? = definedExternally,
): PhysicsConstraint
