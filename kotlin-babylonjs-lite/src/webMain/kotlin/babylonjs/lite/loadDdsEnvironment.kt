// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Load a DDS cubemap environment for PBR IBL.
 * Uploads ALL mip levels (prefiltered data) and computes spherical harmonics
 * from mip 0 face data for irradiance lighting.
 */

external fun loadDdsEnvironment(
    scene: SceneContext,
    url: String,
    options: LoadDdsEnvironment? = definedExternally,
): js.promise.Promise<EnvironmentTextures>
