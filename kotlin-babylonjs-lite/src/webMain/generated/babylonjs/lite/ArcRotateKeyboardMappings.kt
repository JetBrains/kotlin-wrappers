// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Keyboard direction mappings, matched against {@link KeyboardEvent.code}. */

@JsPlainObject
external interface ArcRotateKeyboardMappings {
    /** Rotate or pan left. Default: `["ArrowLeft"]`. */

    var left: (js.array.ReadonlyArray<JsString>)?

    /** Rotate or pan right. Default: `["ArrowRight"]`. */

    var right: (js.array.ReadonlyArray<JsString>)?

    /** Rotate up, pan up, or zoom in. Default: `["ArrowUp"]`. */

    var up: (js.array.ReadonlyArray<JsString>)?

    /** Rotate down, pan down, or zoom out. Default: `["ArrowDown"]`. */

    var down: (js.array.ReadonlyArray<JsString>)?
}
