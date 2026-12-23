// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Load a Basis Universal (.basis) texture, transcode it to the best GPU-supported
 * compressed format, and upload to a WebGPU texture.
 *
 * @param engine - The engine context.
 * @param url    - URL of the .basis file.
 * @param opts   - Sampler/address/filter options. `mipMaps` is ignored — basis
 *                 mips are used as-is. `invertY` is ignored — basis data is
 *                 already oriented for sampling.
 * @returns A Texture2D.
 */

external fun loadBasisTexture2D(
    engine: EngineContext,
    url: String,
    opts: Texture2DOptions? = definedExternally,
): js.promise.Promise<Texture2D>
