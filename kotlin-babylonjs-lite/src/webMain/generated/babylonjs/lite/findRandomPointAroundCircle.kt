// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Return a random point on the navmesh inside a circle of `radius` around `position`.
 * Determinism: seeded by Recast's internal RNG; call `setNavigationRandomSeed`
 * to make results reproducible across runs.
 */

external fun findRandomPointAroundCircle(plugin: NavigationPlugin, position: Vec3, radius: Double): Vec3
