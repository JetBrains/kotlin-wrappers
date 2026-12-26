// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A Subpixel Morphological Anti-Aliasing post-process task. */

external interface SmaaPostProcessTask : Task {
    var sourceTexture: RenderTarget

    /** These four are narrowed to non-optional (as `PostProcessTask` does) because `record()`
     *  forwards them to the presenting pass every frame, so mutating them genuinely takes effect. */

    var targetTexture: RenderTarget?
    var viewport: NormalizedViewport?
    var clear: Boolean
    var alphaMode: PostProcessAlphaMode
    var outputTexture: RenderTarget

    /** Luma difference that counts as an edge. Call `updateUniforms()` after changing it. */

    var threshold: Double

    /** How far the pattern search runs along an edge, in pixels. Shallow-angle edges make long
     *  runs, so raising this can matter on hard-surface content. Call `updateUniforms()` after. */

    var maxSearchSteps: Double

    /** Whether 45-degree patterns are detected. Call `updateUniforms()` after changing it. */

    var diagonalDetection: Boolean

    /** Shortest diagonal run that counts as a 45-degree pattern. Call `updateUniforms()` after. */

    var minDiagonalRun: Double

    /** Whether axis-aligned corner-pattern attenuation is enabled. Call `updateUniforms()` after. */

    var cornerDetection: Boolean

    /** Whether the source texture is an sRGB view. Call `updateUniforms()` after changing it. */

    var sourceIsSrgb: Boolean

    /** Whether blending commits to the stronger axis. Call `updateUniforms()` after changing it. */

    var dominantAxisBlend: Boolean

    /** Intermediate edge and weight targets, exposed for debugging the filter. */

    val edgesTexture: RenderTarget
    val weightsTexture: RenderTarget

    /** Re-upload the pass uniforms. Required after mutating any of `threshold`, `maxSearchSteps`,
     *  `diagonalDetection`, `minDiagonalRun`, `cornerDetection`, `sourceIsSrgb` or
     *  `dominantAxisBlend`. */

    fun updateUniforms()
    var sourceSamplingMode: PostProcessSamplingMode?

    /** Optional single-sample resolve destination when the output target is multisampled. */

    var resolveTexture: RenderTarget?
}
