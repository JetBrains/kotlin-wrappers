// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A fullscreen post-process pass that samples a source texture, applies a fragment shader, and writes to an output target. */

external interface PostProcessTask : Task {
    var sourceSamplingMode: PostProcessSamplingMode
    var targetTexture: RenderTarget?
    var resolveTexture: RenderTarget?
    var alphaMode: PostProcessAlphaMode
    var viewport: NormalizedViewport?
    var clear: Boolean
    var outputTexture: RenderTarget

    /** Recompute and upload the pass's uniform buffer from current settings. Call after mutating effect parameters. */

    fun updateUniforms()
    var sourceTexture: RenderTarget
}
