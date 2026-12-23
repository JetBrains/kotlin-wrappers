// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Cubic Bezier ease-in from (0, 0) to (1, 1).
 *
 * The control-point x coordinates define time, so the curve parameter is refined
 * before sampling y. Results outside the animation interval settle to an endpoint.
 */

external fun bezierCurveEase(
    gradient: Double,
    x1: Double? = definedExternally,
    y1: Double? = definedExternally,
    x2: Double? = definedExternally,
    y2: Double? = definedExternally,
): Double
