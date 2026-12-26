// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Settings returned by {@link enableScreenSpaceReflectionReducedResolution}. Mutable. */

@JsPlainObject
external interface ScreenSpaceReflectionReducedResolutionSettings {
    /** Whether rays and the roughness filter run at the reduced resolution; false traces every pixel again. */

    var enabled: Boolean

    /** Tracing resolution relative to the inputs, per axis: 0.5 (default) traces one ray per 2×2 pixels, 0.25 one per
     *  4×4 pixels. A quarter is for rough reflections, which it barely changes at about two thirds of the half-resolution
     *  cost; mirror reflections lose detail finer than four pixels. */

    var scale: Double /* 0.5 | 0.25 */
}
