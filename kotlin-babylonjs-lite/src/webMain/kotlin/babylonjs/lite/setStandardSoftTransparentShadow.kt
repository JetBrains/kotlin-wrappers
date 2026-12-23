// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Make `mat` cast a partial shadow proportional to its opacity, like BJS
 *  `ShadowGenerator.enableSoftTransparentShadow`: the shadow-map pass of every filter (PCF, CSM and ESM)
 *  discards its fragments with an ordered 8x8 dither whose density follows `alpha` (times the opacity
 *  texture, if any), and the filter averages the pattern into a soft shadow. The material's own rendering
 *  is unchanged. Call before the scene is first built. */

external fun setStandardSoftTransparentShadow(mat: StandardMaterialProps)
