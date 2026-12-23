// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Resolve a Babylon-style normalized viewport to integer render-target pixels.
 *  Babylon viewport y is normalized from the bottom; WebGPU viewport/scissor y is from the top. */

external fun resolveCameraViewport(camera: Camera?, targetWidth: Double, targetHeight: Double): PixelViewport
