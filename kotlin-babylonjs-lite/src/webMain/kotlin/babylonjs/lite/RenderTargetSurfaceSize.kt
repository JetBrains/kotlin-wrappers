// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Surface-relative render-target dimensions. The scale is applied to the live
 *  surface backing size on every build, floored per axis, and clamped to at
 *  least one pixel. */

@JsPlainObject
external interface RenderTargetSurfaceSize {
    val surface: SurfaceContext
    val scale: Double
}
