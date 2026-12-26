// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for `createDepthPyramidTask` reading a sampled depth texture. */

@JsPlainObject
external interface DepthPyramidTaskOptions {
    /** Frame-graph task name (shown in GPU timings). Default `"depth-pyramid"`. */

    var name: String?

    /** The pyramid to build each frame. The task ADOPTS it — the frame graph disposes it on graph dispose, so do
     *  not also dispose it yourself. */

    var pyramid: DepthPyramid

    /** The live source depth texture for this frame (e.g. a depth-prepass target). Return `null` to skip the
     *  build this frame (e.g. before the source exists, or when nothing consumes the pyramid). */

    var source: () -> Texture2D
}
