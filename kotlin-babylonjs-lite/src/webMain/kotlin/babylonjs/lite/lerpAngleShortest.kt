// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Blend an angle (radians) toward a goal along the shortest arc, correctly
 * handling wrap-around past `±PI` (e.g. `3.1 -> -3.1` takes the short way). This
 * is the lightweight alternative to quaternion slerp when only a single angle is
 * being interpolated. The result is not normalized to any particular range.
 * @param current - The current angle, in radians.
 * @param goal - The goal angle, in radians.
 * @param t - The interpolation weight (typically from {@link expDampFactor}).
 * @returns The new angle, stepped `t` of the way along the shortest arc.
 */

external fun lerpAngleShortest(current: Double, goal: Double, t: Double): Double
