// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Appends a billboard sprite to the system and returns its instance index.
 * @param system - Billboard system to add to.
 * @param props - Sprite properties; `position` and `sizeWorld` are required.
 * @returns The new sprite's instance index.
 * @throws If `position` or `sizeWorld` is missing.
 */

external fun addBillboardSpriteIndex(
    system: BillboardSpriteSystem<BillboardOrientation>,
    props: BillboardSpriteInit,
): Double
