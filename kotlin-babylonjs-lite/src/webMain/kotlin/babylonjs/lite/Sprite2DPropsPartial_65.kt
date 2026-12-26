// Automatically generated - do not modify!

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface Sprite2DPropsPartial_65 {
    val positionPx: (js.array.Tuple2<JsNumber, JsNumber>)?
    val sizePx: (js.array.Tuple2<JsNumber, JsNumber>)?
    val frame: Double?
    val rotation: Double?
    val color: (js.array.Tuple4<JsNumber, JsNumber, JsNumber, JsNumber>)?

    /**
     * Absolute horizontal orientation, not a toggle: `true` mirrors the sprite, `false`
     * restores it, and omitting the flag preserves whatever orientation the sprite already
     * has (including across a `frame` change). Re-sending the same value every frame is a
     * no-op.
     */

    val flipX: Boolean?

    /** Absolute vertical orientation. See {@link Sprite2DProps.flipX}. */

    val flipY: Boolean?
    val visible: Boolean?

    /** Reserved for clip animation. Accepted but unused today. */

    val clip: JsAny?

    /**
     * Per-sprite NDC depth (`0` = near, `1` = far). Only stored and consumed by depth-hosted
     * layers (`depth: "test" | "test-write"`); pure-2D HUD layers use a 13-float layout and
     * do not allocate a Z slot. When omitted on add for a depth-hosted layer, defaults to the
     * **owning layer's** `layerZ` at the moment of insertion. When omitted on update, the
     * sprite's existing Z is preserved. Mutate freely — the next binding update will re-upload
     * only the dirty range.
     */

    val z: Double?
}
