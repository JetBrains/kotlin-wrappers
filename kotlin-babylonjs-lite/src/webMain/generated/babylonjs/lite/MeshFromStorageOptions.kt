// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Describes a mesh whose vertices are produced on the GPU. */

@JsPlainObject
external interface MeshFromStorageOptions {
    /** Vertex source. Must be `vertex: true`; GPU-written sources also require `writable: true`. */

    val storage: StorageBuffer

    /** Triangle indices.
     *
     *  A `Uint16Array` or `Uint32Array` is snapshotted and uploaded into a fresh index
     *  buffer owned by this mesh. The used prefix is validated for the initial upload;
     *  later changes to the caller's array do not change the uploaded topology.
     *
     *  A `StorageBuffer` created with `{ index: true }` is used in place, SHARED with
     *  every other mesh given the same allocation. That is the right form for a slab of
     *  uniform slots, where every slot's indices are byte-identical and uploading them
     *  per mesh would duplicate the same kilobytes thousands of times. A shared
     *  allocation is NOT freed with the mesh; it outlives the meshes and the caller
     *  disposes it. */

    val indices: JsAny /* Uint16Array | Uint32Array | StorageBuffer */

    /** Index format. Derived from the typed array's element size when `indices` is one
     *  (an explicit format must match);
     *  REQUIRED when `indices` is a shared allocation, whose element size is not recoverable
     *  from the allocation. A 16-bit topology declared as 32-bit fails WebGPU validation with
     *  a size complaint that points at the buffer rather than at the format. */

    val indexFormat: (web.gpu.GPUIndexFormat)?

    /** Number of indices to draw. Required when `indices` is a shared allocation, since
     *  its byte length is padded and need not equal the draw count. Defaults to the
     *  typed array's length. Must be a positive integer within the source capacity.
     *  Every used typed-array index must be less than `vertexCount`. */

    val indexCount: Double?

    /** Logical vertex count in this mesh's slot, used for range validation and missing-stream defaults. */

    val vertexCount: Double

    /** Byte stride of one vertex inside `storage`. A positive multiple of four within the device's vertex-stride limit. */

    val arrayStride: Double

    /** Own-property byte offsets inside one vertex. Values must be non-negative integers smaller than `arrayStride`.
     *  Omitted position, normal, and UV attributes sit at offset 0,
     *  which is the right default when a single `float32x4` position is the whole vertex.
     *
     *  Only the six streams `MeshVbLayout` describes can be offset (position, normal,
     *  tangent, uv, uv2, color); skinning attributes are not supported from a slab. */

    val attributeOffsets: (js.objects.Record<ShaderAttributeName, JsNumber>)?

    /** First vertex of this mesh within a shared allocation.
     *
     *  This is how many meshes share ONE slab: each takes a slot and addresses it
     *  through the draw call's `baseVertex`, rather than a non-zero `setVertexBuffer`
     *  bind offset (which corrupts vertex fetch on some AMD/Dawn paths). Default 0. */

    val baseVertex: Double?

    /** Analytic lower bound of the produced geometry, in mesh-local space. */

    val boundMin: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Analytic upper bound of the produced geometry, in mesh-local space. */

    val boundMax: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
}
