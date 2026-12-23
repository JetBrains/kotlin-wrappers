// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a 1×1 solid-color `Texture2D` from straight RGBA components in [0, 1].
 *  @param engine - Engine context.
 *  @param r - Red channel (0–1).
 *  @param g - Green channel (0–1).
 *  @param b - Blue channel (0–1).
 *  @param a - Alpha channel (0–1). Default 1.0.
 *  @returns A bilinear-sampled `Texture2D` backed by a tiny GPU texture. */

external fun createSolidTexture2D(
    engine: EngineContext,
    r: Double,
    g: Double,
    b: Double,
    a: Double? = definedExternally,
): Texture2D
