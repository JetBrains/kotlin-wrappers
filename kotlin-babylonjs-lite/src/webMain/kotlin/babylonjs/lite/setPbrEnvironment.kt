// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Override the environment used by one PBR material without parallax correction.
 *
 * Configure before scene registration. Call `enablePbrLocalCubemap()` before
 * registering the scene so the environment-override shader path is available.
 */

external fun setPbrEnvironment(material: PbrMaterialProps, environment: EnvironmentTextures)
