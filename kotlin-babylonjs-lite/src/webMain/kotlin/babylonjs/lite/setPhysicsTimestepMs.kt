// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Sets the fixed simulation timestep used by each world step, in **milliseconds** (matching
 * {@link SceneContext.fixedDeltaMs}). Pass `0` to make the world step at the real per-frame delta
 * instead of a fixed step. See {@link setPhysicsTimestep} for the seconds-based equivalent.
 * @param world - The physics world.
 * @param fixedDeltaMs - Fixed step in milliseconds (e.g. `1000 / 60`), or `0` to use the frame delta.
 */

external fun setPhysicsTimestepMs(world: PhysicsWorld, fixedDeltaMs: Double)
