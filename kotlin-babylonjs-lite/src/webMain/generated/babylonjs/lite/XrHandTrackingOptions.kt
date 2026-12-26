// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link handTracking} / {@link createXrHandTracking}. */

@JsPlainObject
external interface XrHandTrackingOptions {
    /** Load Babylon.js's rigged hand mesh (skinned to the joints) instead of only the
     *  joint spheres. Default `true`. The spheres still show while the mesh loads and if
     *  it can't be loaded. Set `false` for the lightweight dots-only visual. */

    var handMeshes: Boolean?

    /** Base URL the hand GLBs are fetched from (must end in `/`). Defaults to Babylon's CDN. */

    var handMeshBaseUrl: String?

    /** Left-hand GLB filename. Default `l_hand_rhs.glb`. */

    var handMeshLeftFilename: String?

    /** Right-hand GLB filename. Default `r_hand_rhs.glb`. */

    var handMeshRightFilename: String?

    /** Hand-mesh diffuse tint. Default Babylon's hand purple. */

    var handColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Hand-mesh alpha (`< 1` = translucent). Default `1` (opaque). A translucent hand
     *  shows its own far fingers through the near ones (nearer fragments can't occlude
     *  farther ones once alpha blending disables depth writes), so the default is solid. */

    var handAlpha: Double?

    /** Diffuse colour of the default joint spheres. Defaults to a light blue-white. */

    var jointColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Custom per-joint mesh builder (see {@link XrHandJointMeshFactory}). Defaults to a
     *  low-poly lit sphere. The returned mesh is scaled to the joint radius each frame. */

    var jointMeshFactory: XrHandJointMeshFactory?

    /** Multiplier on each joint's reported radius, to fatten/thin the dots. Default `1`. */

    var jointScale: Double?
}
