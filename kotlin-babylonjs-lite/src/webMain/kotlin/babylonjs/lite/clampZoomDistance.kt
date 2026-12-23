// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Clamps a requested zoom distance so it respects the radius limits.
 * @param limits - The geospatial limits.
 * @param zoomDistance - Requested zoom (positive = zoom in, negative = zoom out).
 * @param currentRadius - Current camera radius.
 * @param distanceToTarget - Optional distance to the zoom target point (used for zoom-in clamping).
 * @returns The clamped zoom distance.
 */

external fun clampZoomDistance(
    limits: GeospatialLimits,
    zoomDistance: Double,
    currentRadius: Double,
    distanceToTarget: Double? = definedExternally,
): Double
