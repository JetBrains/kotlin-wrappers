// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Minimal surface an engine sees for anything it renders. Scenes (and any other
 * future renderable thing) register themselves as a `RenderingContext` and
 * own their own update / record logic. Engine knows nothing of scene internals.
 */

external interface RenderingContext_2 {
    /** Clear color used when this context is the first active one in a frame. */

    var clearColor: web.gpu.GPUColorDict
}
