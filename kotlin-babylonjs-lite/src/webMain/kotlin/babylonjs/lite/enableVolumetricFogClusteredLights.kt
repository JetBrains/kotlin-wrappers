// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Add a registered container's point/spot lights to volumetric scattering.
 *  Install after any ordinary fog-light selection, before registering the scene.
 *  Reuses the surface cluster textures; clustered lights do not cast fog shadows.
 */

external fun enableVolumetricFogClusteredLights(
    fog: VolumetricFog,
    container: ClusteredLightContainer,
    options: VolumetricFogClusteredLightOptions? = definedExternally,
)
