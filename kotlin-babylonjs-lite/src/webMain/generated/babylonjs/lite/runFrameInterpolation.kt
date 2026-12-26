// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Drive a per-frame interpolation from a scene's render loop until it completes,
 * is canceled via the abort signal, or the step throws. This owns the
 * `scene._beforeRender` registration and guarantees the callback is detached on
 * every exit path (completion, cancellation, or error). It is entity-agnostic —
 * it knows nothing about cameras or transforms.
 * @param scene - The scene whose render loop advances the interpolation.
 * @param step - The per-frame update. Return `false` to finish; throw to cancel.
 * @param signal - Optional abort signal. When it aborts, the loop is detached and
 *   the returned promise rejects with the signal's reason. If it is already
 *   aborted, `step` never runs.
 * @returns A promise that resolves when `step` returns `false` (completed) and
 *   rejects if `step` throws or the signal aborts.
 */

external fun runFrameInterpolation(
    scene: SceneContext,
    step: FrameInterpolationStep,
    signal: (web.abort.AbortSignal)? = definedExternally,
): js.promise.Promise<js.void.Void>
