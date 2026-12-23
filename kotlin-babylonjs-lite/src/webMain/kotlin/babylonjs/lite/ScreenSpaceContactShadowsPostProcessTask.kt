// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A screen-space contact-shadows frame-graph task. Mutable fields are sampled fresh each frame. */

external interface ScreenSpaceContactShadowsPostProcessTask : Task {
    val sourceTexture: RenderTarget
    val depthTexture: RenderTarget
    val targetTexture: RenderTarget?
    var outputTexture: RenderTarget

    /** The resolved, temporally stable contact-occlusion target (`rg16float`: occlusion in `.r`, view distance in `.g`). */

    val shadowTexture: RenderTarget
    var enabled: Boolean
    var intensity: Double
    var tint: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var stepCount: Double
    var maxDistance: Double
    var thickness: Double
    var bias: Double
    var normalBias: Double
    var temporalWeight: Double
    var spatialRadius: Double
    var resetVersion: Double
    val lightDirection: ScreenSpaceContactShadowsPostProcessTask_38
}
