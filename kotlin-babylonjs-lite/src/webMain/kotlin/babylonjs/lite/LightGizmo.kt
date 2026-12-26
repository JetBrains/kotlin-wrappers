// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Display-only gizmo that visualizes an attached light using type-specific geometry. */

@JsPlainObject
external interface LightGizmo {
    /** Root node — follows the attached light's position (when it has one)
     *  and orients along its direction (when it has one). */

    val root: SceneNode
    val material: StandardMaterialProps

    /** Currently attached light — set via `attachLightGizmoToLight`. */

    var attachedLight: LightBase?
}
