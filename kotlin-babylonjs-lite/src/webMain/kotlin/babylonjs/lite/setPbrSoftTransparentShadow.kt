// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Make `mat` cast a partial shadow proportional to its opacity, like BJS
 *  `ShadowGenerator.enableSoftTransparentShadow`: the shadow-map pass of every filter (PCF, CSM and ESM)
 *  discards its fragments with an ordered 8x8 dither whose density follows `alpha * baseColor alpha`, and the
 *  filter averages the pattern into a soft shadow. The material's own rendering is unchanged. Combine it with
 *  `alpha`, `alphaBlend` or an alpha cutoff as for any transparent material. Call before the scene is first built.
 *
 *  Supported on PBR materials only. */

external fun setPbrSoftTransparentShadow(mat: PbrMaterialPropsPartial_51)
