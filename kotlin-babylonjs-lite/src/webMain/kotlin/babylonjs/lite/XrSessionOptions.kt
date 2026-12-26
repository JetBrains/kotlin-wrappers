// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link enterXr}. All fields optional; sensible immersive-VR defaults. */

@JsPlainObject
external interface XrSessionOptions {
    /** `"immersive-vr"` (default) or `"immersive-ar"`. */

    var mode: XrSessionMode?

    /** Reference space to render against. Defaults to `"local-floor"`, falling back
     *  to `"local"` if the device does not offer it. */

    var referenceSpaceType: XrReferenceSpaceType?

    /** Extra required feature descriptors (merged with the mandatory `"webgpu"`). */

    var requiredFeatures: (js.array.ReadonlyArray<JsString>)?

    /** Optional feature descriptors. */

    var optionalFeatures: (js.array.ReadonlyArray<JsString>)?

    /** Projection-layer color format. Defaults to `binding.getPreferredColorFormat()`. */

    var colorFormat: (web.gpu.GPUTextureFormat)?

    /** Projection-layer depth/stencil format handed to the compositor for reprojection.
     *  Defaults to `"depth24plus"`. Pass `null` to render without a compositor depth
     *  attachment (Babylon Lite then renders color-only — supply your own depth if needed). */

    var depthStencilFormat: (web.gpu.GPUTextureFormat)?

    /** XR projection near-clip distance in metres. Smaller lets objects (e.g. a
     *  controller or a grabbed cube) come right up to the eyes without clipping.
     *  Defaults to `0.02`. */

    var depthNear: Double?

    /** XR projection far-clip distance in metres. Defaults to the UA value when
     *  omitted (typically 1000). */

    var depthFar: Double?

    /** Input-source callbacks, or `false` to disable input tracking entirely.
     *  Defaults to `{}` (sources tracked, no callbacks). */

    var input: (JsAny /* XrInputCallbacks | false */)?

    /** Opt-in XR features (e.g. `pointerSelection()`). Their native session-feature
     *  descriptors are merged into `optionalFeatures`, and each is instantiated,
     *  driven per frame, and disposed automatically by the session. */

    var features: (js.array.ReadonlyArray<XrFeatureSpec>)?

    /** Called once per `XRFrame` after poses are updated and before rendering. */

    var onFrame: ((ctx: XrSessionContext, frame: web.xr.XRFrame, time: Double) -> Unit)?

    /** Called when the session ends (user exit, `exitXr`, or device-driven). */

    var onEnd: (() -> Unit)?
}
