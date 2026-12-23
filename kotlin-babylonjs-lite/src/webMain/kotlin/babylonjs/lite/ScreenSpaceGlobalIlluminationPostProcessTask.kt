// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A screen-space global-illumination frame-graph task. Mutable fields are sampled fresh each frame. */

external interface ScreenSpaceGlobalIlluminationPostProcessTask : Task {
    val sourceTexture: RenderTarget
    val depthTexture: RenderTarget
    val targetTexture: RenderTarget?
    var outputTexture: RenderTarget

    /** The resolved, temporally stable indirect-illumination target (`rgba16float`: color in `.rgb`, view distance in `.a`). */

    val illuminationTexture: RenderTarget

    /** Receiver albedo multiplying the bounce, or null. */

    val albedoTexture: RenderTarget?
    var enabled: Boolean
    var intensity: Double
    var stepCount: Double
    var rayCount: Double
    var rayLength: Double
    var thickness: Double
    var bias: Double
    var fadeStart: Double
    var fadeEnd: Double
    var edgeFade: Double
    var temporalWeight: Double
    var colorBleedGain: Double
    var colorBleedMax: Double
    var resetVersion: Double
}
