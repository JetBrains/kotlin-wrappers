// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Morph target GPU data — delta storage buffer + weights storage buffer.
 *  Created by createMorphTargets() in morph/create-morph-targets.ts.
 *  Attached to mesh.morphTargets. */

@JsPlainObject
external interface MorphTargetData {
    /** Per-target names, index-aligned with targets and weights, when supplied by the source. */

    val names: (js.array.ReadonlyArray<JsString>)?

    /** Read-only storage buffer: 6 f32 per (target, vertex) — position xyz then normal xyz. */

    val deltasBuffer: web.gpu.GPUBuffer
    val count: Double

    /** Read-only storage buffer: 16-byte header (count, vertexCount) + one f32 weight per target. */

    val weightsBuffer: web.gpu.GPUBuffer
    val targets: js.array.ReadonlyArray<MorphTargetData_25>
    val weights: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
}
