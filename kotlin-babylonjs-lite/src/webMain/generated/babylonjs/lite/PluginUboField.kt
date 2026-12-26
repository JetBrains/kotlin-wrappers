// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A custom uniform contributed by a plugin. The WGSL `type` is used verbatim
 *  (e.g. "vec4<f32>", "f32", "mat4x4<f32>") inside the host material's UBO. */

@JsPlainObject
external interface PluginUboField {
    val name: String
    val type: String

    /** Shader stages that read this field. Defaults to "fragment". */

    val visibility: (String /* "vertex" | "fragment" | "vertex-fragment" */)?
}
