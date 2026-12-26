// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Caller-owned CPU debug primitive in Lite coordinates. Rendering/disposal belongs to the caller. */

@JsPlainObject
external interface NavcatDebugGeometry {
    var kind: String /* "triangles" | "lines" | "points" */
    var positions: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    var colors: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    var indices: (js.typedarrays.Uint32Array<js.buffer.ArrayBuffer>)?
}
