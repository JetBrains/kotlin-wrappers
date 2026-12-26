// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Sets gravity for the world, or for a single region when `worldPosition` is given.
 * Passing a position is useful for planetary scenarios where gravity direction varies by location.
 * @param world - The physics world.
 * @param gravity - Gravity acceleration in m/s².
 * @param worldPosition - Optional world position selecting the region to update; omit to update all regions.
 */

external fun setPhysicsGravity(world: PhysicsWorld, gravity: Vec3, worldPosition: Vec3? = definedExternally)
