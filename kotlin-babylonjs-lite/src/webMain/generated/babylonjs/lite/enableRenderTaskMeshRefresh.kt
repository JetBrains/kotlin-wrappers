// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Opt an `autoMirror: false` render task into following runtime geometry and material rebuilds
 *  for scene-owned meshes added without a per-task material override. Must be enabled before
 *  recording. Auxiliary ownership and failure atomicity use the base task's transaction. */

external fun enableRenderTaskMeshRefresh(task: RenderTask)
