// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates an exponential shadow map (ESM) shadow generator for a directional light,
 * including the depth, blur, and final ESM textures plus the per-frame render task hooks.
 * @param engine - The engine providing the GPU device.
 * @param _light - The directional light that casts the shadows.
 * @param cfg - Optional shadow-map, blur, and projection configuration.
 * @returns A `ShadowGenerator` wired to the directional ESM render path.
 */

external fun createEsmDirectionalShadowGenerator(
    engine: EngineContext,
    _light: DirectionalLight,
    cfg: EsmDirectionalShadowGeneratorConfig? = definedExternally,
): ShadowGenerator
