// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Sets a shape's surface material properties.
 * @param world - The physics world.
 * @param shape - The collision shape.
 * @param friction - Dynamic friction coefficient.
 * @param restitution - Bounciness in `[0, 1]`.
 * @param staticFriction - Static friction coefficient. Defaults to `friction`.
 */

external fun setPhysicsShapeMaterial(
    world: PhysicsWorld,
    shape: PhysicsShape,
    friction: Double,
    restitution: Double,
    staticFriction: Double? = definedExternally,
)
