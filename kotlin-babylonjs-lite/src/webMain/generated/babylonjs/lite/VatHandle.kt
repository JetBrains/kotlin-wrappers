// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Runtime VAT playback handle for one mesh (the analogue of BJS BakedVertexAnimationManager + the
 *  per-mesh settings). Advance `update()` each frame; set the active clip with `play()`. */

external interface VatHandle {
    /** The mesh this drives (its `mesh.vat` is set). */

    val mesh: Mesh

    /** Baked clip row map. */

    val clips: js.objects.Record<JsString, VatClip>

    /** Select the clip to play (by name) or set explicit playback params. */

    fun play(clip: String, opts: VatHandle_67? = definedExternally)

    /** Advance the animation clock by `dtSeconds` and upload it. */

    fun update(dtSeconds: Double)

    /** Enable/refresh PER-INSTANCE VAT: upload one vec4 (fromRow, toRow, timeOffset, fps) per thin-instance,
     *  so every instance plays its own clip + phase from the one shared baked texture (all instances in a
     *  single draw call). `params.length` must be `4 * instanceCount`. Call this BEFORE registerScene the
     *  first time — it sets `mesh.vat.instanceTexture`; a VAT mesh that is thin-instanced then takes the
     *  per-instance vertex path. Later calls re-upload in place. Use `clips` to look up each clip's
     *  fromRow/toRow/fps when building `params`. (Internally expanded to the dual-clip layout, blend 0.) */

    fun setInstances(params: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)

    /** PER-INSTANCE DUAL-CLIP VAT: like setInstances, but each instance carries TWO clips that are blended,
     *  so gait cross-fades stay smooth. `params.length` must be `8 * instanceCount` — two vec4s per instance:
     *  A = (fromRowA, toRowA, timeOffset, fpsA), B = (fromRowB, toRowB, blendWeight, fpsB), where blendWeight
     *  in [0,1] lerps A→B and B reuses A's timeOffset. Same per-instance VAT path as setInstances. */

    fun setInstancesBlend(params: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)
}
