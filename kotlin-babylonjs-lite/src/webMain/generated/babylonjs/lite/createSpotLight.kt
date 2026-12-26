// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a spot light: a cone of light from `position` aimed along `direction`.
 * @param position - World-space position of the light.
 * @param direction - World-space direction the cone points along.
 * @param angle - Full cone angle in radians.
 * @param exponent - Falloff exponent; higher values produce a sharper edge.
 * @param intensity - Scalar multiplier applied to the light's diffuse and specular contribution.
 * @returns Plain `SpotLight` data to be added to a scene via `addToScene`.
 */

external fun createSpotLight(
    position: js.array.Tuple3<JsNumber, JsNumber, JsNumber>,
    direction: js.array.Tuple3<JsNumber, JsNumber, JsNumber>,
    angle: Double,
    exponent: Double,
    intensity: Double? = definedExternally,
): SpotLight
