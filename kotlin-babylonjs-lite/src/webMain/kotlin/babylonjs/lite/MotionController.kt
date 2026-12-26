// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A loaded, node-bound motion controller. Create with {@link loadMotionController},
 *  drive each frame with {@link updateMotionController}. Plain data — the owner
 *  positions {@link root} at the grip pose and disposes {@link container}. */

@JsPlainObject
external interface MotionController {
    /** The loaded asset container (owner adds it to the scene + disposes it). */

    var container: AssetContainer

    /** The model root node — position/orient this at the controller's grip pose. */

    var root: SceneNode

    /** The resolved profile id (e.g. `"oculus-touch-v3"`). */

    var profileId: String
}
