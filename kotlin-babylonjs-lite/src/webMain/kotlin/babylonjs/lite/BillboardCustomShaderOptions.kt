// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createBillboardCustomShader}. */

@JsPlainObject
external interface BillboardCustomShaderOptions {
    /** WGSL fragment body. See the module docs for the in-scope identifiers. */

    val fragment: String

    /** Extra textures, in binding order. Each contributes a `texture_2d` + `sampler`. */

    val extraTextures: (js.array.ReadonlyArray<BillboardCustomTexture>)?
}
