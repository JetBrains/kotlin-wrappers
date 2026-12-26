// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Reconcile a plugin material after its shader-affecting state changes in a live scene.
 *
 * The bridge is enabled before the material's renderables are rebuilt. Standard
 * materials are baked by {@link enableMaterialPlugins}; PBR materials receive their
 * stable signature index while the queued renderable rebuild runs.
 */

external fun reconcileMaterialPlugins(scene: SceneContext, material: Material): js.promise.Promise<js.void.Void>
