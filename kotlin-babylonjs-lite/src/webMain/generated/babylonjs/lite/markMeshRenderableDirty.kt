// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Queue a mesh's renderable for rebuild in every scene that owns it.
 *  Use after changing renderable-affecting mesh state that is not observable through
 *  the material setter, such as primitive topology or replaced GPU geometry buffers. */

external fun markMeshRenderableDirty(mesh: Mesh)
