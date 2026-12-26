// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

external interface CopyToTextureTask : Task {
    var sourceTexture: RenderTarget
    var targetTexture: RenderTarget?
    var ownsTargetTexture: Boolean
    var resolveTexture: RenderTarget?
    var viewport: NormalizedViewport?
    var lodLevel: Double

    /** `resolveTexture` if set, otherwise `targetTexture`. Kept for API parity
     *  with BJS `FrameGraphCopyToTextureTask.outputTexture`. */

    val outputTexture: RenderTarget
}
