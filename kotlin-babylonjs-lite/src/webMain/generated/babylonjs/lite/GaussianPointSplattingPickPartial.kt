// Automatically generated - do not modify!

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface GaussianPointSplattingPickPartial {
    val colorRenderMode: Boolean?
    val depthRenderMode: Boolean?

    /**
     * Equivalent of gsLinearDepthFragment / gsAlphaBlendedDepthFragment; match the mesh's classic fragments. Used when depthRenderMode is enabled.
     * Linear mode renders opaque discs at full resolution, independently of pointScale/renderScale; alphaBlended retains the stochastic weighted depth mean.
     */

    val depthVisualization: (String /* "none" | "linear" | "alphaBlended" */)?
    val pointScale: Double?
    val renderScale: (JsAny /* number | "auto" */)?
    val occlusionCulling: Boolean?

    /** Per-pixel samples after which accumulation stops; changing it resumes or stops without invalidating samples. */

    val maxAccumFrames: Double?

    /** Experimental: reproject accumulated samples when the camera or target moves instead of restarting, so noise is confined to disocclusions. */

    val temporalReprojection: Boolean?
}
