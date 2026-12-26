// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Drive teleportation for the current frame: read each controller's thumbstick, aim a
 * parabolic arc + floor reticle while it's pushed forward, teleport (and rotate to the
 * chosen heading) on release, and snap-turn on sideways pushes. Returns the (possibly
 * new) reference space — the caller must adopt it for subsequent frames (the
 * {@link teleportation} feature does this automatically). Call once per XR frame after
 * {@link updateXrInputPoses}.
 */

external fun updateXrTeleportation(
    tp: XrTeleportation,
    input: XrInputManager,
    frame: web.xr.XRFrame,
    referenceSpace: web.xr.XRReferenceSpace,
): web.xr.XRReferenceSpace
