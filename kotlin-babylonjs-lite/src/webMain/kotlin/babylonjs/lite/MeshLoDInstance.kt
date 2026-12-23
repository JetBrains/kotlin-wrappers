// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A placed instance of an asset: plain `SceneNode` state carrying its immutable
 *  asset and material. Multiple instances can share one asset. */

external interface MeshLoDInstance : SceneNode {
    val asset: MeshLoDAsset
    val material: PbrMaterialProps
    var screenSpaceError: Double?
}
