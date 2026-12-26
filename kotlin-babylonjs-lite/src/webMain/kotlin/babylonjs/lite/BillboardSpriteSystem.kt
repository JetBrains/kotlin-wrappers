// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface BillboardSpriteSystem<TOrientation : BillboardOrientation> {
    val atlas: SpriteAtlas
    val blendMode: BillboardBlendMode
    var alphaCutoff: Double
    var opacity: Double
    var visible: Boolean
    val order: Double
    val count: Double

    /** How the system's quads orient toward the camera; fixed by the factory that created the system. */

    val orientation: TOrientation

    /** Normalized world lock axis for axis-locked systems; `[0, 0, 0]` for facing systems. */

    val axis: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /**
     * Per-system custom-shader params (`fx.params`); set via `setBillboardShaderParams`.
     * **Absent** on plain systems (only allocated for custom-shader systems, or lazily by the setter).
     */

    var shaderParams: (js.array.Tuple4<JsNumber, JsNumber, JsNumber, JsNumber>)?
}
