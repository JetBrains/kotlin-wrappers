// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Re-upload (part of) a mesh's COLOR buffer — the twin of `updateMeshNormals`/`updateMeshPositions`
 *  for dynamically re-generated geometry whose per-vertex colors change (e.g. a procedural mesh whose
 *  parts are re-tinted each rebuild). The color attribute is vec4 (16 bytes/vertex). No-op if the mesh
 *  was created without colors. Zero-allocation GPU upload only. */

external fun updateMeshColors(
    engine: EngineContext,
    mesh: Mesh,
    colors: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>,
    vertexOffset: Double? = definedExternally,
    vertexCount: Double? = definedExternally,
    sourceVertexOffset: Double? = definedExternally,
)
