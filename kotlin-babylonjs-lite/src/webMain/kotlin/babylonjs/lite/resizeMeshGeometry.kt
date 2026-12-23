// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Replace a mesh's GPU geometry IN PLACE with new (possibly larger or smaller) buffers, reusing the
 *  same Mesh object so existing references to it (scene entries, shadow-caster lists, materials) stay
 *  valid. Unlike `updateMeshPositions`, this REALLOCATES the GPU buffers, so it's the way to GROW a
 *  dynamically-generated mesh past its original vertex/index capacity (e.g. an ever-larger bridge whose
 *  box budget overflows). The old GPU buffers are destroyed to free device memory. Recomputes bounds. */

external fun resizeMeshGeometry(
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
