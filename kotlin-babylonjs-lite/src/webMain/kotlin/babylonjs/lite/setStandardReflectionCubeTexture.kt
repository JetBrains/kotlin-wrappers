// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Set the cube reflection texture on `mat` (environment reflection sampled along the
 *  view-reflection vector). Reads `mat.reflectionLevel` for intensity. Registers the
 *  cube-reflection extension globally (idempotent). Call before the scene is first
 *  built.
 *
 *  Obtain `texture` from `loadCubeTexture()`:
 *
 * ```ts
 * setStandardReflectionCubeTexture(mat, await loadCubeTexture(engine, "/env/sky"));
 * ```
 */

external fun setStandardReflectionCubeTexture(mat: StandardMaterialProps, texture: CubeTexture?)
