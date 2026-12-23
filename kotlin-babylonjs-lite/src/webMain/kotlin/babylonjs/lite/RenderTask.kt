// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A frame-graph task that records a single `RenderPass`, binds the scene's `RenderTarget`, and draws renderables into it. */

external interface RenderTask : Task {
    /** Live configuration and output binding: rt is the primary output, rst its optional resolve, and depth a separate depth output.
     *  Target layout changes require rebuilding dependent tasks. */

    val config: RenderTaskConfig

    /** App-driven execute gate, default true. When false the pass is skipped entirely — no
     *  attachment load, no MSAA resolve, no draws. The owner that KNOWS the task's content toggles
     *  this (e.g. when its last mesh hides); the engine never scans bindings to decide. Disabling a
     *  task that owns its target leaves the target's previous content stale — meant for overlay
     *  tasks (`sharedRt`/`clr: false`), where skipping is a semantic no-op. */

    var enabled: Boolean?
}
