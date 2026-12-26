// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Decoded `xr-standard` controller state for one input source. Every field is
 * nullable because a given device may not expose that button/axis pair; callers
 * should null-check before reading. Index conventions follow the WebXR
 * `xr-standard` gamepad mapping.
 */

@JsPlainObject
external interface XrControllerComponents {
    /** `"left"`, `"right"`, or `"none"`. */

    val handedness: XrHandedness

    /** Primary trigger — `buttons[0]`. */

    val trigger: XrButtonState?

    /** Grip / squeeze — `buttons[1]`. */

    val squeeze: XrButtonState?

    /** Touchpad press — `buttons[2]`. */

    val touchpad: XrButtonState?

    /** Thumbstick press — `buttons[3]`. */

    val thumbstick: XrButtonState?

    /** Primary face button (A / X) — `buttons[4]`. */

    val buttonA: XrButtonState?

    /** Secondary face button (B / Y) — `buttons[5]`. */

    val buttonB: XrButtonState?

    /** Touchpad `[x, y]` in `[-1, 1]` — `axes[0], axes[1]`. */

    val touchpadAxes: (js.array.Tuple2<JsNumber, JsNumber>)?

    /** Thumbstick `[x, y]` in `[-1, 1]` — `axes[2], axes[3]`. */

    val thumbstickAxes: (js.array.Tuple2<JsNumber, JsNumber>)?
}
