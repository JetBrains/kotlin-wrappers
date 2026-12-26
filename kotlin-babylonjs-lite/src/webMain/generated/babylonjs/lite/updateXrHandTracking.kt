// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Update every tracked hand for the current frame. For each input source that exposes
 * an {@link XRHand}: pose its rigged mesh from the joint poses when loaded, otherwise
 * place + size a sphere at each joint from `frame.getJointPose` (also the placeholder
 * while the mesh loads). Hides joints/hands not tracked this frame. Call once per XR
 * frame after {@link updateXrInputPoses}.
 */

external fun updateXrHandTracking(
    handTracking: XrHandTracking,
    input: XrInputManager,
    frame: web.xr.XRFrame,
    referenceSpace: web.xr.XRReferenceSpace,
)
