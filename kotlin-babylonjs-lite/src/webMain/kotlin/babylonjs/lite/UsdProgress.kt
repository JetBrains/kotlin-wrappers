// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Progress of a USD import. OpenUSD extraction runs in a worker. */

@JsPlainObject
external interface UsdProgress {
    var phase: String /* "fetching" | "initializing" | "staging" | "extracting" | "materializing" */
    var message: String
}
