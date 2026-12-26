// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Opaque GPU geometry handle (user never touches these). */

@JsPlainObject
external interface MeshGPU {
    val positionBuffer: web.gpu.GPUBuffer
    val normalBuffer: web.gpu.GPUBuffer
    val tangentBuffer: (web.gpu.GPUBuffer)?
    val uvBuffer: web.gpu.GPUBuffer
    val uv2Buffer: (web.gpu.GPUBuffer)?
    val colorBuffer: (web.gpu.GPUBuffer)?
    val hasUv: Boolean?
    val hasUv2: Boolean?
    val hasTangent: Boolean?
    val hasColor: Boolean?
    val indexBuffer: web.gpu.GPUBuffer
    val indexCount: Double
    val indexFormat: web.gpu.GPUIndexFormat
}
