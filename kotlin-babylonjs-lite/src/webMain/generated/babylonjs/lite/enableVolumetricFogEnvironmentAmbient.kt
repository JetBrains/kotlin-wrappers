// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Light the medium with the scene environment (its irradiance spherical harmonics) instead of only the uniform
 *  `ambientRadiance`, before scene registration. Install it after any fog-light selection; fog without one
 *  selects its sun.
 *
 *  The environment is convolved with the fog's phase function, so fog looking toward a bright sky region is
 *  brighter with forward scattering, and coloured skies tint the fog directionally. It is evaluated once per
 *  froxel column after temporal history, so camera rotation, environment changes and intensity edits never
 *  discard history. Like the uniform ambient it is unshadowed (except by shadow controls' ambient darkening)
 *  and adds to `ambientRadiance`, which is often set to zero with this feature. Without a loaded environment it
 *  contributes nothing. Incompatible with independent fog volumes.
 */

external fun enableVolumetricFogEnvironmentAmbient(
    fog: VolumetricFog,
    options: EnableVolumetricFogEnvironmentAmbient? = definedExternally,
): VolumetricFogEnvironmentAmbient
