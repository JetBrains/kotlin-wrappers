// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A bounded multiplier evaluated in volume-local coordinates. */

external interface FogVolumeDensitySource {
    val shader: String
    val functionName: String

    /** Shared WGSL helper modules, deduplicated without parsing shader text. */

    val includes: (js.array.ReadonlyArray<JsString>)?
    val uniformFloatCount: Double?
    fun validate()
    fun writeUniforms(`data`: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)
}
