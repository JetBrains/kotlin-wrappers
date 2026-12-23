// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A committed membership change in one of a scene's custom-renderable collections. */

external interface SceneRenderableChangeEvent<T : JsAny?> {
    val type: String /* "added" | "removed" */
    val entity: T
}
