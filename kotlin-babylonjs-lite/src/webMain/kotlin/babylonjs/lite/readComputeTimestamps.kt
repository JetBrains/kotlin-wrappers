// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * The most recent resolved set whose encoder has been submitted, then forget it. Resolves null when no set was submitted
 * since the previous read; rejects if the GPU readback fails (for example on device loss). A set resolved while three
 * earlier sets were still being mapped is not read back and resolves with `saturated` and no marks.
 */

external fun readComputeTimestamps(query: ComputeTimestampQuery): js.promise.Promise<ComputeTimestamps>
