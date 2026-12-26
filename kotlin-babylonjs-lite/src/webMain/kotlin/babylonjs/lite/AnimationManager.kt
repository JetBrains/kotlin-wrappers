// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Owns a set of {@link AnimationTask}s and ticks them, either manually or via its own requestAnimationFrame loop. */

@JsPlainObject
external interface AnimationManager {
    var animations: js.array.ReadonlyArray<AnimationTask>
    var fixedDeltaMs: Double
    var running: Boolean
    val engine: EngineContext?

    /** Called after each autonomous tick with the step (in ms) that was applied. */

    val onUpdate: ((deltaMs: Double) -> Unit)?
}
