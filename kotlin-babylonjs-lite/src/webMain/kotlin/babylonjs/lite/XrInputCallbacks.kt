// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Optional callbacks fired by the input manager during a session. */

@JsPlainObject
external interface XrInputCallbacks {
    /** Fired when the session's input-source list changes (connect/disconnect). */

    var onInputSourcesChange: ((added: js.array.ReadonlyArray<XrInputSource>, removed: js.array.ReadonlyArray<XrInputSource>) -> Unit)?
    var onSelectStart: ((input: XrInputSource) -> Unit)?

    /** Fired on a completed primary action (trigger). */

    var onSelect: ((input: XrInputSource) -> Unit)?
    var onSelectEnd: ((input: XrInputSource) -> Unit)?
    var onSqueezeStart: ((input: XrInputSource) -> Unit)?

    /** Fired on a completed squeeze action (grip). */

    var onSqueeze: ((input: XrInputSource) -> Unit)?
    var onSqueezeEnd: ((input: XrInputSource) -> Unit)?
}
