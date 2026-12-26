// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Subscribe to GPU errors that no error scope caught on the engine's device, and on any device that
 * device-lost recovery installs later. WebGPU otherwise only logs them, and a broken pipeline renders
 * nothing without failing. Returns the unsubscribe function.
 */

external fun onEngineGpuError(engine: EngineContext, callback: EngineGpuErrorCallback): () -> Unit
