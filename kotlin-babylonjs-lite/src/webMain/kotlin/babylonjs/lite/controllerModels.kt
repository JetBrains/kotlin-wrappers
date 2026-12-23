// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Controller model visuals as an opt-in {@link XrFeatureSpec} (Babylon.js
 * `CONTROLLER_MODEL_LOADING`). Pass it to
 * `enterXr({ features: [controllerModels(...)] })` and the session renders a mesh
 * at each controller's grip pose, tracking connect/disconnect and disposing on
 * exit — no manual `onFrame`/`onEnd` wiring.
 *
 * Requires input tracking (do not pass `input: false` to {@link enterXr}); it needs
 * no native WebXR session feature.
 *
 * @param options - Optional custom {@link XrControllerMeshFactory} and/or `profiles`
 *   to load real WebXR Input Profiles models.
 */

external fun controllerModels(options: XrControllerModelOptions? = definedExternally): XrFeatureSpec
