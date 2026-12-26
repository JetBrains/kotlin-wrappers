// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Tracks XR input sources for a session and surfaces their poses + events. */

@JsPlainObject
external interface XrInputManager {
    /** Live list of tracked input sources (kept in sync with the session). */

    val inputSources: js.array.ReadonlyArray<XrInputSource>
}
