// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** One-shot scheduling state for a compute task on its current device. */

external interface ComputeOneShot {
    val task: ComputeTask

    /** Promise for the currently armed execution. */

    var completion: js.promise.Promise<js.void.Void>
}
