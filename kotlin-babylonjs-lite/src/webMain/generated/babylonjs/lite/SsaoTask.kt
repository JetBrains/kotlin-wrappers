// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Plain state and the standard frame-graph lifecycle; output is AO visibility, not scene color. */

external interface SsaoTask : Task {
    val depthTexture: RenderTarget

    /** Signed normal input, or null to reconstruct from depth. Changes reset temporal history. */

    var normalTexture: RenderTarget?
    val camera: Camera
    val outputTexture: RenderTarget

    /** Stable reconstruction settings. Disable explicitly for spatial-only output; reset history with resetSsaoTemporal. */

    val temporal: SsaoTemporalSettings
    var enabled: Boolean

    /** Spatial sampling preset, independent of temporal history and working resolution. */

    var quality: SsaoQuality
    var radius: Double

    /** Normalized strength, 0..1. */

    var intensity: Double
}
