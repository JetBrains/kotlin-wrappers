// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a cascaded shadow map (CSM) generator for a directional light.
 *
 * The shadow map is a `depth32float` `texture_2d_array` with one layer per
 * cascade; each cascade is fit to a logarithmic/uniform slice of the active
 * camera frustum and sampled on the receiver with a 5×5 PCF kernel. Casters are
 * supplied via {@link setShadowTaskCasterMeshes} and the receiver is any mesh
 * with `receiveShadows = true`.
 *
 * @param engine - The engine providing the GPU device.
 * @param _light - The directional light that casts the shadows.
 * @param cfg - Optional cascade, map-size and bias configuration.
 * @returns A `ShadowGenerator` wired to the CSM render path.
 */

external fun createCsmDirectionalShadowGenerator(
    engine: EngineContext,
    _light: DirectionalLight,
    cfg: CsmDirectionalShadowGeneratorConfig? = definedExternally,
): ShadowGenerator
