// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A frame-graph task that records an ordered list of draws into one render pass on one target. */

external interface RenderDrawTask : Task {
    val draws: js.array.ReadonlyArray<RenderDraw>

    /** Current target; change it with {@link setRenderDrawTaskTarget}. */

    val target: RenderTarget

    /** Load op of the next frames: `true` clears, `false` keeps the target's contents. */

    var clear: Boolean
    var clearColor: web.gpu.GPUColorDict
}
