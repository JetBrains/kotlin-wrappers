// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Blend a scalar toward a goal by weight `t`.
 * @param current - The current value.
 * @param goal - The goal value.
 * @param t - The interpolation weight (typically from {@link expDampFactor}).
 * @returns `current + (goal - current) * t`.
 */

external fun dampScalar(current: Double, goal: Double, t: Double): Double
