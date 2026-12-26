// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Options for {@link createGridMaterial}. Mirrors Babylon.js `GridMaterial`:
 * an unlit, procedural object-space grid. All fields are optional and fall back
 * to the Babylon defaults.
 */

@JsPlainObject
external interface GridMaterialOptions {
    val name: String?

    /** Background color between the lines. Default black `[0,0,0]`. */

    val mainColor: GridVec3?

    /** Color of the grid lines. Default teal `[0,0.5,0.5]`. */

    val lineColor: GridVec3?

    /** Spacing of the grid in object-space units. Default `1`. */

    val gridRatio: Double?

    /** Object-space offset added before computing the grid. Default `[0,0,0]`. */

    val gridOffset: GridVec3?

    /** Every Nth line is a major line. Rounded with `Math.round`. Default `10`. */

    val majorUnitFrequency: Double?

    /** Visibility of the minor (non-major) lines, `0..1`. Default `0.33`. */

    val minorUnitVisibility: Double?

    /** Opacity of the grid outside of the lines. `<1` enables the transparent path. Default `1`. */

    val opacity: Double?

    /** Cosine-based antialiasing of the lines. Default `true`. */

    val antialias: Boolean?

    /** Premultiply rgb by alpha (transparent path only). Default `false`. */

    val preMultiplyAlpha: Boolean?

    /** Combine axes with `max` instead of additive sum. Default `false`. */

    val useMaxLine: Boolean?

    /** Optional opacity texture; its `.a` channel multiplies the final opacity. */

    val opacityTexture: Texture2D?

    /** Per-material visibility multiplier applied to the final alpha. Default `1`. */

    val visibility: Double?

    /** Cull back faces. Default `true`. */

    val backFaceCulling: Boolean?
}
