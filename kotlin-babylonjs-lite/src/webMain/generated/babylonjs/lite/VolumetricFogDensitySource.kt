// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** An optional spatial density model. Its WGSL defines `fogDensityAt(worldPosition:vec3f)->f32`
 *  and may call the core's `fogBaseDensity(worldPosition)` or `fogBaseExtinction()`. A model with uniforms declares
 *  its own `@group(0) @binding(2) var<uniform>` in the WGSL source. */

external interface VolumetricFogDensitySource {
    val shader: String

    /** Optional scalar sampling expression using worldPosition and id. Fixed with the shader. */

    val sampleExpression: String?

    /** Prepare current-view source state; true means zero local extinction (independent emission and far fog still apply). */

    fun isEmpty(): Boolean

    /** Number of floats in the optional binding 2 uniform; a multiple of four. */

    val uniformFloatCount: Double?

    /** Validate mutable inputs before each enabled frame. */

    fun validate()

    /** Fill the entire reusable binding 2 uniform before each enabled frame. */

    fun writeUniforms(`data`: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)
}
