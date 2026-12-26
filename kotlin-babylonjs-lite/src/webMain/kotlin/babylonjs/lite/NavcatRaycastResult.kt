// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Surface raycast snapshot; fraction is 1 and normal is zero on a miss. */

@JsPlainObject
external interface NavcatRaycastResult {
    var hit: Boolean
    var fraction: Double
    var position: Vec3
    var normal: Vec3
    var nodeRefs: js.array.ReadonlyArray<JsNumber>
}
