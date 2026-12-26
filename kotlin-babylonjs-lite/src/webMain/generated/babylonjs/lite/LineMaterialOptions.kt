// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for the unlit material used by line-list meshes. */

@JsPlainObject
external interface LineMaterialOptions {
    val name: String?
    val color: Color4?
    val useVertexColor: Boolean?
    val useVertexAlpha: Boolean?
    val useThinInstances: Boolean?
    val useThinInstanceColors: Boolean?
    val depthWrite: Boolean?
    val depthCompare: (web.gpu.GPUCompareFunction)?
}
