// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Exact indexed draw selection. Indices are relative to the selected vertex window.
 *  Offsets/counts are elements, not bytes; zero and non-triangle counts are valid. */

@JsPlainObject
external interface MeshDrawRange {
    val vertices: MeshGeometryRange
    val indices: MeshGeometryRange
}
