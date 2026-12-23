// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Compute-shader options with a fully initialized WebGPU immediate-data range. */

external interface ComputeImmediateShaderOptions : ComputeShaderOptions {
    /** Immediate range in bytes. Must be a positive multiple of four within the device's maxImmediateSize. */

    val immediateByteLength: Double
}
