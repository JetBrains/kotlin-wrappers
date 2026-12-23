// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Set the engine's primary-surface swapchain backing-store size directly, in device
 *  pixels. Convenience wrapper around `setSurfaceSize(engine, w, h)` since the engine
 *  *is* its own primary surface — for auxiliary surfaces, prefer calling `setSurfaceSize`
 *  on the specific target. */

external fun setEngineSize(engine: EngineContext, widthPx: Double, heightPx: Double)
