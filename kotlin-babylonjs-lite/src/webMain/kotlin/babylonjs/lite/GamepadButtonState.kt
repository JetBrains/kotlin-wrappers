// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** One copied gamepad button; independent of the browser's live object. */

@JsPlainObject
external interface GamepadButtonState {
    /** Analog value in the browser's zero-to-one range. */

    var value: Double

    /** Whether the device considers the button pressed. */

    var pressed: Boolean

    /** Whether the device reports touch contact. */

    var touched: Boolean
}
