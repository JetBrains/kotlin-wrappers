// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Pure-state connection between one NPE system and one exclusively-owned
 * Sprite2D layer. Mutate the mapping fields when the unit scale or origin moves.
 */

@JsPlainObject
external interface ParticleSprite2DBridge {
    val system: ParticleSystem
    val layer: Sprite2DLayer
    var pixelsPerUnit: Double
    var originPx: js.array.Tuple2<JsNumber, JsNumber>
    var invertY: Boolean
}
