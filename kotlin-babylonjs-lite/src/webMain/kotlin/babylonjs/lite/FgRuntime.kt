// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** One graph runtime = graph + context + env, owned by the scene. */

@JsPlainObject
external interface FgRuntime {
    val graph: FgGraph
    val context: FgContext
    val env: FgEnv
    var started: Boolean
}
