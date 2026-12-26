// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Load a .babylon scene file and return a AssetContainer.
 * Pass the result to addToScene() to populate the scene.
 *
 * @param engine - The engine (provides GPU device)
 * @param url - URL to the .babylon file
 * @param opts - Optional loader configuration
 */

external fun loadBabylon(
    engine: EngineContext,
    url: String,
    opts: LoadBabylonOptions? = definedExternally,
): js.promise.Promise<AssetContainer>
