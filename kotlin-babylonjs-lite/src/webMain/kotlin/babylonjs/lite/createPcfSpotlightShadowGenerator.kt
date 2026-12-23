// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a PCF (percentage-closer filtering) shadow generator for a spot light, using a
 * perspective projection derived from the light's cone angle.
 * @param engine - The engine providing the GPU device.
 * @param _light - The spot light that casts the shadows.
 * @param cfg - Optional shadow-map and projection configuration.
 * @returns A `ShadowGenerator` wired to the spot-light PCF render path.
 */

external fun createPcfSpotlightShadowGenerator(
    engine: EngineContext,
    _light: SpotLight,
    cfg: PcfSpotlightShadowGeneratorConfig? = definedExternally,
): ShadowGenerator
