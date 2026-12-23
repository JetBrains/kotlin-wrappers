// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Measure the GPU cost of `task`'s overdraw. The task must have rendered at
 * least once (bindings and scene bind group built). `repeats` defaults to 9.
 *
 * The diagnostic implementation is loaded only when the probe is called, so
 * scenes that do not opt in retain no probe runtime code.
 */

external fun measureRenderTaskOverdrawCost(
    engine: EngineContext,
    task: RenderTask,
    options: MeasureRenderTaskOverdrawCost? = definedExternally,
): js.promise.Promise<OverdrawCostMeasure>
