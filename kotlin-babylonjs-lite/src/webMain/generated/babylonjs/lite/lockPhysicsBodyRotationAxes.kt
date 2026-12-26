// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Lock angular motion around selected body-local axes.
 * Havok represents a locked angular degree of freedom with zero inertia.
 * Locks are cumulative and remain active when the body's mass properties are rebuilt.
 */

external fun lockPhysicsBodyRotationAxes(
    world: PhysicsWorld,
    body: PhysicsBody,
    axes: js.array.ReadonlyArray<PhysicsRotationAxis>,
)
