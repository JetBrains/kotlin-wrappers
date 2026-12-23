// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A composite depth-of-field post-process task: circle-of-confusion → CoC-weighted blur pyramid → merge. */

external interface DepthOfFieldPostProcessTask : Task {
    var sourceTexture: RenderTarget
    var targetTexture: RenderTarget?
    var outputTexture: RenderTarget
    var lensSize: Double
    var fStop: Double
    var focusDistance: Double
    var focalLength: Double

    /** Recompute and upload the uniforms of every sub-pass (CoC, blurs, merge). */

    fun updateUniforms()
    var sourceSamplingMode: PostProcessSamplingMode?

    /** Optional single-sample resolve destination when the output target is multisampled. */

    var resolveTexture: RenderTarget?
    var alphaMode: PostProcessAlphaMode?
    var viewport: NormalizedViewport?

    /** Clear the target before drawing. Set false when several viewport passes share a target. */

    var clear: Boolean?
}
