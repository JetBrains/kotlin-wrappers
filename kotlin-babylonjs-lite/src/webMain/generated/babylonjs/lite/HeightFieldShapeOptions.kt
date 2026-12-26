// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createHeightFieldShape}. */

@JsPlainObject
external interface HeightFieldShapeOptions {
    /**
     * Ground mesh whose world-space vertex grid defines the heightfield. When set, the
     * sample count, world size, and height data are derived from the mesh (the explicit
     * fields below are ignored). The mesh must be a regular `(N+1)×(N+1)` grid such as the
     * one produced by `createGroundFromHeightMap`.
     */

    var groundMesh: Mesh?

    /** Explicit: number of height samples along X. */

    var numHeightFieldSamplesX: Double?

    /** Explicit: number of height samples along Z. */

    var numHeightFieldSamplesZ: Double?

    /** Explicit: world-space size along X. */

    var heightFieldSizeX: Double?

    /** Explicit: world-space size along Z. */

    var heightFieldSizeZ: Double?

    /** Explicit: row-major height samples (`numHeightFieldSamplesX * numHeightFieldSamplesZ`). */

    var heightFieldData: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)?
}
