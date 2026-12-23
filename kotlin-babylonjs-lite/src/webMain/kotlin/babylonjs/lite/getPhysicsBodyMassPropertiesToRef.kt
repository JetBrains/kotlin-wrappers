// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Read native body-local mass properties into existing caller storage, returning out.
 * Native post-lock inertia is returned (locked axes read zero); partial mass edits preserve locks.
 * Thin-instance reads default to instance 0; out-of-range indices are undefined behavior.
 * No floating-origin offset applies. Requires a live world and body.
 */

external fun getPhysicsBodyMassPropertiesToRef(
    world: PhysicsWorld,
    body: PhysicsBody,
    `out`: PhysicsMassPropertiesRequired,
    instanceIndex: Double? = definedExternally,
): PhysicsMassPropertiesRequired_23
