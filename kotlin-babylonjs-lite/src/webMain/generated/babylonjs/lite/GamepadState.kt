// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Application-owned gamepad snapshot. Unknown mappings remain explicit. */

@JsPlainObject
external interface GamepadState {
    /** Browser-provided device identifier. */

    var id: String

    /** Browser slot index. */

    var index: Double

    /** Only standard guarantees standard button/axis positions. */

    var mapping: web.gamepad.GamepadMappingType

    /** Browser-provided update timestamp. */

    var timestamp: Double

    /** Copied raw axis values; the application chooses dead zones. */

    var axes: js.array.ReadonlyArray<JsNumber>

    /** Copied button values, pressed state and touch state. */

    var buttons: js.array.ReadonlyArray<GamepadButtonState>
}
