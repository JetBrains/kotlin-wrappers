// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Select independent media for the existing shared fog integration before registration.
 *  Set legacy density to zero and albedo to white; select lights before this enabler.
 *  Use an explicit global volume for any height fog.
 *  The sum of enabled volume maxima must fit fog.maxDensity.
 *  Volumes combine in selection order through their blend modes; at most four distinct density-mask textures.
 *  Incompatible with environment ambient. Masked volumes do not support device-loss recovery.
 */

external fun enableVolumetricFogVolumes(fog: VolumetricFog, volumes: js.array.ReadonlyArray<FogVolume>)
