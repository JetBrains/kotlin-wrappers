// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * `findClosestPointWithin` without per-call result-wrapper allocation: writes the snapped point into
 * `out` and returns whether the query succeeded. Identical semantics otherwise (explicit search box,
 * failure reported instead of an unspecified point).
 */

external fun findClosestPointWithinInto(
    plugin: NavigationPlugin,
    position: Vec3,
    halfExtents: Vec3,
    `out`: Vec3,
): Boolean
