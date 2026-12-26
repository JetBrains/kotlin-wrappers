// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** The frame graph — an ordered list of tasks. */

external interface FrameGraph {
    /** Build (or rebuild) every task in execute order. */

    fun build()

    /** Execute every task's recorded passes. Returns total draw calls. */

    fun execute(): Double

    /** Free all GPU resources owned by the frame graph. */

    fun dispose()
}
