// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Enable independent contact-refinement POM, or disable it with null.
 * Call before registerScene(); texture or active-variant changes require rebuildMaterial().
 * Scalar updates to an already-active variant can use markMaterialUboDirty().
 * Existing normal maps are sampled at displaced UVs; mesh depth is unchanged. */

external fun setPbrParallaxOcclusion(material: PbrMaterialProps, props: ParallaxOcclusionProps?)
