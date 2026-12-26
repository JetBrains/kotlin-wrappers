// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Something that runs before the main render pass (shadow maps, compute, etc.). */

external interface PrePassRenderable {
    /** Execute pre-pass work (e.g., render shadow depth map + blur). Returns the number of GPU draw calls issued. */

    fun execute(encoder: web.gpu.GPUCommandEncoder, engine: EngineContext): Double
}
