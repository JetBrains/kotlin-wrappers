// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Sweep a shape from `startPosition` to `endPosition` (orientation fixed) and return the
 * first body it hits.
 *
 * `hitPoint` is the world-space contact point on the hit body; `fraction` is where along
 * the sweep contact first occurs. Run at least one physics step first so the broadphase exists.
 * @param world - The physics world to query.
 * @param query - Swept shape, orientation, and start/end positions.
 * @returns The cast result; `hasHit` is `false` when the sweep clears every body.
 */

external fun shapeCast(world: PhysicsWorld, query: ShapeCastQuery): ShapeCastResult
