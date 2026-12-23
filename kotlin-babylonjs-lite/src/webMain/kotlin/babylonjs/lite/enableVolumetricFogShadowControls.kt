// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Install fog-only artistic shadows for the existing directional sun before registration.
 *  Requires its attached shadow map. Cannot combine with another fog-light selection
 *  or analytic surface sun attenuation; surface lights remain unchanged.
 */

external fun enableVolumetricFogShadowControls(
    fog: VolumetricFog,
    options: VolumetricFogShadowControlsPartial? = definedExternally,
): VolumetricFogShadowControls
