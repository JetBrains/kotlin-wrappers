// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Assign one bounded local environment to a PBR material.
 *
 * Configure before scene registration. If bindings already exist, call
 * `rebuildMaterial(scene, material)` after changing or clearing the assignment.
 */

external fun setPbrLocalEnvironment(
    material: PbrMaterialProps,
    environment: EnvironmentTextures,
    options: PbrLocalEnvironmentOptions,
)
