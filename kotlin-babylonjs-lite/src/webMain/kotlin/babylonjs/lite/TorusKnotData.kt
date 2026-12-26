// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Torus-knot mesh generator — matches Babylon.js `CreateTorusKnotVertexData` exactly.
 *
 * The knot centre-line is the (p, q) torus knot curve:
 *
 *   getPos(angle):
 *     cu = cos(angle), su = sin(angle), s = (q/p) * angle
 *     x = radius * (2 + cos(s)) * 0.5 * cu
 *     y = radius * (2 + cos(s)) * 0.5 * su
 *     z = radius * sin(s) * 0.5
 *
 * A Frenet-like frame (tangent / normal / bitangent built from cross products of
 * the curve point and a nearby sample) sweeps a circle of `tube` radius around
 * the curve. Normals are computed with the area-weighted-per-face-then-normalize
 * scheme of Babylon's `VertexData.ComputeNormals` (see {@link computeNormals}),
 * NOT analytically, so the knot shades pixel-identically to Babylon.js.
 *
 * Loop bounds mirror Babylon precisely: the vertex loop runs `i <= radialSegments`
 * (with `i % radialSegments` wrap) while the index loop runs `i < radialSegments`
 * and `j < tubularSegments` (with `(j + 1) % tubularSegments` wrap).
 * /
/ ** CPU geometry for a torus knot: tightly-packed typed arrays ready for GPU upload. */

@JsPlainObject
external interface TorusKnotData {
    var positions: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    var normals: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    var uvs: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    var indices: js.typedarrays.Uint32Array<js.buffer.ArrayBuffer>
}
