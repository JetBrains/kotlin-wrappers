// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Add glyphs to the named curve-set, creating it if it doesn't exist yet. Glyph ids
 *  already present in the curve-set are skipped (the existing outline + atlas slot wins).
 *  Safe to call between frames: the atlas grows in place and the next render uploads the
 *  new glyphs. */

external fun updateGlyphStorage(
    storage: GlyphStorage,
    curveSetId: CurveSetId,
    curves: js.collections.ReadonlyMap<JsNumber, GlyphCurves>,
)
