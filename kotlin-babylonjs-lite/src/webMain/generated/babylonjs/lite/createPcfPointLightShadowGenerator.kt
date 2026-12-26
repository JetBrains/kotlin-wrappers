// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a PCF (percentage-closer filtering) shadow generator for a point light: omnidirectional shadows rendered into
 * six cube faces and filtered with one tap, PCF3 or the PCF5 kernel of the spot-light generator (`filteringQuality`).
 * @param engine - The engine providing the GPU device.
 * @param light - The point light that casts the shadows.
 * @param cfg - Optional shadow-map and projection configuration.
 * @returns A `ShadowGenerator` to assign to `light.shadowGenerator`.
 */

external fun createPcfPointLightShadowGenerator(
    engine: EngineContext,
    light: PointLight,
    cfg: PcfPointLightShadowGeneratorConfig? = definedExternally,
): ShadowGenerator
