// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Anything exposing a world transform — typically a Lite `Mesh` or camera.
 * The spatial node reads `worldMatrix` each update; if `onDispose` is provided,
 * the node auto-detaches when the target is disposed.
 */

@JsPlainObject
external interface SpatialTarget {
    /** Column-major world matrix of the target. */

    val worldMatrix: Mat4

    /** Optional dispose signal — firing it auto-detaches the spatial node. */

    val onDispose: (AudioSignal<JsAny?>)?
}
