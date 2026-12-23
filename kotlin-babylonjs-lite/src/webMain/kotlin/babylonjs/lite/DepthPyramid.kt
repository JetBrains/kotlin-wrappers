// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A rebuildable hierarchical depth pyramid. Create with `createDepthPyramid`; drive its per-frame build with
 *  `createDepthPyramidTask` (in-frame) or by calling `build()` yourself. */

external interface DepthPyramid {
    /** `r32float`, full mip chain at the source size, nearest sampler. `nearestFarthest`: `rg32float` from half the
     *  source size (level k reduces 2^(k+1)×2^(k+1) source texels; `source` is the full-resolution level). Bind to a
     *  material; read `textureLoad(tex, coord, mip)`.
     *  A `resize()` replaces this wrapper (new identity) — re-read it and re-bind after a resize. */

    val texture: Texture2D

    /** Number of mip levels in the current pyramid. */

    val mipCount: Double

    /** Source depth width the pyramid is built for (`resize`). */

    val width: Double

    /** Source depth height the pyramid is built for (`resize`). */

    val height: Double

    /** The depth texture the last `build` read, null before the first one. */

    val source: Texture2D?

    /** Re-derive the pyramid from `depthTexture` (a `texture_depth_2d` of the pyramid's source size). Pass the frame
     *  `encoder` to record the COPY/REDUCE passes in-frame (e.g. after a depth prepass, before the consumer that
     *  samples the pyramid); omit it to run on a private encoder + submit immediately. */

    fun build(depthTexture: Texture2D, encoder: (web.gpu.GPUCommandEncoder)? = definedExternally)

    /** Reallocate the pyramid texture for a new source size (call when the source depth target resizes). No-op if
     *  unchanged. Mint a new `texture` wrapper on a real change; safe to call any time (does not destroy the old
     *  texture while a consumer still references it). */

    fun resize(width: Double, height: Double)

    /** Release the pyramid's base texture ref (frees the GPU texture once no consumer holds it). */

    fun dispose()
}
