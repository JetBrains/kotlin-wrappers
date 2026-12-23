// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Options for {@link createBillboardCustomShader}. */

external interface BillboardCustomShaderOptions {
    /** WGSL fragment body. See the module docs for the in-scope identifiers. */

    val fragment: String

    /** Extra textures, in binding order. Each contributes a `texture_2d` + `sampler`. */

    val extraTextures: (js.array.ReadonlyArray<BillboardCustomTexture>)?
}
