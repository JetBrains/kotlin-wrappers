// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a Mesh from raw geometry data + GPU device.
 *  No material is assigned — the caller must set mesh.material before adding to scene. */

external fun createMeshFromData(
    engine: EngineContext,
    name: String,
    positions: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>,
    normals: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>,
    indices: js.typedarrays.Uint32Array<js.buffer.ArrayBuffer>,
    uvs: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)? = definedExternally,
    uvs2: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)? = definedExternally,
    tangents: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)? = definedExternally,
    colors: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)? = definedExternally,
): Mesh
