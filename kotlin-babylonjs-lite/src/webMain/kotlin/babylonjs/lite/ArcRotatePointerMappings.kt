// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Optional mappings for non-touch pointer buttons.
 *
 * Each field falls back independently: the primary button rotates and the
 * secondary button pans by default. Touch input is intentionally unaffected.
 */

@JsPlainObject
external interface ArcRotatePointerMappings {
    /** Gesture for `PointerEvent.button === 0`. Default: `"rotate"`. */

    var primaryButton: ArcRotatePointerAction?

    /** Gesture for `PointerEvent.button === 2`. Default: `"pan"`. */

    var secondaryButton: ArcRotatePointerAction?
}
