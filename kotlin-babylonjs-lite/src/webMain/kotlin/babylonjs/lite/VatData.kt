// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** VAT (Vertex Animation Texture) GPU data — BAKED skinning. Attached to `mesh.vat` by vat/vat-baker.ts.
 *  The skeletal animation is pre-evaluated into `texture` (one frame per row); the shader reads bone
 *  matrices from the current frame's row instead of a live per-frame upload, so the mesh thin-instances.
 *  Reuses the same joints/weights vertex-buffer field names as SkeletonData so the renderable binds either. */

@JsPlainObject
external interface VatData {
    val boneCount: Double

    /** Baked bone-matrix texture: rgba32float, (boneCount*4) × frameCount, one animation frame per row
     *  (identical per-row layout to the live bone texture in skeleton/create-skeleton.ts). */

    val texture: web.gpu.GPUTexture
    val frameCount: Double

    /** UBO consumed by the VAT vertex fragment: `params` vec4 = (fromRow, toRow, frameOffset, fps);
     *  `clock` vec4 .x = elapsed seconds. Advanced by the VAT manager (vat/vat-baker.ts). */

    val settingsBuffer: web.gpu.GPUBuffer
    val jointsBuffer: web.gpu.GPUBuffer
    val weightsBuffer: web.gpu.GPUBuffer
    val joints1Buffer: (web.gpu.GPUBuffer)?
    val weights1Buffer: (web.gpu.GPUBuffer)?

    /** Optional per-instance VAT params texture (rgba32float, (2*instanceCount) x 1): TWO texels per
     *  thin-instance — A=(fromRow,toRow,offset,fps), B=(fromRow,toRow,blend,fps) — so each instance plays
     *  its own clip + phase (and can blend two clips) from the one shared baked texture. Present + the mesh
     *  thin-instanced ⇒ the VAT vertex path reads its frame rows from this texture indexed by
     *  `@builtin(instance_index)` instead of the shared settings UBO. Set via the VatHandle. */

    var instanceTexture: (web.gpu.GPUTexture)?
}
