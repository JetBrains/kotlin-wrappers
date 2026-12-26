// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Glyph storage: per-curve-set CPU outline catalog plus the GPU atlas packed from it.
 *
 *  Layered:
 *    - `GlyphStorage` is the opaque public handle. Holds one or more curve-sets keyed by
 *      `CurveSetId` (typically a font family name). Each curve-set owns its glyph
 *      outlines plus the `SharedAtlas` packed from them.
 *    - `SharedAtlas` stages float32 curve control points and uint32 band headers/
 *      curve-reference lists in append-only RGBA and RG arrays, respectively.
 *    - Atlas packing (`packAppendGlyph`) and spatial-band partitioning (`buildGlyphBands`)
 *      live here as internal helpers — they implement the storage's invariants and are
 *      not callable from outside the module.
 *    - GPU creation/upload (`SharedAtlasGpu`, `ensureSharedAtlasGpu`) lives in
 *      `_gpu/text-textures.ts`; the shared types are exported from here. GPU teardown
 *      is performed inline in `disposeGlyphStorage` to avoid a circular import edge.
 *
 *  Lifetime is caller-owned (matches `Texture2D` semantics):
 *    - `createGlyphStorage(initial?)` allocates a fresh storage, optionally seeded.
 *    - `updateGlyphStorage(storage, curveSetId, curves)` adds glyphs (creating the
 *      curve-set on demand). Glyph ids already present are skipped.
 *    - `disposeGlyphStorage(storage)` releases every atlas. The caller must ensure no
 *      `TextData` is still drawing from it — using a disposed storage is undefined
 *      behavior. Idempotent.
 */

external val glyphStorageBrand: js.symbol.Symbol
