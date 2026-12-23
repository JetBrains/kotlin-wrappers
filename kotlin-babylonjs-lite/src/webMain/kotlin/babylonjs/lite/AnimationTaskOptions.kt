// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Options for {@link createAnimationTask}. */

external interface AnimationTaskOptions {
    val category: String?

    /** Called when the task is removed from its manager, allowing it to release any owned resources. */

    val dispose: ((manager: AnimationManager) -> Unit)?
}
