// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Re-upload (part of) a mesh's UV buffer — the twin of `updateMeshNormals`/`updateMeshColors` for
 *  dynamically re-generated geometry whose per-vertex UVs change (e.g. a procedural mesh whose parts
 *  carry per-rebuild UV payloads). The uv attribute is vec2 (8 bytes/vertex). No-op if the mesh was
 *  created without UVs. Zero-allocation GPU upload only. */

external fun updateMeshUvs(
    engine: EngineContext,
    mesh: Mesh,
    uvs: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>,
    vertexOffset: Double? = definedExternally,
    vertexCount: Double? = definedExternally,
    sourceVertexOffset: Double? = definedExternally,
)
