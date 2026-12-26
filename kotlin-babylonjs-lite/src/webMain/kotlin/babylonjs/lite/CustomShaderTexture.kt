// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** One extra texture bound after the atlas. In WGSL it becomes `<name>Tex` + `<name>Samp`. */

@JsPlainObject
external interface CustomShaderTexture {
    /** Identifier used in WGSL: becomes `<name>Tex` (texture) and `<name>Samp` (sampler). */

    val name: String
    val texture: Texture2D
}
