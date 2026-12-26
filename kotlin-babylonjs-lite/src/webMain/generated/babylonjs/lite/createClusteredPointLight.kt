// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Add a point light to a clustered light container.
 *
 * @param container - The container to add the light to.
 * @param options - The light's position, colour and (optional) range/intensity.
 * @returns The created light (also pushed onto `container.pointLights`); mutate
 * it in place and call {@link markClusteredLightContainerDirty} to animate it.
 */

external fun createClusteredPointLight(
    container: ClusteredLightContainer,
    options: ClusteredPointLightOptions,
): ClusteredPointLight
