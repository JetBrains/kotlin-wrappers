// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A user-defined per-point WGSL field with optional uniforms. */

external interface VolumetricFogField {
    val shader: String

    /** Number of floats in the field's uniform array; a multiple of four. Default 0. */

    val uniformFloatCount: Double?

    /** Validate mutable inputs before each enabled frame. */

    fun validate()

    /** Fill every uniform float before each enabled frame. */

    fun writeUniforms(`data`: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)
}
