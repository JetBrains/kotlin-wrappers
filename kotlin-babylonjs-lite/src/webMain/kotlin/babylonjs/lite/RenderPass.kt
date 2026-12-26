// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A frame-graph pass that begins a render pass into its bound `RenderTarget`, runs an execute callback, then ends the pass. */

@JsPlainObject
external interface RenderPass : Pass {
    /** Per-frame mutable state. RenderTask mirrors live scene state
     *  (e.g. `scene.clearColor` for auto-filled tasks) into these fields
     *  before iterating its passes. */

    var clearColor: web.gpu.GPUColorDict

    /** True → loadOp `"clear"`, false → `"load"` (overlay mode). */

    var clear: Boolean
}
