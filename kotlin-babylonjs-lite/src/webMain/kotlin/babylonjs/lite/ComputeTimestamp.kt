// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** One GPU timestamp written by a timestamp task. */

@JsPlainObject
external interface ComputeTimestamp {
    /** Name of the timestamp task that wrote it. */

    val name: String

    /** GPU milliseconds since the first timestamp of the same resolved set. */

    val ms: Double
}
