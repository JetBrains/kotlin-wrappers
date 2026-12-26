// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Produces the incident HDR reflection radiance of every reflective pixel (rough hits pre-filtered by the surface's
 *  roughness cone) and hit confidence in A; does not composite scene color. */

external interface ScreenSpaceReflectionTask : Task {
    val sourceTexture: RenderTarget
    val depthPyramid: DepthPyramid
    val normalTexture: RenderTarget
    val reflectivityTexture: RenderTarget
    val camera: Camera

    /** Owned rgba16float output at the inputs' resolution: RGB is the hit radiance premultiplied by confidence plus the
     *  environment weighted by one minus confidence, A the confidence. Not BRDF-weighted. */

    val outputTexture: RenderTarget
    var enabled: Boolean
    var maxDistance: Double
    var maxSteps: Double
    var thickness: Double
    var bias: Double
    var edgeFade: Double
    var maxRoughness: Double
    var roughnessFadeStart: Double
    var minReflectance: Double
    var roughnessBlur: Double
    var environment: ScreenSpaceReflectionEnvironment?
    var environmentIntensity: Double
    var environmentRotationY: Double
}
