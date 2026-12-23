// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Enable Havok bodies on parented scene nodes and on raw-matrix nodes (`createSceneNodeFromMatrix`).
 *
 * Without this opt-in, a body treats its node's local `position` / `rotationQuaternion` as its world
 * pose. Once enabled, node poses are converted between the node's local space and Havok world space,
 * bodies are synced parents-first, and `setPhysicsBodyTransform` takes a world-space pose. Node
 * scaling is never modified. Call before creating bodies on parented or raw-matrix nodes.
 */

external fun enableHavokParentedPhysics(world: PhysicsWorld): js.promise.Promise<js.void.Void>
