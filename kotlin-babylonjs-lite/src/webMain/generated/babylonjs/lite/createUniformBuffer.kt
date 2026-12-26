// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a CPU-authored uniform allocation with stable wrapper identity.
 *  Requested and padded sizes must be safe integers within the device's maxBufferSize;
 *  validation precedes allocation of the CPU shadow. */

external fun createUniformBuffer(
    engine: EngineContext,
    source: JsAny, /* ArrayBufferView | number */
    options: UniformBufferOptions? = definedExternally,
): UniformBuffer
