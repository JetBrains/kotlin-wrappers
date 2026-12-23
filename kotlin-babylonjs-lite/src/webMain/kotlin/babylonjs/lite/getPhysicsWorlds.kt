// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Worlds created for this scene and not yet disposed, in creation order.
 * Returns a live readonly array; copy for a snapshot. Scene disposal clears the
 * list but does not dispose the worlds. Empty queries do not register anything.
 */

external fun getPhysicsWorlds(scene: SceneContext): js.array.ReadonlyArray<PhysicsWorld>
