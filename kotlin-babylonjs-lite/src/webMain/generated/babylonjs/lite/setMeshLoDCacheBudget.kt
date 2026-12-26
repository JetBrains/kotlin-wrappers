// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Set the effective GPU residency budget (bytes). Must not exceed the immutable
 *  arena capacity chosen at load. Takes effect on the next streaming step, which trims
 *  resident fine pages down to the new budget and gates further uploads. */

external fun setMeshLoDCacheBudget(asset: MeshLoDAsset, bytes: Double)
