// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for `createScreenSpaceContactShadowsPostProcessTask`. */

@JsPlainObject
external interface ScreenSpaceContactShadowsPostProcessTaskConfig {
    var name: String?

    /** Scene color + depth target already rendered this frame (single-sample). */

    var sourceTexture: RenderTarget

    /** Depth attachment source, when different from `sourceTexture` (must be single-sample). */

    var depthTexture: RenderTarget?
    var camera: Camera
    var lightDirection: ScreenSpaceContactShadowsPostProcessTaskConfig_39

    /** Composite destination. `null`/omitted composites over `sourceTexture`'s own target size. Must differ from `sourceTexture`. */

    var targetTexture: RenderTarget?
    var resolutionScale: Double?
    var intensity: Double?
    var tint: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
    var stepCount: Double?
    var maxDistance: Double?
    var thickness: Double?
    var bias: Double?
    var normalBias: Double?
    var temporalWeight: Double?
    var temporalSamples: Double?

    /** Same-surface temporal supersampling radius in effect pixels. */

    var spatialRadius: Double?
    var resetVersion: Double?
    var composition: (String /* "none" | "multiply" */)?
}
