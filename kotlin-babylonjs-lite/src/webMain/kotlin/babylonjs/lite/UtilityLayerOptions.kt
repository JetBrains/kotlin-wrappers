// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Options used when creating a utility layer for gizmos and overlays. */

external interface UtilityLayerOptions : OverlaySceneOptions {
    /** Add a built-in hemispheric light so gizmo materials are visible without
     *  the caller adding one. Defaults to true. */

    var addDefaultLight: Boolean?

    /** Default light intensity when `addDefaultLight` is true. Defaults to 1.0. */

    var lightIntensity: Double?
}
