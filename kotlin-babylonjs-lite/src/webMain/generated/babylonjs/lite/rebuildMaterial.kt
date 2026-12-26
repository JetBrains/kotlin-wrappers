// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Rebuild renderables whose pipeline/bind-group feature state depends on a material.
 *  Use after texture, sampler, bind-group layout, culling, or feature changes.
 *  UBO-only scalar/vector changes should use markMaterialUboDirty instead. */

external fun rebuildMaterial(
    scene: SceneContext,
    materialOrView: Material,
    options: RebuildMaterialOptions? = definedExternally,
): JsAny /* void | Promise<void> */
