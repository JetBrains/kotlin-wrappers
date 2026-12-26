// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

external fun updateMeshGeometryCapacity(
    engine: EngineContext,
    mesh: Mesh,
    positions: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>,
    normals: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>,
    indices: js.typedarrays.Uint32Array<js.buffer.ArrayBuffer>,
    uvs: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)?,
    uvs2: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)?,
    tangents: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)?,
    colors: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)?,
    reserveFactor: Double?,
    ranges: MeshGeometryUpdateRanges? = definedExternally,
): MeshGeometryCapacityResult
