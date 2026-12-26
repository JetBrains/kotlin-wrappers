// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Projected world point. `x`/`y` are canvas backing pixels; `cssX`/`cssY` are
 * canvas-relative CSS pixels; `z` is WebGPU NDC depth.
 */

@JsPlainObject
external interface ScreenProjectionResult : Vec3 {
    var cssX: Double
    var cssY: Double

    /** Homogeneous clip-space W before perspective divide. */

    var clipW: Double

    /** True when the point's left-handed view-space Z is at or behind the camera plane. */

    var behindCamera: Boolean

    /** True when the point is outside any WebGPU clip plane or is non-finite. */

    var clipped: Boolean

    /** True when the point cannot appear inside the viewport's 2D rectangle, including negative clip W. */

    var offscreen: Boolean
}
