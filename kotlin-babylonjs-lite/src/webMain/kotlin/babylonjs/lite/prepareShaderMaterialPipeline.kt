// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Prepare one ShaderMaterial pipeline for a known Lite target before its first draw.
 *  Supply `mesh` to prepare its packed vertex layout rather than the canonical layout. */

external fun prepareShaderMaterialPipeline(
    engine: EngineContext,
    material: ShaderMaterial,
    layout: ShaderMaterialPipelineLayout,
    target: JsAny, /* RenderTarget | RenderTask */
    mesh: Mesh? = definedExternally,
): js.promise.Promise<js.void.Void>
