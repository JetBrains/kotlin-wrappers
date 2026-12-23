// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Re-upload (part of) a mesh's NORMAL buffer — the twin of `updateMeshPositions` for dynamically
 *  re-generated geometry whose per-vertex normals change (e.g. a swept tube re-fitted each rebuild).
 *  No-op if the mesh was created without normals. Zero-allocation GPU upload only. */

external fun updateMeshNormals(
    engine: EngineContext,
    mesh: Mesh,
    normals: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>,
    vertexOffset: Double? = definedExternally,
    vertexCount: Double? = definedExternally,
    sourceVertexOffset: Double? = definedExternally,
)
