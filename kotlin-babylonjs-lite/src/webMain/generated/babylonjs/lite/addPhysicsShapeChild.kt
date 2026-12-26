// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Adds a child shape to a container shape with an explicit local transform.
 * @param world - The physics world.
 * @param container - Parent container shape.
 * @param child - Child shape to append.
 * @param translation - Child translation in container space.
 * @param rotation - Child rotation in container space.
 * @param scale - Child scale in container space.
 */

external fun addPhysicsShapeChild(
    world: PhysicsWorld,
    container: PhysicsShape,
    child: PhysicsShape,
    translation: Vec3? = definedExternally,
    rotation: Quat? = definedExternally,
    scale: Vec3? = definedExternally,
)
