// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Extract outlines for the requested glyph ids and add them to `target`.
 *  Skips ids already present in `target`. Glyphs with no outline are silently skipped.
 *  Mutates `target` directly — no allocation when no new glyphs appear. */

external fun extractGlyphCurves(
    font: Font,
    glyphIds: js.collections.ReadonlySet<JsNumber>,
    target: js.collections.JsMap<JsNumber, GlyphCurves>,
)
