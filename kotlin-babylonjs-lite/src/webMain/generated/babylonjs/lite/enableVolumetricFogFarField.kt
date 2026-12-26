// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Continue the global height fog analytically beyond `maxDistance`, up to every surface and, for sky pixels, up
 * to `skyDistance` (Unreal's exponential height fog beyond its volumetric range). Install it before scene
 * registration and before `enableVolumetricFogTransparency`, which then fogs distant transparent surfaces too.
 *
 * The far fog follows the fog's density, height, falloff, `maxDensity` cap, albedo and anisotropy. It is lit by the
 * fog sun with its phase and by `ambientRadiance` plus the mean environment ambient, without shadows or other
 * lights, and it ignores density sources and fog volumes. It costs a few ALU per pixel in the existing composite:
 * keep `maxDistance` short for near detail and let the far field cover the distance.
 */

external fun enableVolumetricFogFarField(
    fog: VolumetricFog,
    options: EnableVolumetricFogFarField? = definedExternally,
): VolumetricFogFarField
