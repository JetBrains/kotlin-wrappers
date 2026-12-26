// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for `createEffectRenderer`. */

@JsPlainObject
external interface EffectRendererOptions {
    /** Label for GPU resources. Defaults to the effect's own name. */

    var name: String?

    /** Whether to clear the swapchain before drawing. Defaults to `true`. */

    var clear: Boolean?

    /** Clear colour. Defaults to opaque black. */

    var clearColor: (web.gpu.GPUColorDict)?

    /**
     * Per-frame callback invoked just before the effect is drawn, receiving the
     * frame delta in milliseconds. Use it to update uniforms (e.g. time, animation
     * state). This is the effect-path equivalent of a scene's `onBeforeRender`.
     */

    var update: ((deltaMs: Double) -> Unit)?
}
