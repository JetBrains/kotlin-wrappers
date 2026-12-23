// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Enable scene fog and register its scene-uniform contributor.
 *
 * Fog is an opt-in feature: importing `setFog` is what pulls the fog UBO writer
 * into the bundle, keeping those bytes out of scenes that never use fog.
 *
 * @param scene - The scene to configure.
 * @param config - The fog configuration (mode, density, start, end, color).
 */

external fun setFog(scene: SceneContext, config: FogConfig)
