// Automatically generated - do not modify!

package babylonjs.lite

/** Prefiltered radiance cube that SSR reflects where it finds no hit: a GGX mip chain read at each pixel's roughness
 *  with Babylon.js's LOD mapping (`log2(size·α)·lodGenerationScale + lodGenerationOffset`). Pass the
 *  `EnvironmentTextures` from `loadEnvironment` (recovered in place after device loss when the scene recovers), or a
 *  `CubeTexture` prefiltered by `prefilterCubeTexture`, which the caller owns: after device loss, assign one prefiltered
 *  on the new device. */

typealias ScreenSpaceReflectionEnvironment = JsAny /* CubeTexture | EnvironmentTextures */
