// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Creates an animation task that invokes `update` each tick.
 *  @param update - Callback that advances the task by the frame delta.
 *  @param options - Optional category and dispose hook.
 *  @returns The new, active animation task. */

external fun createAnimationTask(
    update: AnimationTaskUpdate,
    options: AnimationTaskOptions? = definedExternally,
): AnimationTask
