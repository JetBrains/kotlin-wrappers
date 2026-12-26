// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A successful path may be partial; check complete before treating the destination as reachable. */

@JsPlainObject
external interface NavcatPathResult {
    var success: Boolean
    var complete: Boolean
    var points: js.array.ReadonlyArray<NavcatPathPoint>
    var nodeRefs: js.array.ReadonlyArray<JsNumber>
    var revision: Double
}
