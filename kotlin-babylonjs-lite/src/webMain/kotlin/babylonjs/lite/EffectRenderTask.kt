// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A frame-graph task that renders an `EffectWrapper` as a fullscreen pass into an offscreen `RenderTarget`. */

external interface EffectRenderTask : Task {
    /** Optional draw region, normalized to the target (origin bottom-left, like a camera viewport). When set, the
     *  fullscreen pass only rasterizes this rectangle (a scissor; the target is still cleared whole when `clear` is on);
     *  an empty rectangle draws nothing. `null`/absent draws the whole target. Plain data: update it any frame. */

    var scissor: NormalizedViewport?
}
