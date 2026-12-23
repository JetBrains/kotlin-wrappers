// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Release all engine-owned GPU resources (device + every attached surface's swapchain
 *  context). Rendering contexts own their own GPU resources (frame graphs, render
 *  targets) and dispose them separately. */

external fun disposeEngine(engine: EngineContext)
