// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Add chromatic dispersion to `mat`'s refraction: the refracted ray is split into
 *  per-RGB indices of refraction. `dispersion` is Babylon's empirical dispersion
 *  strength (glTF's `KHR_materials_dispersion.dispersion` maps to `20 / dispersion`).
 *  Requires transmission and volume — use with {@link setPbrTransmission} and a
 *  `subsurface.thickness`. Call before the scene is first built. */

external fun setPbrDispersion(mat: PbrMaterialPropsPartial_44, dispersion: Double)
