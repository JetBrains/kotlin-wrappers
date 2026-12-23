// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create storage for GPU timestamps written by timestamp tasks, or null when the engine's device lacks the WebGPU
 * `timestamp-query` feature.
 * @param capacity - Maximum timestamps per resolved set (1–4096); later ones are counted as dropped.
 */

external fun createComputeTimestampQuery(
    engine: EngineContext,
    capacity: Double? = definedExternally,
): ComputeTimestampQuery
