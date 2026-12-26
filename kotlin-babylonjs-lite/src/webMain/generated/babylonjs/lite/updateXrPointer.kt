// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Update every controller pointer for the current frame: cast each tracked target
 * ray, stretch the laser to the hit, place the cursor, and fire hover/select
 * callbacks. Call once per XR frame (e.g. from `enterXr`'s `onFrame`), after
 * {@link updateXrInputPoses} has refreshed the input poses.
 */

external fun updateXrPointer(
    pointer: XrPointer,
    input: XrInputManager,
    eyePosition: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)? = definedExternally,
)
