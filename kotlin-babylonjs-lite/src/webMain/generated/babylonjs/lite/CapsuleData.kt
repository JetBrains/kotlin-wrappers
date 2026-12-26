// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * CreateCapsule — matches Babylon.js MeshBuilder.CreateCapsule default options.
 *
 * Generates a capsule (a cylinder capped by two hemispheres) or a "pill" when
 * `radiusTop`/`radiusBottom` differ. Vertex/normal/UV generation and index
 * winding are ported verbatim from `@babylonjs/core/Meshes/Builders/capsuleBuilder.js`
 * to guarantee parity. The default Y-up orientation is used (the `orientation`
 * remap of the Babylon builder is intentionally omitted to keep the API small).
 * /
/ ** Geometry buffers produced by {@link createCapsuleData}. */

@JsPlainObject
external interface CapsuleData {
    var positions: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    var normals: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    var uvs: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    var indices: js.typedarrays.Uint32Array<js.buffer.ArrayBuffer>
}
