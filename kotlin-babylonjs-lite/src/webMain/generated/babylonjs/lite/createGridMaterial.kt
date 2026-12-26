// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a Babylon.js-equivalent `GridMaterial`: an unlit, procedural object-space
 * grid built on top of {@link createShaderMaterial}. The grid math runs entirely in
 * object space — the vertex stage forwards object-space position and normal, and the
 * fragment stage derives per-axis line contributions weighted by the normal.
 *
 * @param options - Grid appearance and blend options.
 * @returns A configured {@link ShaderMaterial}.
 */

external fun createGridMaterial(options: GridMaterialOptions? = definedExternally): ShaderMaterial
