// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createAnimationTask}. */

@JsPlainObject
external interface AnimationTaskOptions {
    val category: String?

    /** Called when the task is removed from its manager, allowing it to release any owned resources. */

    val dispose: ((manager: AnimationManager) -> Unit)?
}
