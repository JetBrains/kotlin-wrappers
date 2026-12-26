// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for `createScreenSpaceAmbientOcclusionPostProcessTask`. */

@JsPlainObject
external interface ScreenSpaceAmbientOcclusionPostProcessTaskConfig {
    var name: String?

    /** Scene color + depth target already rendered this frame (single-sample). */

    var sourceTexture: RenderTarget

    /** Depth attachment source, when different from `sourceTexture` (must be single-sample). */

    var depthTexture: RenderTarget?

    /** Must use a fullscreen viewport (omitted, or x/y = 0 and width/height = 1). */

    var camera: Camera

    /** Composite destination. `null`/omitted composites over `sourceTexture`; must differ from it. */

    var targetTexture: RenderTarget?

    /** Optional single-sample resolve destination for a multisampled target. */

    var resolveTexture: RenderTarget?
    var resolutionScale: Double?
    var intensity: Double?

    /** Composition subtraction applied after intensity. */

    var base: Double?

    /** World-space search radius in scene units. */

    var radius: Double?

    /** Minimum view-direction cosine considered an occluding horizon. */

    var bias: Double?
    var power: Double?
    var sliceCount: Double?
    var stepCount: Double?
    var fadeStart: Double?
    var fadeEnd: Double?
    var temporalWeight: Double?
    var temporalSamples: Double?
    var resetVersion: Double?
    var composition: (String /* "none" | "multiply" */)?
}
