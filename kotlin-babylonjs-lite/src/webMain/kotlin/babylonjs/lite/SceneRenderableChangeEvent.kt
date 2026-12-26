// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A committed membership change in one of a scene's custom-renderable collections. */

@JsPlainObject
external interface SceneRenderableChangeEvent<T : JsAny?> {
    val type: String /* "added" | "removed" */
    val entity: T
}
