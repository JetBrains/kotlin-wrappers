// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Initial transform and draw options for a scene-attached text renderable. */

@JsPlainObject
external interface TextRenderableOptions {
    val position: Vec3?
    val rotationQuaternion: TextRenderableOptions_62?
    val scaling: Vec3?

    /** Whole-block opacity in [0,1]. Default 1. Per-glyph/per-run color comes from the `TextData`
     *  descriptor (`PlacedGlyph.color` / `GlyphRun.defaultColor`), not from the renderable. */

    val opacity: Double?
    val ignoreDepth: Boolean?
    val order: Double?
}
