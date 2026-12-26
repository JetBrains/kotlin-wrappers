// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Set the opacity texture on `mat`, which multiplies alpha. Reads `mat.opacityLevel`
 *  for intensity and `mat.opacityFromRGB` to derive opacity from RGB luminance instead
 *  of the `.a` channel. Registers the opacity extension globally (idempotent). Call
 *  before the scene is first built. */

external fun setStandardOpacityTexture(mat: StandardMaterialProps, texture: Texture2D?)
