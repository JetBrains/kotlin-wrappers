// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Handle to the WebGPU engine — pure state, no attached methods.
 *
 * The engine owns its {@link DeviceContext} and all device-scoped GPU resources (textures,
 * buffers, pipelines, bind groups). It also **is itself a {@link SurfaceContext}** bound to the
 * canvas passed into `createEngine` — the primary surface. Additional canvases can be
 * attached via `createSurface(engine, canvas, ...)`; GPU resources are shared across all
 * surfaces because they're device-scoped, while each surface owns its own swapchain
 * context.
 */

@JsPlainObject
external interface EngineContext : SurfaceContext {
    /** Device owned by this engine and destroyed by `disposeEngine`, whether it was passed in
     *  from `createDevice` or acquired by `createEngine`. */

    val device: DeviceContext

    /** Rendering surfaces attached to this engine, in registration order. Index 0 is
     *  the engine itself (the primary surface) — the tuple type guarantees at least
     *  one entry so `engine.surfaces[0]` is always defined. Use
     *  `createSurface(engine, canvas, ...)` to append more. */

    val surfaces: js.array.VariadicTuple /* [SurfaceContext, SurfaceContext[]] */

    /** Number of GPU draw calls in the latest {@link renderFrame} call, summed across its selected surfaces. */

    var drawCallCount: Double

    /** Instrumented GPU interval for the last measured frame, in milliseconds — from the beginning of
     *  the opening marker dispatch through the end of the closing marker dispatch, including every command
     *  recorded for the frame and the two marker dispatches themselves. It is 0 until the first measured
     *  frame and while timing is disabled. Readback is asynchronous and does not stall rendering. */

    var gpuFrameTimeMs: Double

    /**
     * When true, world matrices are computed using Float64 intermediate precision
     * and downcast to Float32 at GPU upload time. Defaults to false.
     */

    var useHighPrecisionMatrix: Boolean

    /**
     * When true, every scene on this engine uses the floating-origin (eye-relative
     * upload) trick to render large-world coordinates without F32 jitter. Requires
     * `useHighPrecisionMatrix: true`. Defaults to false.
     *
     * LWR is engine-wide: all scenes created against this engine inherit the
     * mode. The LWR runtime module (`large-world/floating-origin.js`) is
     * dynamically imported during `createEngine` only when this flag is true,
     * so non-LWR engines never pull the module into their bundle.
     */

    var useFloatingOrigin: Boolean
}
