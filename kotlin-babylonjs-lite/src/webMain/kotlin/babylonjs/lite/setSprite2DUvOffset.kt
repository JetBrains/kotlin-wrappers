// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Set (and enable) the per-sprite UV scroll offset for one sprite of `layer`. The two floats are
 * added to the sprite's sampled UV in the vertex stage — driving parallax / infinite-scroll
 * backgrounds without re-uploading texture coordinates.
 *
 * **Opt-in & tree-shakable:** importing this function is what pulls the uvScroll widening into the
 * bundle. The **first** call on a layer enables scroll: it widens the layer's instance layout by
 * two floats per sprite (re-striding existing sprites once) and flips it to the wide layout;
 * subsequent calls just write the offset. There is no create-time option — a layer is always
 * created narrow and opts into scroll the first time this setter is used.
 * For depth-hosted layers, make the first call before `addDepthHostedSpriteLayerToScene`.
 *
 * @param layer - The sprite layer to scroll.
 * @param index - Index of the sprite within the layer.
 * @param uvOffset - The UV offset `[u, v]` added to the sprite's sampled UV.
 */

external fun setSprite2DUvOffset(layer: Sprite2DLayer, index: Double, uvOffset: js.array.Tuple2<JsNumber, JsNumber>)
