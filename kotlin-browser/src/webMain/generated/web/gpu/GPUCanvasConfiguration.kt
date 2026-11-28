// Automatically generated - do not modify!

package web.gpu

import js.array.ReadonlyArray
import kotlinx.js.JsPlainObject
import web.canvas.CanvasToneMapping
import web.images.PredefinedColorSpace

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUCanvasContext/configure#configuration)
 */
@JsPlainObject
external interface GPUCanvasConfiguration {
    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUCanvasContext/configure#alphamode)
     */
    var alphaMode: GPUCanvasAlphaMode?

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUCanvasContext/configure#colorspace)
     */
    var colorSpace: PredefinedColorSpace?

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUCanvasContext/configure#device)
     */
    var device: GPUDevice

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUCanvasContext/configure#format)
     */
    var format: GPUTextureFormat

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUCanvasContext/configure#tonemapping)
     */
    var toneMapping: CanvasToneMapping?

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUCanvasContext/configure#usage)
     */
    var usage: GPUTextureUsage?

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUCanvasContext/configure#viewformats)
     */
    var viewFormats: ReadonlyArray<GPUTextureFormat>?
}
