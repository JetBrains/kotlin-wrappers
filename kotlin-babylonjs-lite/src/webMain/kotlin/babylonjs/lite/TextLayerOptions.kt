// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Initial placement and compositing options for a 2D text layer in a standalone text renderer. */

@JsPlainObject
external interface TextLayerOptions {
    /** Top-left origin (in canvas pixels) for the layer's local coordinate frame. Default (0, 0). */

    val positionPx: TextLayerOptions_61?

    /** Z-axis rotation about `positionPx`, in radians. Default 0. */

    val rotationRad: Double?

    /** Uniform scale applied to the laid-out text. Default 1. */

    val scale: Double?

    /** Sort order within a renderer (lower draws first). Default 0. */

    val order: Double?

    /** Alpha multiplier in [0, 1]. Default 1. */

    val opacity: Double?

    /** Coverage gamma for anti-aliased edges. Raises per-pixel coverage to `1/coverageGamma`
     *  before compositing, darkening/thickening anti-aliased edges to mimic the gamma-space
     *  blending used by native text renderers (DirectWrite/CoreText "stem darkening"). Only
     *  meaningful when rendering into an sRGB (linear-blended) surface, where correct linear
     *  AA otherwise makes text look lighter/thinner than gamma-space rasterizers. Values \>1
     *  thicken; 1 (default) is a no-op. Typical text values are ~1.8–2.2. */

    val coverageGamma: Double?

    /** Default true. */

    val visible: Boolean?
}
