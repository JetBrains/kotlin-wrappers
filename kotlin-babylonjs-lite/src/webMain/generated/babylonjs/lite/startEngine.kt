// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Start the render loop. Resolves after the first frame has been rendered.
 * Scenes registered via `registerScene()` before this call are included in
 * the first frame; later registrations join on subsequent frames.
 */

external fun startEngine(engine: EngineContext): js.promise.Promise<js.void.Void>
