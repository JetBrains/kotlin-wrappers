// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Let the medium shadow the fog sun: a sun-aligned transmittance volume (`resolution`³ cells, a cube of
 * `2 * extent` metres centred on the camera, snapped to its cells) is rebuilt by marching the actual fog density
 * toward the light whenever the fog volume is recomputed; a static view reuses it. Dense media (wind gusts,
 * density sources, fog volumes, masks) then darken the fog behind them and, with `surfaces`, the PBR surfaces
 * under them. Install it after any fog-light selection and fog volumes, before registration.
 *
 * Only the fog sun is attenuated, and only by media inside the box; volumes outside the camera view are culled
 * and cast no shadow. With `surfaces`, all direct PBR lighting is attenuated, so the sun should be the only
 * directional, point or spot light (hemispheric fill is attenuated too, like sky occlusion by the fog).
 */

external fun enableVolumetricFogSelfShadowing(
    fog: VolumetricFog,
    options: EnableVolumetricFogSelfShadowing? = definedExternally,
): VolumetricFogSelfShadowing
