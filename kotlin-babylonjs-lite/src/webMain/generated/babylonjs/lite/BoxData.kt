// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * CreateBox — procedural box mesh matching Babylon.js MeshBuilder.CreateBox()
 *
 * Generates a unit box (size=1, extends from -0.5 to 0.5) with:
 * - 24 vertices (4 per face × 6 faces)
 * - 36 indices (2 triangles per face × 6 faces)
 * - Per-face normals (axis-aligned)
 *
 * Face order matches Babylon exactly: +Z, -Z, +X, -X, +Y, -Y
 */

@JsPlainObject
external interface BoxData {
    var positions: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    var normals: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    var uvs: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    var indices: js.typedarrays.Uint32Array<js.buffer.ArrayBuffer>
    var vertexCount: Double
    var indexCount: Double
}
