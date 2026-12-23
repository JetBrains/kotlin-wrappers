// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * `navRayBlocked` without per-call wrapper allocation. Same fail-closed semantics: an unresolvable
 * start polygon and a wall at the origin (`t = 0`) are BLOCKED; only a successful query whose hit
 * parameter proves "reached the end" (finite `t > 1`) is clear.
 */

external fun navRayBlockedFast(plugin: NavigationPlugin, start: Vec3, end: Vec3): Boolean
