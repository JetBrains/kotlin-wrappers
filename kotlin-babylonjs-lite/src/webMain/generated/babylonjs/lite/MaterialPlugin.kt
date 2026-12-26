// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Plain-data material plugin. All behaviour is via optional function members. */

external interface MaterialPlugin {
    /** Stable identifier. Factored into the pipeline cache key. */

    val name: String

    /** Lower runs first. Default 500. */

    var priority: Double?

    /** Default true when attached. A disabled plugin contributes no shader code
     *  but still changes the pipeline cache key (so toggling forces a rebuild). */

    var isEnabled: Boolean?

    /** Re-upload this plugin's Standard-material UBO values before every rendered frame.
     *  PBR plugin values already follow the material UBO's versioned update path. */

    var `dynamic`: Boolean?

    /** Static defines folded into the pipeline cache key (and available to the
     *  plugin when it builds its custom code). */

    var defines: (js.objects.Record<JsString, JsAny /* boolean | number */>)?

    /** Return WGSL snippets keyed by injection point, or null. */

    fun getCustomCode(shaderType: String /* "vertex" | "fragment" */): js.objects.Record<MaterialPluginPoint, JsString>

    /** Declare custom UBO fields appended to the host material's uniform buffer. */

    fun getUniforms(): MaterialPlugin_24

    /** Declare custom vertex-to-fragment varyings. */

    fun getVaryings(): js.array.ReadonlyArray<PluginVaryingDecl>

    /** Declare custom texture/sampler bindings. */

    fun getSamplers(): js.array.ReadonlyArray<PluginSamplerDecl>

    /** Write this plugin's UBO slice. `offsets` maps field name → byte offset. */

    fun writeUbo(
        `data`: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>,
        offsets: js.collections.ReadonlyMap<JsString, JsNumber>,
    )

    /** Emit texture bindings in the same order as {@link getSamplers}. */

    fun bindTextures(`out`: js.array.ReadonlyArray<PluginTextureBinding>)

    /** Enumerate textures for acquire/release bookkeeping. */

    fun getActiveTextures(`out`: js.array.ReadonlyArray<Texture2D>)
}
