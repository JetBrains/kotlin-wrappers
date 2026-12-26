// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Resolve whether a given immersive session mode is supported, combining the
 * WebXR device check, the draft WebGPU-binding check, and the UA's
 * `isSessionSupported` answer. Never throws — returns `false` on any failure.
 *
 * @param mode - `"immersive-vr"` or `"immersive-ar"`.
 */

external fun isXrSessionSupported(mode: XrSessionMode): js.promise.Promise<JsBoolean>
