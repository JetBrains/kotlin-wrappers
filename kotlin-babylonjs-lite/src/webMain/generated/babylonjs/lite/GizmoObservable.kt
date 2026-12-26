// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Tiny single-event observable used by gizmos/pointer-drag (no dependency on
 *  BJS's Observable, no module-level allocations). */

open external class GizmoObservable<T : JsAny?> {
    fun add(cb: (arg: T) -> Unit): () -> Unit
    fun notify(arg: T)
    fun clear()
}
