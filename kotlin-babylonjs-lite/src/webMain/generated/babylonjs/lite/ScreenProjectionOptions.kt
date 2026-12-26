// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Dimensions and active backing-pixel viewport used by world-to-screen projection. */

@JsPlainObject
external interface ScreenProjectionOptions {
    /** Active viewport in canvas backing pixels, with its origin at the top left. */

    var viewport: PixelViewport

    /** Full canvas backing-store width in device pixels. */

    var backingWidth: Double

    /** Full canvas backing-store height in device pixels. */

    var backingHeight: Double

    /** World-space position represented by zero in the supplied matrices. Omit for absolute-world matrices. */

    var worldOrigin: Vec3?

    /** Canvas-relative CSS width. Must be supplied together with {@link cssHeight}. */

    var cssWidth: Double?

    /** Canvas-relative CSS height. Must be supplied together with {@link cssWidth}. */

    var cssHeight: Double?
}
