// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Builds a {@link CsgSolid} from a mesh's CPU geometry, baking its world transform.
 * @param mesh - Source mesh; must retain CPU positions, normals, and indices.
 * @param materialSlot - Material slot index tagged onto every generated polygon.
 * @returns A CSG solid usable with {@link csgUnion}, {@link csgSubtract}, and {@link csgIntersect}.
 */

external fun createCsgFromMesh(mesh: Mesh, materialSlot: Double? = definedExternally): CsgSolid
