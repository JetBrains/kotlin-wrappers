// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Pause or resume fine-page streaming. Coarse rendering, resident geometry, and the
 *  coarse fallback are unaffected; pausing only suppresses new fine requests and
 *  retries. Resuming pumps queued work on the next streaming step. */

external fun setMeshLoDStreamingPaused(asset: MeshLoDAsset, paused: Boolean)
