// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Storage data for a pick discard/world-adjust rule. Lite injects the WGSL declaration and owns the GPU buffer upload. */

@JsPlainObject
external interface PickDiscardStorage {
    /** WGSL variable name declared at `@group(2) @binding(index)`; must be unique within the rule. */

    val name: String

    /** WGSL storage type, for example `array<vec4<f32>>`. */

    val type: String

    /** Also expose this binding to `worldAdjustWgsl` in the vertex stage. Omit for fragment-only discard data. */

    val vertex: Boolean?

    /** Per-mesh data for the current pick. Return `null` to draw that mesh with the default picker. */

    val `data`: (mesh: Mesh) -> js.buffer.ArrayBufferView<js.buffer.ArrayBuffer>
}
