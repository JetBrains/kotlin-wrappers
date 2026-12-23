// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Pure geometry for the laser + cursor given a ray and a hit distance. Separated
 * from mesh mutation so it is unit-testable without a GPU device.
 *
 * @param origin      - Ray origin (world).
 * @param forward     - Unit ray direction (world) — the converted target ray's +Z axis.
 * @param hitDistance - Distance to the hit, or a value `< 0` / non-finite for a miss.
 * @param maxLength   - Beam length used when there is no hit.
 */

external fun computePointerVisual(
    origin: js.array.Tuple3<JsNumber, JsNumber, JsNumber>,
    forward: js.array.Tuple3<JsNumber, JsNumber, JsNumber>,
    hitDistance: Double,
    maxLength: Double,
): PointerVisual
