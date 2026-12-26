// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Shared user-facing settings for a post-process pass: source/target textures, sampling, alpha mode, viewport, and clear. */

@JsPlainObject
external interface PostProcessTaskSettings {
    var name: String?
    var sourceTexture: RenderTarget
    var sourceSamplingMode: PostProcessSamplingMode?
    var targetTexture: RenderTarget?

    /** Optional single-sample resolve destination when the output target is multisampled. */

    var resolveTexture: RenderTarget?
    var alphaMode: PostProcessAlphaMode?
    var viewport: NormalizedViewport?

    /** Clear the target before drawing. Set false when several viewport passes share a target. */

    var clear: Boolean?
}
