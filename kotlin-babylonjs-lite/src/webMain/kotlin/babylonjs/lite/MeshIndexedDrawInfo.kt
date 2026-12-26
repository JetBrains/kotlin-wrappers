// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** CPU-visible draw information. GPU-authored counts are unknown, not capacity estimates. */

@JsPlainObject
external interface MeshIndexedDrawInfo {
    val mode: String /* "direct" | "indirect" */
    val indexCapacity: Double
    val indexCount: Double?
    val instanceCount: Double?
}
