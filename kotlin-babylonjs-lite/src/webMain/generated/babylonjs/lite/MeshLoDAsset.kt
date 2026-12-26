// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A loaded MeshLoD asset: immutable metadata plus mutable runtime state. It
 *  holds no scene reference; scenes own registered instances. */

@JsPlainObject
external interface MeshLoDAsset {
    val metadata: MeshLoDMetadata
    val diagnostics: MeshLoDDiagnostics
    var state: MeshLoDAssetState
    var error: MeshLoDError?
}
