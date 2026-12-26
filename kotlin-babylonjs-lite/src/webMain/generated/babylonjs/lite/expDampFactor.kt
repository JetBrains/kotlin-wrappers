// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Frame-rate-independent interpolation primitives.
 *
 * These are pure, allocation-free helpers shared by higher-level interpolation
 * code (e.g. camera transitions). They have no scene or scheduling knowledge, so
 * a consumer that imports only these pays for nothing else, and a consumer that
 * imports none of them pulls in zero code.
 * /
/ **
 * Exponential damping weight for one frame, matching the frame-rate-independent
 * easing used by core ArcRotateCamera: `1 - 2^(-deltaSeconds / factor)`. Feed the
 * returned value as the `t` of a lerp/damp so the same motion plays identically
 * regardless of frame rate.
 * @param deltaSeconds - Elapsed time this frame, in seconds. Non-positive values return `0` (no
 *   progress), so a stalled or backwards frame delta never moves the value the wrong way.
 * @param factor - Smoothing time constant. Smaller is snappier, larger is slower.
 *   Values `<= 0` return `1` (snap immediately to the goal).
 * @returns The per-frame interpolation weight in `[0, 1]`.
 */

external fun expDampFactor(deltaSeconds: Double, factor: Double): Double
