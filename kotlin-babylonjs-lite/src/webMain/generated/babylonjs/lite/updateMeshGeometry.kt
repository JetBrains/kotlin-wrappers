// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Replace every attribute + index value of a tightly-packed procedural mesh without replacing its GPU
 *  buffers. Counts and optional-attribute presence must match the existing geometry; use
 *  `resizeMeshGeometry` when topology/layout changes. Stable buffer identities keep cached render/shadow
 *  bundles valid, while retained CPU geometry + bounds keep detailed picking and recovery exact. */

external fun updateMeshGeometry(
    engine: EngineContext,
    mesh: Mesh,
    positions: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>,
    normals: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>,
    indices: js.typedarrays.Uint32Array<js.buffer.ArrayBuffer>,
    uvs: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)? = definedExternally,
    uvs2: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)? = definedExternally,
    tangents: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)? = definedExternally,
    colors: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)? = definedExternally,
)
