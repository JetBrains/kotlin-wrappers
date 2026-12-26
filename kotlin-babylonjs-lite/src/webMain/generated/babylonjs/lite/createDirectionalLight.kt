// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a directional light shining along `direction` (a parallel light source, like the sun).
 * @param direction - World-space direction the light travels along.
 * @param intensity - Scalar multiplier applied to the light's diffuse and specular contribution.
 * @returns Plain `DirectionalLight` data to be added to a scene via `addToScene`.
 */

external fun createDirectionalLight(
    direction: js.array.Tuple3<JsNumber, JsNumber, JsNumber>,
    intensity: Double? = definedExternally,
): DirectionalLight
