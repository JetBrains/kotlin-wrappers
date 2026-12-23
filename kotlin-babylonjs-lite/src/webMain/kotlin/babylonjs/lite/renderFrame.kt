// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Render one frame through one shared command encoder and queue submission.
 *
 * Omitting `surfaces` renders every registered engine surface in registration order.
 * Pass a non-empty readonly tuple to render an explicit subset instead. Engine ownership
 * is checked because mixing devices would otherwise produce cryptic WebGPU validation
 * failures; callers must keep the tuple registered through the call and unique.
 */

external fun renderFrame(
    engine: EngineContext,
    delta: Double,
    surfaces: (js.array.VariadicTuple /* [SurfaceContext, SurfaceContext[]] */)? = definedExternally,
)
