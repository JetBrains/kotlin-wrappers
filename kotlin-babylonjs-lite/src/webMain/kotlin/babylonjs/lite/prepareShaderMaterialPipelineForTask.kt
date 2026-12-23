// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Prepare one ShaderMaterial pipeline for a RenderTask using the task's exact attachment signature. */

external fun prepareShaderMaterialPipelineForTask(
    task: RenderTask,
    material: ShaderMaterial,
    layout: ShaderMaterialPipelineLayout,
    mesh: Mesh? = definedExternally,
): js.promise.Promise<js.void.Void>
