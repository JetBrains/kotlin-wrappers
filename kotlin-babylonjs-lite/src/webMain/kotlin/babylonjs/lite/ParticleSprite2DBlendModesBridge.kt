// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** One logical exact-blend bridge. Mode 4 owns two ordered render-pass layers. */

@JsPlainObject
external interface ParticleSprite2DBlendModesBridge {
    val system: ParticleSystem

    /** Primary layer: Multiply for mode 4. Mutate its presentation state for the logical bridge. */

    val layer: Sprite2DLayer

    /** Ordered render-pass layers. Mode 4 is `[Multiply, Add]`; every other mode contains only `layer`. */

    val layers: js.array.ReadonlyArray<Sprite2DLayer>
    var pixelsPerUnit: Double
    var originPx: js.array.Tuple2<JsNumber, JsNumber>
    var invertY: Boolean
}
