// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Independently implemented contact-refinement parallax occlusion mapping.
 * Displaces surface texture coordinates, not mesh geometry or fragment depth. */

@JsPlainObject
external interface ParallaxOcclusionProps {
    /** Filterable height texture. Use a linear format for RGB height channels. */

    val heightTexture: Texture2D

    /** World-space height range. Default 0.05; zero disables displacement. */

    val heightScale: Double?

    /** Placement of the height range: 0 below the mesh, 1 above it. Default 0. */

    val heightCenter: Double?

    /** Channel containing height, clamped to [0, 1]. Default "r". */

    val heightChannel: (String /* "r" | "g" | "b" | "a" */)?

    /** Coarse-step budget at normal incidence; fewer steps are taken when the ray crosses fewer height texels. Integer [1, 64]. Default 8. */

    val minSteps: Double?

    /** Coarse-step budget at grazing incidence. Integer [minSteps, 64]. Default 32. */

    val maxSteps: Double?

    /** Maximum subdivisions of the first contact interval, reached by bisection and stopped once it spans one pixel. Integer [1, 32]. Default 8. */

    val refinementSteps: Double?
}
