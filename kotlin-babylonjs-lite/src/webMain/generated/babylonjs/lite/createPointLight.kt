// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a point light that emits in all directions from `position` with distance falloff.
 * @param position - World-space position of the light.
 * @param intensity - Scalar multiplier applied to the light's diffuse and specular contribution.
 * @returns Plain `PointLight` data to be added to a scene via `addToScene`.
 */

external fun createPointLight(
    position: js.array.Tuple3<JsNumber, JsNumber, JsNumber>,
    intensity: Double? = definedExternally,
): PointLight
