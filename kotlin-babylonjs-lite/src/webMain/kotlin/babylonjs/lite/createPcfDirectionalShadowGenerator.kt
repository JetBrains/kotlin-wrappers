// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a PCF (percentage-closer filtering) shadow generator for a directional light,
 * using an orthographic projection auto-fit to the caster meshes' world AABBs.
 * @param engine - The engine providing the GPU device.
 * @param _light - The directional light that casts the shadows.
 * @param cfg - Optional shadow-map and projection configuration.
 * @returns A `ShadowGenerator` wired to the directional PCF render path.
 */

external fun createPcfDirectionalShadowGenerator(
    engine: EngineContext,
    _light: DirectionalLight,
    cfg: PcfDirectionalShadowGeneratorConfig? = definedExternally,
): ShadowGenerator
