// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Register a new async task owned by `block`. Returns the task (with a unique
 *  token) so the caller can stash handles on `task.state`. A block may own
 *  several concurrent tasks. */

external fun addPending(
    ctx: FgContext,
    block: FgBlock,
    state: (js.objects.Record<JsString, JsAny?>)? = definedExternally,
): FgPendingTask
