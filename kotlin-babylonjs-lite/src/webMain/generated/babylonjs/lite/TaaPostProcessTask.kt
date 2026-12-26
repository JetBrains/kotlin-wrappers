// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A Temporal Anti-Aliasing post-process task: accumulates jittered frames into an
 *  anti-aliased image. Inject at the end of a frame-graph chain. */

external interface TaaPostProcessTask : Task {
    var sourceTexture: RenderTarget
    var targetTexture: RenderTarget?
    var outputTexture: RenderTarget

    /** Blend weight of the current frame (smaller = smoother / slower convergence). */

    var factor: Double

    /** Number of Halton jitter samples. */

    val samples: Double

    /** Reset to the current frame whenever the camera moves. */

    var disableOnCameraMove: Boolean

    /** Recompute and upload the blend pass uniforms from current settings. */

    fun updateUniforms()
    var sourceSamplingMode: PostProcessSamplingMode?

    /** Optional single-sample resolve destination when the output target is multisampled. */

    var resolveTexture: RenderTarget?
    var alphaMode: PostProcessAlphaMode?
    var viewport: NormalizedViewport?

    /** Clear the target before drawing. Set false when several viewport passes share a target. */

    var clear: Boolean?
}
