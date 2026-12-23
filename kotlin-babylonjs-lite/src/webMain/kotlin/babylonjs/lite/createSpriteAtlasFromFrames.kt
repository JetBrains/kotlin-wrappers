// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Pack `sources` into a single `SpriteAtlas`. Shelf-packs in input order: each
 * frame is placed left-to-right on the current shelf, wrapping to a new shelf
 * (row) when it would overflow `maxWidthPx`. The texture is sized exactly to the
 * packed content unless `options.capacityPx` is supplied to reserve headroom for
 * later `appendSpriteAtlasFrames` calls.
 *
 * Pass `sources: []` together with `options.capacityPx` to create an empty atlas
 * sized for future appends.
 */

external fun createSpriteAtlasFromFrames(
    engine: EngineContext,
    sources: js.array.ReadonlyArray<SpriteAtlasFrameSource>,
    options: SpriteAtlasPackOptions? = definedExternally,
): SpriteAtlas
