// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylon.lite

/**
 * Create a picking ray from screen coordinates.
 * Uses left-handed coordinates with WebGPU reverse-Z 0-to-1 depth range.
 */

external fun createPickingRay(x: Double, y: Double, vpMatrix: Mat4, width: Double, height: Double): Ray
