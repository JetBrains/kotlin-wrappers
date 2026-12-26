// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** TypeScript type guard: narrows a {@link Material} to {@link ShaderMaterial} when it belongs to
 *  the shader family (see {@link getMaterialFamily}). This also covers materials built on top of
 *  {@link createShaderMaterial}, such as the grid material. A {@link MaterialView} over a shader
 *  source also passes, since it inherits every shader property through its prototype chain. */

external fun isShaderMaterial(material: Material): Boolean
