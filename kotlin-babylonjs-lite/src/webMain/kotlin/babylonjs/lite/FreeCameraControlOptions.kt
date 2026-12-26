// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Keyboard customization for {@link attachConfigurableFreeControl}. */

@JsPlainObject
external interface FreeCameraControlOptions {
    /** Vertical-up key codes. Defaults to Space and PageUp. */

    var upKeys: (js.array.ReadonlyArray<JsString>)?

    /** Vertical-down key codes. Defaults to ShiftLeft, ShiftRight, and PageDown. */

    var downKeys: (js.array.ReadonlyArray<JsString>)?

    /** Held key codes that multiply movement speed. */

    var fastKeys: (js.array.ReadonlyArray<JsString>)?

    /** Movement-speed multiplier while a fast key is held. Defaults to 1. */

    var fastMultiplier: Double?
}
