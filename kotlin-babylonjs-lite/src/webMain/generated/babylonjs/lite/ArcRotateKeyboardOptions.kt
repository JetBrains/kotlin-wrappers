// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for opt-in arc-rotate keyboard controls. */

@JsPlainObject
external interface ArcRotateKeyboardOptions {
    /** Direction mappings. Omitted fields retain their Arrow-key defaults. */

    var keys: ArcRotateKeyboardMappings?

    /** Prevent browser defaults for mapped keydown/keyup events. Default: `true`. */

    var preventDefault: Boolean?

    /** Rotation divisor; higher values rotate more slowly. Default: `100`. */

    var angularSensitivity: Double?

    /** Panning divisor; higher values pan more slowly. Default: `50`. */

    var panningSensitivity: Double?

    /** Zooming divisor; higher values zoom more slowly. Default: `25`. */

    var zoomingSensitivity: Double?
}
