// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Update only the frame UVs for one sprite.
 *
 * The sprite keeps its explicit `sizePx`/saved size. For atlas-driven size
 * changes, call `updateSprite2DIndex(layer, index, { frame, sizePx })`.
 * Existing flip state is preserved for non-degenerate UV ranges.
 */

external fun setSprite2DFrameIndex(layer: Sprite2DLayer, index: Double, frame: Double)
