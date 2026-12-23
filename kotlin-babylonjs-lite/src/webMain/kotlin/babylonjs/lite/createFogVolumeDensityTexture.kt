// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Upload single-channel 3D density data (row-major x, then y, then z) as an r8unorm mask texture for
 *  `FogVolumeOptions.densityMask`, with a repeating trilinear sampler. Release it with `releaseTexture`. */

external fun createFogVolumeDensityTexture(engine: EngineContext, options: CreateFogVolumeDensityTexture): Texture3D
