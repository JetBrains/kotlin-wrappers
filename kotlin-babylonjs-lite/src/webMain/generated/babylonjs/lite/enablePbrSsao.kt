// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Apply an AO task to selected PBR materials' diffuse environment illumination.
 * Call before registerScene. Existing plugins and baked AO are preserved.
 * Direct lights, emissive, transparent/unlit/refractive materials and non-color passes are unaffected.
 * Passes using another camera sample neutral visibility instead of this camera's AO.
 */

external fun enablePbrSsao(
    scene: SceneContext,
    task: SsaoTask,
    materials: (js.array.ReadonlyArray<PbrMaterialProps>)? = definedExternally,
): js.promise.Promise<js.void.Void>
