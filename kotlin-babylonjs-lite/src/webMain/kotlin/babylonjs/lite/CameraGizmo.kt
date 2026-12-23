// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Display-only gizmo that visualizes an attached camera body and optional frustum. */

external interface CameraGizmo {
    /** Root node — the gizmo follows the attached camera's world translation
     *  and orientation each frame. */

    val root: SceneNode

    /** Material shared by the body + frustum.  Mutate `diffuseColor` to recolor. */

    val material: StandardMaterialProps

    /** Alias of `material` — kept for backward compatibility with callers
     *  that mutated `frustumMaterial` against the older variant. */

    val frustumMaterial: StandardMaterialProps

    /** Currently attached camera — set via `attachCameraGizmoToCamera`. */

    var attachedCamera: Camera?
}
