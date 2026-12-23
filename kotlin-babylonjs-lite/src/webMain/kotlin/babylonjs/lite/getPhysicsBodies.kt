// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Bodies currently simulated by the world, in creation order. Live readonly array;
 * copy for a snapshot. Empty after disposePhysics. Thin bodies appear once;
 * use getPhysicsBodyInstanceCount for their instance count.
 */

external fun getPhysicsBodies(world: PhysicsWorld): js.array.ReadonlyArray<PhysicsBody>
