// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A screen-space ambient-occlusion frame-graph task. Mutable fields are sampled fresh each frame. */

external interface ScreenSpaceAmbientOcclusionPostProcessTask : Task {
    val sourceTexture: RenderTarget
    val depthTexture: RenderTarget
    val targetTexture: RenderTarget?
    var resolveTexture: RenderTarget?
    var camera: Camera
    var outputTexture: RenderTarget

    /** The resolved occlusion target (`rg16float`: occlusion amount in `.r`, view distance in `.g`). */

    val occlusionTexture: RenderTarget
    var enabled: Boolean
    var resolutionScale: Double
    var intensity: Double
    var base: Double
    var radius: Double
    var bias: Double
    var power: Double
    var sliceCount: Double
    var stepCount: Double
    var fadeStart: Double
    var fadeEnd: Double
    var temporalWeight: Double
    var resetVersion: Double
}
