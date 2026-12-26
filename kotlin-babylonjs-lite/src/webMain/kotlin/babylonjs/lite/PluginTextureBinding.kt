// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A texture binding emitted by {@link MaterialPlugin.bindTextures}. Public types
 *  only — no raw GPU handles (GUIDANCE §4d). The engine reads `texture.view` /
 *  `texture.sampler` internally. */

@JsPlainObject
external interface PluginTextureBinding {
    val texture: Texture2D
}
