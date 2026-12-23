// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Add a spot light to a clustered light container. Spot lights are culled as
 * spheres of radius `range` (matching Babylon.js) and shaded with a glTF-style
 * smooth cone falloff.
 *
 * All lights must be created before {@link addClusteredLightContainer}: the GPU
 * state bakes both the light capacity and the point/spot data layout.
 *
 * @param container - The container to add the light to.
 * @param options - The light's position, direction, colour and optional cone/range/intensity.
 * @returns The created light (also pushed onto `container.spotLights`); mutate
 * it in place and call {@link markClusteredLightContainerDirty} to animate it.
 */

external fun createClusteredSpotLight(
    container: ClusteredLightContainer,
    options: ClusteredSpotLightOptions,
): ClusteredSpotLight
