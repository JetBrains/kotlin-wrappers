// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A live handle to one named Node Material input (uniform or texture). Set
 *  `value` for scalar/vector inputs or `texture` for `texture2d` inputs; writes
 *  flag the material UBO dirty so the change is uploaded next frame. */

@JsPlainObject
external interface NodeInputHandle {
    val type: String /* "f32" | "vec2f" | "vec3f" | "vec4f" | "texture2d" */
    var value: (JsAny /* number | number[] */)?
    var texture: Texture2D?
}
