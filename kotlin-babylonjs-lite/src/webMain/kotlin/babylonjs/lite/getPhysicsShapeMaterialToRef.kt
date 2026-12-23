// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Read material into out and return it. Requires a live shape reached through a live body.
 * Shape material is region-independent and shared by every body/instance using the shape.
 */

external fun getPhysicsShapeMaterialToRef(
    world: PhysicsWorld,
    shape: PhysicsShape,
    `out`: PhysicsShapeMaterial,
): PhysicsShapeMaterial
