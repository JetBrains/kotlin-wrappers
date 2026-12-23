// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Polymorphic interface that all frame-graph tasks implement: records `Pass` objects during `record()` and is executed once per frame. */

external interface Task {
    val name: String

    /** Runtime frame-graph execution gate; undefined means enabled. When false, the frame graph keeps the task recorded
     *  and its resources alive but skips every pass or built-in `execute()` call for that frame. This is
     *  independent from any task-specific `enabled` state whose disabled transition may still execute work. */

    var executionEnabled: Boolean?

    /** Engine captured at task creation. */

    val engine: EngineContext

    /** Owning scene for scene-bound tasks. Undefined for scene-less standalone frame graphs. */

    val scene: SceneContext?

    /** Called once when the frame graph is built. Must complete synchronously. */

    fun record()

    /** Optional fast path for built-in tasks that execute without recorded Pass objects. */

    fun execute(): Double

    /** Free all GPU resources owned by this task. */

    fun dispose()
}
