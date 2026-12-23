// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Make the medium emit light at every point before scene registration. Install it after any fog-light
 *  selection; fog without one selects its sun. Emission is added while integrating each froxel and is
 *  attenuated by the fog in front of it like in-scattered light. It needs no light, is unaffected by shadows,
 *  phase and the colour field, and changing it never discards temporal history. It is sampled once per froxel:
 *  detail finer than a froxel is not resolved. Keep the integrated radiance (emission × path length) within
 *  half-float storage.
 */

external fun enableVolumetricFogEmissionField(fog: VolumetricFog, `field`: VolumetricFogEmissionField)
