// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A {@link FreeCamera} with an explicit, mutable world-space up vector. */

@JsPlainObject
external interface BankedFreeCamera : FreeCamera {
    /** World-space up vector used to build the look-at basis. Mutate it to roll the camera.
     *  Writes invalidate the camera's world matrix exactly like `position` / `target` do. */

    val upVector: ObservableVec3
}
