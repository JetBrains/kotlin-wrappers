// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** One-shot scheduling state for a compute task on its current device. */

@JsPlainObject
external interface ComputeOneShot {
    val task: ComputeTask

    /** Promise for the currently armed execution. */

    var completion: js.promise.Promise<js.void.Void>
}
