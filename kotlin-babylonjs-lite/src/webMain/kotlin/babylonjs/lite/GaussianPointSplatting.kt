// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Mutable options for the opt-in WebGPU stochastic Gaussian renderer. */

@JsPlainObject
external interface GaussianPointSplatting {
    var colorRenderMode: Boolean
    var depthRenderMode: Boolean

    /**
     * Equivalent of gsLinearDepthFragment / gsAlphaBlendedDepthFragment; match the mesh's classic fragments. Used when depthRenderMode is enabled.
     * Linear mode renders opaque discs at full resolution, independently of pointScale/renderScale; alphaBlended retains the stochastic weighted depth mean.
     */

    var depthVisualization: String /* "none" | "linear" | "alphaBlended" */
    var pointScale: Double
    var renderScale: JsAny /* number | "auto" */
    var occlusionCulling: Boolean

    /** Per-pixel samples after which accumulation stops; changing it resumes or stops without invalidating samples. */

    var maxAccumFrames: Double

    /** Experimental: reproject accumulated samples when the camera or target moves instead of restarting, so noise is confined to disocclusions. */

    var temporalReprojection: Boolean
    val progress: GaussianPointSplattingProgress?
}
