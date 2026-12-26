// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Give the medium a colour at every point before scene registration. Install it after any fog-light
 *  selection (lights, shadow controls, clustered lights); fog without one selects its sun.
 *  The colour is applied while integrating each froxel, so temporal history and composition are unchanged
 *  and changing the colour never discards history. It is sampled once per froxel: colour detail finer than a
 *  froxel is not resolved.
 */

external fun enableVolumetricFogColorField(fog: VolumetricFog, `field`: VolumetricFogColorField)
