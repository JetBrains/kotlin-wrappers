// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Add a box obstacle to a tile-cache navmesh. The navmesh must have been
 * built with `maxObstacles > 0`. The tile cache is fully updated before
 * returning (matching BJS Addons default behavior).
 *
 * @param halfExtents - box half-size on each axis
 * @param angle - rotation around the Y axis, in radians
 */

external fun addBoxObstacle(plugin: NavigationPlugin, position: Vec3, halfExtents: Vec3, angle: Double): ObstacleHandle
