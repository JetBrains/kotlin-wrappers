// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Rotate only the image-based lighting around the Y axis, in radians. Unlike {@link setEnvironmentRotation}, this never
 * registers the visible-skybox patch, so a skybox keeps its own orientation (none, or the one given by
 * {@link setEnvironmentSkyboxRotation}). Later calls update the lighting dynamically.
 */

external fun setEnvironmentLightingRotation(scene: SceneContext, rotation: Double)
