// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for `createScreenSpaceGlobalIlluminationPostProcessTask`. */

@JsPlainObject
external interface ScreenSpaceGlobalIlluminationPostProcessTaskConfig {
    var name: String?

    /** Scene color + depth target already rendered this frame (single-sample). Sampled at the ray-hit UV for indirect color. */

    var sourceTexture: RenderTarget

    /** Depth attachment source, when different from `sourceTexture` (must be single-sample). */

    var depthTexture: RenderTarget?
    var camera: Camera

    /** Composite destination. `null`/omitted composites over `sourceTexture`'s own target size. Must differ from `sourceTexture`. */

    var targetTexture: RenderTarget?
    var resolutionScale: Double?
    var intensity: Double?
    var stepCount: Double?

    /** Independently seeded hemisphere rays traced per effect pixel. */

    var rayCount: Double?
    var rayLength: Double?
    var thickness: Double?
    var bias: Double?
    var fadeStart: Double?
    var fadeEnd: Double?
    var edgeFade: Double?
    var temporalWeight: Double?
    var temporalSamples: Double?
    var resetVersion: Double?

    /** `"accumulate"` adds the bounce onto `targetTexture`'s existing content (required; may be multisampled), keeping its alpha. */

    var composition: (String /* "none" | "additive" | "color-bleed" | "accumulate" */)?

    /** Diffuse albedo of the receivers (single-sample, e.g. a geometry-renderer ALBEDO attachment). Multiplies the bounce in
     *  the additive and accumulate compositions; without it every receiver reflects like a white surface. */

    var albedoTexture: RenderTarget?
    var colorBleedGain: Double?
    var colorBleedMax: Double?
}
