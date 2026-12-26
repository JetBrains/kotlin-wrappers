// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * XrCamera — a {@link Camera} whose view and projection matrices come from an
 * {@link XRView} (one camera per eye) rather than from `fov`/position. Pure data,
 * no scene knowledge (pillar 4b).
 *
 * Integration is deliberately zero-cost for non-XR scenes: instead of adding an
 * override branch to the shared `camera.ts` getters (which would grow every
 * scene's bundle), the XR camera writes directly into the existing matrix caches
 * that `getViewMatrix` / `getProjectionMatrix` / `getViewProjectionMatrix` already
 * read:
 *
 *  - **View matrix + eye position** derive for free from {@link Camera.worldMatrix}:
 *    we set `_world = XRView.transform.matrix` (the eye pose, view→world,
 *    column-major) and bump `worldMatrixVersion`. `getViewMatrix` then produces the
 *    inverse rigid transform (the view matrix) and `_packSceneUniforms` reads the
 *    eye position from the world matrix translation column — both automatically.
 *  - **Projection** is the per-eye asymmetric frustum from `XRView.projectionMatrix`,
 *    which the symmetric-perspective `getProjectionMatrix` cannot reproduce. We
 *    inject it straight into `_projCache` and set `_projVer`/`_projAspect` so the
 *    cache returns it verbatim for the exact aspect the render task will request.
 *
 * **Handedness + depth.** WebXR reports right-handed poses/projections while Babylon
 * Lite renders a left-handed world with a reverse-Z ([near→1, far→0]) depth buffer.
 * The eye pose is converted with `H·T·H` and the projection with `P·H`, where
 * `H = diag(1,1,-1,1)`. Input and hand poses use the same boundary conversion, so
 * every material pipeline sees an ordinary left-handed scene with normal winding.
 * A right-handed build (docs/lite/architecture/61-right-handed-system.md) keeps
 * WebXR's world: poses are copied verbatim and only the projection is converted,
 * because the camera's view matrix (`Sz·T⁻¹`) is still left-handed.
 *  - **Reverse-Z:** the WebGPU binding's `XRView.projectionMatrix` targets `z ∈ [0,1]`
 *    (near→0, far→1). Babylon Lite's pipeline expects reverse-Z (near→1, far→0), so we
 *    remap `row2 ← row3 − row2`. This is handedness-independent and specific to this engine.
 */

@JsPlainObject
external interface XrCamera : Camera {
    /** Which eye this camera renders (`"left"`, `"right"`, or `"none"` for mono). */

    val eye: XrEye
}
