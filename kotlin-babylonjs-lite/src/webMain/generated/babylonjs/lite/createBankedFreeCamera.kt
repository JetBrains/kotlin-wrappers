// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a free camera whose look-at up vector is explicit and mutable, so the camera can roll.
 *
 * The camera is otherwise identical to {@link createFreeCamera}: plain data, positioned in world space,
 * looking at `target`, left-handed. Setting `upVector` (e.g. easing it toward a vehicle's up axis) rolls
 * the view; a degenerate up (parallel to the view direction) falls back to an identity rotation, matching
 * `createFreeCamera`.
 *
 * @param position - World-space camera position.
 * @param target - World-space point the camera looks at.
 * @param up - Initial world-space up vector. Defaults to world +Y.
 * @returns Plain `BankedFreeCamera` data — the caller assigns it to `scene.camera`.
 */

external fun createBankedFreeCamera(position: Vec3, target: Vec3, up: Vec3? = definedExternally): BankedFreeCamera
