// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Load a texture with KTX compressed format auto-selection and fallback.
 *
 * Tries each suffix in priority order, picks the first whose compressed format
 * the GPU supports, fetches and parses the KTX1 file, and uploads it as a
 * compressed GPU texture. Falls back to the base URL (loaded as a regular image)
 * if no suffix is supported or loading fails.
 *
 * @param engine   - The engine context (device must have compressed texture features enabled).
 * @param baseUrl  - The fallback image URL (e.g. "textures/grid.png").
 * @param suffixes - KTX suffixes to try in priority order (e.g. ["-astc.ktx", "-dxt.ktx", "-etc2.ktx"]).
 * @param opts     - Texture options (sampler, address mode, etc.). `mipMaps` is ignored — KTX mips are used as-is.
 * @returns A Texture2D (same interface whether compressed or fallback).
 */

external fun loadKtxTexture2D(
    engine: EngineContext,
    baseUrl: String,
    suffixes: js.array.ReadonlyArray<JsString>,
    opts: Texture2DOptions? = definedExternally,
): js.promise.Promise<Texture2D>
