// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a ShaderMaterial from WGSL sources and declarations, validating
 *  attributes, uniforms, samplers, and defines. Uniform declarations are copied
 *  so caller mutation cannot change the compiled layout or its dependencies. External texture declarations
 *  are snapshotted here and validated by their optional binding API.
 *  @param options - Sources, attributes, uniforms, resource declarations, defines, and render state.
 *  @returns The constructed `ShaderMaterial`. */

external fun createShaderMaterial(options: ShaderMaterialOptions): ShaderMaterial
