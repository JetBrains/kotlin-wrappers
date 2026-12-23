// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Assign a baked lightmap to a PBR material. Requires {@link enablePbrLightmap}.
 *
 * Prefer this over setting `material.lightmapTexture` directly: for `coordIndex: 1` it
 * also records the material's TEXCOORD_1 claim, which is what drives the uv2 vertex
 * attribute and varying.
 * @param material - Target PBR material.
 * @param texture - The baked lightmap. Effective V orientation combines `texture.invertY`
 * with the Babylon.js `texture.uAng === Math.PI` convention.
 * @param options - Blend/decode options.
 */

external fun setPbrLightmap(
    material: PbrMaterialProps,
    texture: Texture2D,
    options: PbrLightmapOptions? = definedExternally,
)
