// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Set the emissive texture on `mat`; its sample is added to `mat.emissiveColor`. A
 *  depth-sampled texture (`_sampleType === "depth"`) automatically switches the binding
 *  to unfilterable-float with a non-filtering sampler. Registers the emissive extension
 *  globally (idempotent). Call before the scene is first built. */

external fun setStandardEmissiveTexture(mat: StandardMaterialProps, texture: Texture2D?)
