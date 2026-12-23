// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A composite post-process task that extracts highlights, blurs them, and merges the glow back over the source image. */

external interface BloomPostProcessTask : Task {
    var sourceTexture: RenderTarget
    var targetTexture: RenderTarget?
    var outputTexture: RenderTarget
    var weight: Double
    var kernel: Double
    var threshold: Double
    var exposure: Double
    val bloomScale: Double

    /** Recompute and upload the uniforms of all sub-passes (extract, blur X/Y, merge) from current settings. */

    fun updateUniforms()
    var sourceSamplingMode: PostProcessSamplingMode?

    /** Optional single-sample resolve destination when the output target is multisampled. */

    var resolveTexture: RenderTarget?
    var alphaMode: PostProcessAlphaMode?
    var viewport: NormalizedViewport?

    /** Clear the target before drawing. Set false when several viewport passes share a target. */

    var clear: Boolean?
}
