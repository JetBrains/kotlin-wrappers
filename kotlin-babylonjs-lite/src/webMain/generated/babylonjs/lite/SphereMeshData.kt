// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Procedural UV sphere — matches Babylon MeshBuilder.CreateSphere defaults.
 *  Generates vertex positions, normals, and indices for a unit sphere.
 *  Left-handed winding (CCW front face) to match Babylon. */

@JsPlainObject
external interface SphereMeshData {
    var positions: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    var normals: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    var uvs: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    var indices: js.typedarrays.Uint32Array<js.buffer.ArrayBuffer>
    var vertexCount: Double
    var indexCount: Double
}
