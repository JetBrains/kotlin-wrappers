// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Subscribe to the loss of the engine's device, whether or not device-lost recovery is enabled; with recovery,
 * the callback runs once per lost device, before the replacement is requested. Returns the unsubscribe function.
 */

external fun onEngineDeviceLost(engine: EngineContext, callback: EngineDeviceLostCallback): () -> Unit
