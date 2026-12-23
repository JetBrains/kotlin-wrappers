// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Convolve `cube` with the GGX lobe into a new linear rgba16float cube of the same size with a full mip chain: mip
 *  `m` holds GGX α = min(2^(m/0.8) / size, 1), Babylon.js's LOD mapping (scale 0.8), and mip 0 a copy (exact when the
 *  source is linear rgba16float with COPY_SRC usage). Pass it where a prefiltered environment is expected, e.g.
 *  `createScreenSpaceReflectionTask`'s `environment`. Sparse samples read the source's mips, so a mipmapped cube such as
 *  `loadCubeTexture` returns filters best; a source without mips takes twice the samples. The work is queued
 *  immediately; the source may be destroyed once this returns. */

external fun prefilterCubeTexture(
    engine: EngineContext,
    cube: CubeTexture,
    options: PrefilterCubeTextureOptions? = definedExternally,
): CubeTexture
