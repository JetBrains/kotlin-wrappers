// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Optional configuration for a sprite animation manager. */

external interface SpriteAnimationManagerOptions {
    val fixedDeltaMs: Double?

    /** Optional. Called each tick of the manager's autonomous loop with the elapsed milliseconds. */

    val onUpdate: ((deltaMs: Double) -> Unit)?
}
