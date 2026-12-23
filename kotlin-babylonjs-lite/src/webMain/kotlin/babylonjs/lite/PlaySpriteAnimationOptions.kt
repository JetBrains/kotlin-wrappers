// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Optional callbacks and behaviour applied when starting a sprite frame animation. */

external interface PlaySpriteAnimationOptions {
    /** Optional. Called once when a non-looping animation reaches its last frame. */

    val onEnd: (() -> Unit)?
    val removeWhenFinished: Boolean?
}
