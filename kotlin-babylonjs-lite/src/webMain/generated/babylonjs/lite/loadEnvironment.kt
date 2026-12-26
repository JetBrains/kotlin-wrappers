// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Load a Babylon.js .env environment file and upload cubemap + BRDF LUT to GPU.
 * BRDF LUT is decoded from a pre-baked RGBD PNG (matching BJS's embedded
 * environmentBRDFTexture) for pixel-perfect parity.
 */

external fun loadEnvironment(
    scene: SceneContext,
    url: String,
    options: LoadEnvironment? = definedExternally,
): js.promise.Promise<EnvironmentTextures>
