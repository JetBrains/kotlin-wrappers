// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Controller pointer-selection as an opt-in {@link XrFeatureSpec} (Babylon.js
 * `POINTER_SELECTION`). Pass it to `enterXr({ features: [pointerSelection(...)] })`
 * and the session creates the laser/cursor visuals, casts each tracked ray per
 * frame, and disposes everything on exit — no manual `onFrame`/`onEnd` wiring.
 *
 * Requires input tracking (do not pass `input: false` to {@link enterXr}); it needs
 * no native WebXR session feature.
 *
 * @param options - Pointer appearance + hover/select callbacks (see {@link XrPointerOptions}).
 */

external fun pointerSelection(options: XrPointerOptions? = definedExternally): XrFeatureSpec
