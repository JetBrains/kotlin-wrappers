// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a rigid body bound to a scene node, adds it to the world, and seeds it with the node's transform.
 * @param world - The physics world.
 * @param node - The scene node the body follows / drives.
 * @param motionType - Whether the body is static, animated (kinematic), or dynamic.
 * @param startsAsleep - When true, the body is added in a sleeping state.
 * @returns The created physics body handle.
 */

external fun createPhysicsBody(
    world: PhysicsWorld,
    node: SceneNode,
    motionType: PhysicsMotionType,
    startsAsleep: Boolean? = definedExternally,
): PhysicsBody
