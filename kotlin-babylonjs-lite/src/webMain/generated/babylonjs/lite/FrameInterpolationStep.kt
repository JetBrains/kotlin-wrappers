// Automatically generated - do not modify!

package babylonjs.lite

/**
 * Per-frame update callback driven by {@link runFrameInterpolation}. Called once
 * per rendered frame with the frame's delta time in seconds.
 * @param deltaSeconds - Elapsed time since the previous frame, in seconds.
 * @returns `true` to keep interpolating next frame, or `false` when the goal has
 *   been reached (natural completion). To cancel the interpolation, throw — the
 *   thrown value becomes the returned promise's rejection reason.
 */

typealias FrameInterpolationStep = (deltaSeconds: Double) -> Boolean
