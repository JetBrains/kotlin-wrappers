// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for the experimental glTF neural material texture codec. */

@JsPlainObject
external interface NeuralTextureOptions {
    var decodeInShader: Boolean?
    var bakeMips: (String /* "generate" | "neural" */)?
    var runtimeFilter: (String /* "nearest" | "bilinear" | "trilinear" | "stochastic" */)?
    var lodBias: Double?
    var runtimeWeights: (String /* "texture" | "uniform" */)?
    var runtimePrecision: (String /* "f32" | "f16" */)?

    /** Accepted for compatibility; Lite uses a GPU-only decoder. */

    var allowCPUFallback: Boolean?
    var timing: Boolean?
}
