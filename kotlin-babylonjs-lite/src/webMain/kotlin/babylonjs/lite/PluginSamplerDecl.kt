// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A texture + sampler pair contributed by a plugin. `texture`/`sampler` are the
 *  WGSL variable names used by the plugin's custom code; the engine wires up the
 *  GPU bindings in declaration order from {@link MaterialPlugin.bindTextures}. */

@JsPlainObject
external interface PluginSamplerDecl {
    val texture: String
    val sampler: String

    /** Defaults to "texture_2d<f32>". */

    val textureType: (String /* "texture_2d<f32>" */)?

    /** Declare a depth texture when using `enablePbrMaterialPluginVertexData`. */

    val depthTexture: Boolean?

    /** Defaults to "sampler". */

    val samplerType: (String /* "sampler" | "sampler_non_filtering" */)?

    /** Shader stages that read this pair. Defaults to "fragment". */

    val visibility: (String /* "vertex" | "fragment" | "vertex-fragment" */)?
}
