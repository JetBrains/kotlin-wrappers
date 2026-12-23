// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Something that draws itself into a render pass. The bind() method returns a
 *  DrawBinding capturing target-specific GPU state and the per-frame draw closure. */

external interface Renderable {
    /** Sort key for draw order (lower = drawn first). Default: 100 (opaque), 200 (transparent). */

    val order: Double

    /** Whether this renderable is transparent (auto-derived from material). */

    val isTransparent: Boolean

    /** Reference to the source mesh (for distance sort + material-change detection). */

    val mesh: Mesh?

    /**
     * Resolve target-specific GPU state (pipeline) and return a `DrawBinding` whose
     * `draw` closure captures that state. Called by the render pass task at build/insert
     * time. The scene bind group (group 0) is set once per pass by the task — renderables
     * never see it. Renderables that need to participate in multiple passes with different
     * target formats should pick the appropriate pipeline based on `target`.
     */

    fun bind(engine: EngineContext, target: RenderTargetSignature): DrawBinding
}
