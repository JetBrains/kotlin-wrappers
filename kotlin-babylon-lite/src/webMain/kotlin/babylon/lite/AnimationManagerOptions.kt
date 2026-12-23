// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylon.lite

/** Options for {@link createAnimationManager}. */

external interface AnimationManagerOptions {
    val engine: EngineContext?
    val fixedDeltaMs: Double?

    /** Called after each autonomous tick with the step (in ms) that was applied. */

    val onUpdate: ((deltaMs: Double) -> Unit)?
}
