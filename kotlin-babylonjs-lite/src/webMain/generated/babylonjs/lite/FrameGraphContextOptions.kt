// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for a standalone frame-graph rendering context. */

@JsPlainObject
external interface FrameGraphContextOptions {
    /** Label used for diagnostics and GPU resource naming. */

    var name: String?

    /** Context clear color metadata; individual tasks still control their own render-target clears. */

    var clearColor: (web.gpu.GPUColorDict)?

    /** Per-frame callback invoked before the frame graph executes; use it to update uniforms or other task inputs. */

    var update: ((deltaMs: Double) -> Unit)?
}
