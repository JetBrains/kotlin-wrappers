// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createXrPointer}. */

@JsPlainObject
external interface XrPointerOptions {
    /** Maximum beam length in metres when nothing is hit. Default `10`. */

    var maxLength: Double?

    /** Laser emissive colour `[r,g,b]` (0–1) while not pointing at a mesh. Default
     *  light grey `[0.7, 0.7, 0.7]` (Babylon.js `laserPointerDefaultColor`). */

    var laserColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Laser emissive colour `[r,g,b]` (0–1) while pointing at a mesh. Default
     *  `[0.9, 0.9, 0.9]` (Babylon.js `laserPointerPickedColor`). */

    var laserPickedColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Cursor (selection ring) emissive colour `[r,g,b]` (0–1) while not pointing at a
     *  mesh. Default `[0.8, 0.8, 0.8]` (Babylon.js `selectionMeshDefaultColor`). */

    var cursorColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Cursor (selection ring) emissive colour `[r,g,b]` (0–1) while pointing at a mesh.
     *  Default blue `[0.3, 0.3, 1]` (Babylon.js `selectionMeshPickedColor`). */

    var cursorPickedColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Laser cross-section thickness in metres. Default `0.004`. */

    var laserThickness: Double?

    /** Selection-ring base outer diameter in metres (scaled up with hit distance so it
     *  keeps a roughly constant apparent size, like Babylon.js). Default `0.03`. */

    var cursorSize: Double?

    /** Restrict which meshes the ray can pick (in addition to `mesh.pickable`). */

    var predicate: ((mesh: Mesh) -> Boolean)?

    /** Draw a laser + cursor on every tracked controller at once. When `false` (default,
     *  matching Babylon.js), only a single **active** controller shows a pointer; pressing
     *  the trigger on another controller moves focus to it (see {@link disableSwitchOnClick}).
     *  Babylon calls this `enablePointerSelectionOnAllControllers`. */

    var enableOnAllControllers: Boolean?

    /** Which hand's controller should own the pointer initially / be preferred when picking
     *  the active controller (single-active mode only). Default `"none"` → first tracked. */

    var preferredHandedness: XrHandedness?

    /** Disable moving pointer focus to another controller when its trigger is pressed
     *  (single-active mode only). Default `false`. */

    var disableSwitchOnClick: Boolean?

    /** Fired when a source's ray starts hovering a mesh. */

    var onHoverStart: ((mesh: Mesh, input: XrInputSource) -> Unit)?

    /** Fired when a source's ray stops hovering a mesh. */

    var onHoverEnd: ((mesh: Mesh, input: XrInputSource) -> Unit)?

    /** Fired when the trigger (select) is pressed while hovering a mesh. */

    var onSelect: ((mesh: Mesh, info: PickingInfo, input: XrInputSource) -> Unit)?
}
