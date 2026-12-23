// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Bakes a transform matrix directly into a mesh's splat vertices, rewriting each splat's
 * position, scale, and orientation so the mesh renders identically with an identity transform.
 * @param mesh - Gaussian Splatting mesh to modify in place.
 * @param transform - World-space transform to bake into the splat data.
 */

external fun bakeTransformIntoVertices(mesh: GaussianSplattingMesh, transform: Mat4)
