// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Compile the text pipeline a `TextRenderer` drawing to `surface` uses, ahead of its first
 * draw and without blocking.
 *
 * The first text draw otherwise creates its pipeline synchronously, and with a cold driver
 * shader cache that compile can delay the frame by tens to hundreds of milliseconds. Calling
 * this during startup lets the compile overlap other work; the result lands in the same cache
 * the renderer reads, so the first draw reuses it. A draw that needs the pipeline before the
 * compile finishes still compiles synchronously; that pipeline is kept and the asynchronous
 * result is dropped. Concurrent calls for the same pipeline share one compile.
 *
 * Pass the surface the text renderer draws to (the engine itself for the primary canvas).
 * When a text styling feature is already enabled, its pipeline is compiled as well. Scene
 * text renderables use depth- and MSAA-specific pipelines that this does not prepare.
 *
 * @param surface - Surface the text renderer draws to; its engine and render format select the pipeline.
 * @returns Resolves once the pipelines are cached for the engine's current device. Rejects if
 *   compilation fails, or if the pipeline cache is cleared or the device is replaced before
 *   the pipelines are ready.
 */

external fun prepareTextPipeline(surface: SurfaceContext): js.promise.Promise<js.void.Void>
