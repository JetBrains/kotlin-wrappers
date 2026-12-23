// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Load a USD/USDA/USDC/USDZ asset with the shared OpenUSD WASM worker.
 * Returns a scene-independent container for `addToScene(scene, result)`.
 * Supply external layers and textures through `options.files`; URLs are not crawled.
 * @param engine - Engine that will own GPU resources.
 * @param source - Root layer URL, bytes, or Blob/File.
 * @param options - Runtime location, virtual supporting files, progress and cancellation.
 * @returns A container whose resources can be released with {@link disposeUsd}.
 */

external fun loadUsd(
    engine: EngineContext,
    source: JsAny, /* string | UsdBinaryInput */
    options: LoadUsdOptions? = definedExternally,
): js.promise.Promise<UsdAssetContainer>
