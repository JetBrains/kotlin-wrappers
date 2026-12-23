// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a billboard sprite system whose quads rotate only around a fixed world axis.
 * @param atlas - Sprite atlas supplying frames.
 * @param axis - Lock axis; normalized internally and must be non-zero and finite.
 * @param opts - Optional capacity, blend, and appearance settings.
 * @returns The new axis-locked billboard system.
 * @throws If `axis` has non-finite components or is the zero vector.
 */

external fun createAxisLockedBillboardSystem(
    atlas: SpriteAtlas,
    axis: js.array.Tuple3<JsNumber, JsNumber, JsNumber>,
    opts: BillboardSpriteSystemOptions? = definedExternally,
): AxisLockedBillboardSpriteSystem
