// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Turn `mat` into a shadow-only receiver: the surface is invisible except where a
 *  shadow is cast on it, where it appears in `options.color` (black by default).
 *  Mirrors BJS `BackgroundMaterial.shadowOnly`. Requires `receiveShadows` on the mesh
 *  and at least one shadow-casting light. Call on the material returned by
 *  `createPbrMaterial` (or on the props before creating it). */

external fun setShadowOnly(mat: PbrMaterialPropsPartial_55, options: ShadowOnlyOptions? = definedExternally)
