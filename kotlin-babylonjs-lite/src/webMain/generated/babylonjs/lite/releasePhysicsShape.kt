// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Release a collision shape's native handle, freeing its WASM memory. Only call once no body still
 * references the shape (e.g. after {@link removePhysicsBody}). Useful when rebuilding a changing set of
 * static colliders so their shapes don't accumulate.
 * @param world - The physics world.
 * @param shape - The shape to release.
 */

external fun releasePhysicsShape(world: PhysicsWorld, shape: PhysicsShape)
