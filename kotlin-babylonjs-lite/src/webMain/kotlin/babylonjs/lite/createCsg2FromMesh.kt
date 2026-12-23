// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Builds a {@link Csg2Solid} from a mesh's CPU geometry, baking its world transform.
 * @param mesh - Source mesh; must retain CPU positions, normals, and indices.
 * @param materialSlot - Material slot index (0 to 65535) tagged onto the solid's triangles.
 * @returns A CSG2 solid; call {@link disposeCsg2} when finished to free WASM memory.
 */

external fun createCsg2FromMesh(mesh: Mesh, materialSlot: Double? = definedExternally): Csg2Solid
