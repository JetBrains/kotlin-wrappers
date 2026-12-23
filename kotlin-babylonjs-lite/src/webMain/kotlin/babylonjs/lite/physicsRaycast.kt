// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Cast a ray from `from` to `to` and return the first body it hits.
 *
 * `collideWith`/`membership` filter which bodies the ray can hit (by their shape filter masks).
 * For MESH shapes the hit triangle index is reported; non-mesh shapes report `-1`. Run at least
 * one physics step first so the broadphase exists.
 * @param world - The physics world to query.
 * @param from - World-space ray origin.
 * @param to - World-space ray end point.
 * @param query - Optional collision-filter masks and trigger behaviour.
 * @returns The raycast result; `hasHit` is `false` when the ray clears every matching body.
 */

external fun physicsRaycast(
    world: PhysicsWorld,
    from: Vec3,
    to: Vec3,
    query: RaycastQuery? = definedExternally,
): RaycastResult
