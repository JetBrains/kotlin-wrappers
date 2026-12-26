// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for an AO-only, full-resolution frame-graph task. */

@JsPlainObject
external interface SsaoTaskConfig {
    var name: String?

    /** Single-sample depth attachment produced before this task. */

    var depthTexture: RenderTarget

    /** Optional signed unit normals, matching the depth target's pixel dimensions. */

    var normalTexture: RenderTarget?

    /** Coordinate space of supplied normals. Default "view". */

    var normalSpace: (String /* "view" | "world" */)?
    var camera: Camera

    /** Spatial sampling preset. Default "high" (18 samples per evaluated pixel). */

    var quality: SsaoQuality?
    var radius: Double?

    /** Normalized strength, 0..1. */

    var intensity: Double?

    /** Reconstruction is enabled by default. False selects spatial-only output; options configure history and object velocity. */

    var temporal: (JsAny /* boolean | SsaoTemporalOptions */)?
}
