// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Replace one shared geometry allocation and keep every mesh in `meshes` sharing the replacement.
 *  Supply distinct, live meshes referencing the same owned, tightly-packed MeshGPU object.
 *  Owners omitted from the list keep their original geometry. */

external fun resizeSharedMeshGeometry(
    engine: EngineContext,
    meshes: js.array.ReadonlyArray<Mesh>,
    positions: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>,
    normals: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>,
    indices: js.typedarrays.Uint32Array<js.buffer.ArrayBuffer>,
    uvs: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)? = definedExternally,
    uvs2: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)? = definedExternally,
    tangents: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)? = definedExternally,
    colors: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)? = definedExternally,
)
