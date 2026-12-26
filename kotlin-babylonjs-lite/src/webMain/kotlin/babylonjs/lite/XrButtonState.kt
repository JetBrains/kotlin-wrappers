// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** State of a single controller button/trigger for the current frame. */

@JsPlainObject
external interface XrButtonState {
    /** True while the button is fully pressed. */

    var pressed: Boolean

    /** True while the button is touched (capacitive), if the hardware reports it. */

    var touched: Boolean

    /** Analog value in `[0, 1]` (1 for digital buttons when pressed). */

    var value: Double
}
