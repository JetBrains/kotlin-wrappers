// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for `createDepthPyramidTask` reading a render target's depth attachment (e.g. a geometry renderer's
 *  `geometryDepthTexture`); the pyramid follows the target's size. */

@JsPlainObject
external interface DepthPyramidRenderTargetTaskOptions {
    /** Frame-graph task name (shown in GPU timings). Default `"depth-pyramid"`. */

    var name: String?

    /** The pyramid to build each frame. The task ADOPTS it — the frame graph disposes it on graph dispose, so do
     *  not also dispose it yourself. */

    var pyramid: DepthPyramid

    /** The render target whose single-sample depth attachment is this frame's source. Return `null` to skip the
     *  build this frame. */

    var source: () -> RenderTarget
}
