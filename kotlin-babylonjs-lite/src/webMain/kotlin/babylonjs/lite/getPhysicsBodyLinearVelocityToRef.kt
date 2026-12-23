// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Read linear velocity (m/s) into out and return it. Requires a live world/body.
 * Region-independent; defaults to instance 0. Out-of-range indices are undefined behavior.
 */

external fun getPhysicsBodyLinearVelocityToRef(
    world: PhysicsWorld,
    body: PhysicsBody,
    `out`: Vec3,
    instanceIndex: Double? = definedExternally,
): Vec3
