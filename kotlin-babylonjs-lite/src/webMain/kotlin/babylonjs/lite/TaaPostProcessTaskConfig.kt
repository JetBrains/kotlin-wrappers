// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for `createTaaPostProcessTask`. */

@JsPlainObject
external interface TaaPostProcessTaskConfig : PostProcessTaskSettings {
    /** The render task that draws the scene into `sourceTexture`. TAA jitters this
     *  task's camera projection each frame (mirrors BJS `FrameGraphTAATask.objectRendererTask`). */

    var sourceRenderTask: RenderTask

    /** Blend weight of the current frame against the accumulated history (default: 0.05). */

    var factor: Double?

    /** Number of jitter samples in the Halton sequence (default: 8). */

    var samples: Double?

    /** Force a one-frame reset (output == current) whenever the camera moves (default: true).
     *  Avoids ghosting while the view changes. */

    var disableOnCameraMove: Boolean?
}
