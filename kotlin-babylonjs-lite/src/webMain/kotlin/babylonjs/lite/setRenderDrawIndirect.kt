// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Take the draw's counts from GPU memory: `buffer` (created with `indirect: true`) holds WebGPU's
 * `drawIndirect` arguments at `byteOffset` (`drawIndexedIndirect` arguments for an indexed draw), so a
 * compute pass can decide how many instances to draw without a CPU readback.
 * {@link setRenderDrawCount} switches the draw back to direct counts.
 */

external fun setRenderDrawIndirect(draw: RenderDraw, buffer: StorageBuffer, byteOffset: Double? = definedExternally)
