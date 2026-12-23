// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Whether GPU frame-time measurement is available on this engine's device — i.e. the adapter offered
 *  the WebGPU `timestamp-query` feature (requested opportunistically by {@link createEngine}). When false,
 *  {@link setGpuTimingEnabled} is a no-op and {@link EngineContext.gpuFrameTimeMs} stays 0. */

external fun isGpuTimingSupported(engine: EngineContext): Boolean
