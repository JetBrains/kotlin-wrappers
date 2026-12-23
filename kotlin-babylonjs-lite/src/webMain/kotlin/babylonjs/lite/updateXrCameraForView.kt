// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Update an XR camera from an {@link XRView} for the current frame.
 *
 * @param cam - The eye camera to update.
 * @param view - The frame's {@link XRView} for this eye.
 * @param rtWidth - Render-target width in pixels (the projection layer's texture width).
 * @param rtHeight - Render-target height in pixels.
 * @param viewport - Normalized viewport (`subImage.viewport / texture dims`) the
 *   render task will apply. The injected-projection aspect is computed with the
 *   **identical** float expression the render task uses
 *   (`(rtWidth / rtHeight) * (viewport.width / viewport.height)`) so the cache
 *   returns the XR projection verbatim instead of recomputing a symmetric one.
 */

external fun updateXrCameraForView(
    cam: XrCamera,
    view: web.xr.XRView,
    rtWidth: Double,
    rtHeight: Double,
    viewport: NormalizedViewport,
)
