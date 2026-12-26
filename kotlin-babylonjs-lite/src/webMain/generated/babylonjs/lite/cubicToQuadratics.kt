// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Approximate a cubic Bézier with two quadratics using the "3/4 rule" (matches Slug reference).
 *  Exposed as a public helper so callers that ingest cubic outlines from their own font sources
 *  (e.g. DirectWrite, FreeType) can convert into the quadratic-only format `GlyphCurves` expects. */

external fun cubicToQuadratics(
    p0x: Double,
    p0y: Double,
    c1x: Double,
    c1y: Double,
    c2x: Double,
    c2y: Double,
    p1x: Double,
    p1y: Double,
): js.array.Tuple2<QuadCurve, QuadCurve>
