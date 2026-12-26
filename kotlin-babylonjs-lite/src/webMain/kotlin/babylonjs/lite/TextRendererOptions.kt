// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for creating a standalone text renderer that draws directly to a surface. */

@JsPlainObject
external interface TextRendererOptions {
    var layers: js.array.ReadonlyArray<TextLayer>

    /** Default true. Set false for HUD overlays so the text pass preserves existing scene color. */

    var clear: Boolean?

    /** Default `{ r: 0, g: 0, b: 0, a: 1 }`. */

    var clearValue: (web.gpu.GPUColorDict)?
}
