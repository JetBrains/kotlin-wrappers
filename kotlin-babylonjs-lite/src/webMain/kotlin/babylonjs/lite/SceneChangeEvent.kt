// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A committed scene-membership change. */

@JsPlainObject
external interface SceneChangeEvent {
    val type: String /* "added" | "removed" */
    val entity: SceneEntity
}
