// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createParticleSprite2DBridge}. */

@JsPlainObject
external interface ParticleSprite2DBridgeOptions {
    /** Sprite pixels per NPE world unit. Default 1. */

    var pixelsPerUnit: Double?

    /** Sprite2D world position of the NPE origin. Default `[0, 0]`. */

    var originPx: (js.array.Tuple2<JsNumber, JsNumber>)?

    /** Convert NPE +Y-up to Sprite2D +Y-down and mirror rotation. Default true. */

    var invertY: Boolean?

    /** Layer presentation options. Capacity, depth, blend, and pivot are bridge-owned. */

    var layer: Sprite2DLayerOptionsPick?
}
