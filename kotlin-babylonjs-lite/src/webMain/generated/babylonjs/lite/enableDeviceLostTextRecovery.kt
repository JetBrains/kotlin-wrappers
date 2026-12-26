// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Enable best-effort WebGPU device-lost recovery for every registered TextRenderer.
 *
 * GlyphStorage already retains the CPU atlas data needed for reconstruction, so
 * this adapter adds no renderer-specific capture outside the loss path. Every
 * other rendering context kind registered at loss time needs its own strategy
 * enabled — recovery fails rather than leave one bound to the lost device.
 */

external fun enableDeviceLostTextRecovery(
    engine: EngineContext,
    options: DeviceLostRecoveryCallbacks? = definedExternally,
): DeviceLostRecoveryHandle
