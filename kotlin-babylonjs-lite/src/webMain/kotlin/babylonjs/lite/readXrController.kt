// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Decode an input source's `xr-standard` gamepad into structured button/axis
 * state for the current frame. Returns `null` when the source exposes no gamepad
 * (e.g. a gaze or hand-tracking source). The result is a fresh snapshot each call,
 * so it is safe to diff against the previous frame's snapshot for edge detection.
 *
 * @param input - The tracked input source (from {@link XrInputManager}).
 * @returns The decoded components, or `null` when there is no gamepad.
 */

external fun readXrController(input: XrInputSource): XrControllerComponents
