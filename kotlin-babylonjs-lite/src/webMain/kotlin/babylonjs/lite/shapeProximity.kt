// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Find the closest point between a query shape and the nearest body in the world.
 *
 * The query shape is positioned at `position`/`rotation` and tested against the world's
 * broadphase. When a body is found within `maxDistance`, `inputHitPoint` is the closest
 * point on the query shape and `hitPoint` is the closest point on the hit body (world
 * space). Run at least one physics step first so the broadphase exists.
 * @param world - The physics world to query.
 * @param query - Query shape, transform, and search distance.
 * @returns The proximity result; `hasHit` is `false` when nothing is within range.
 */

external fun shapeProximity(world: PhysicsWorld, query: ShapeProximityQuery): ShapeProximityResult
