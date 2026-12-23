// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Loads a Radiance `.hdr` (RGBE) equirectangular panorama and builds GPU-ready IBL textures
 * (prefiltered specular cubemap, BRDF LUT, and irradiance spherical harmonics), then attaches
 * them to the scene and queues optional skybox/ground background renderables.
 * @param scene - The scene to receive the environment textures and background renderables.
 * @param url - URL of the `.hdr` file to fetch.
 * @param options - Optional face size, skybox, and ground settings.
 * @returns The assembled environment textures (also stored on the scene).
 */

external fun loadHdrEnvironment(
    scene: SceneContext,
    url: String,
    options: HdrLoadOptions? = definedExternally,
): js.promise.Promise<EnvironmentTextures>
