// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** One outstanding async task (a delay, an animation). The unique `token`
 *  enables precise cancellation and lets a block own several tasks at once. */

external interface FgPendingTask {
    val blockId: String

    /** Unique per task; a block may own several concurrently. */

    val token: Double
    var canceled: Boolean

    /** Set by a def's `onTick` when the task has finished; compacted out after
     *  the frame's pending loop. */

    var done: Boolean

    /** Task-local state (e.g. `remainingMs`, `delayIndex`, animation handle). */

    var state: js.objects.Record<JsString, JsAny?>
}
