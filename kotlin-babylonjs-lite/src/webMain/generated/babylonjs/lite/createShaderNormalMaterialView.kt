// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Wrap a ShaderMaterial as a normal-buffer view. The returned view renders the
 *  source's geometry (instancing/displacement intact) but writes the geometric
 *  normal instead of the material's colour. Idempotent-friendly: create one per
 *  source and reuse it. */

external fun createShaderNormalMaterialView(
    source: ShaderMaterial,
    config: ShaderNormalViewConfig? = definedExternally,
): MaterialView
