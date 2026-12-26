// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A sampler declaration: WGSL identifier and the bound texture's sample type. */

@JsPlainObject
external interface ShaderSamplerDecl {
    val name: String
    val sampleType: (String /* "float" | "unfilterable-float" | "depth" */)?

    /** Texture view dimension. Default "2d". Use "2d-array" for layered maps such as
     *  cascaded-shadow (CSM) depth arrays. */

    val viewDimension: (String /* "2d" | "2d-array" */)?

    /** Bind a hardware comparison sampler (`sampler_comparison`) for depth compare / PCF
     *  filtering. Implies a depth texture. Default false. */

    val comparison: Boolean?
}
