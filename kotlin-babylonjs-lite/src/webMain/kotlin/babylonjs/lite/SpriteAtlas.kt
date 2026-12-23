// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A loaded sprite atlas — pure data, no methods. Frames are addressed by integer index. */

external interface SpriteAtlas {
    val texture: Texture2D
    val textureSizePx: js.array.Tuple2<JsNumber, JsNumber>
    val frames: js.array.ReadonlyArray<SpriteFrame>
    val premultipliedAlpha: Boolean
}
