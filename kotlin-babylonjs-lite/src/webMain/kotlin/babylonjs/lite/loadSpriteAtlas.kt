// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Load a sprite atlas from an image URL. PR 1 supports only the
 * `gridSize` path: the texture is fetched as a non-Y-flipped image
 * (so atlas UVs map top-down with `(0,0)` at the image top-left) and
 * partitioned into a grid via `createGridSpriteAtlas`.
 */

external fun loadSpriteAtlas(
    engine: EngineContext,
    textureUrl: String,
    options: LoadAtlasOptions? = definedExternally,
): js.promise.Promise<SpriteAtlas>
