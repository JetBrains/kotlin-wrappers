// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for a depth-resolve frame-graph task. */

@JsPlainObject
external interface DepthResolveTaskConfig {
    var name: String?

    /** Multisampled source render target whose DEPTH attachment is resolved (must have sampleCount \> 1). */

    var sourceTexture: RenderTarget

    /** Single-sample destination render target whose DEPTH attachment receives the resolved depth. */

    var targetTexture: RenderTarget
}
