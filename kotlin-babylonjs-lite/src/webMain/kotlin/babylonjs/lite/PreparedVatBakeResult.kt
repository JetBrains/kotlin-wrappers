// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** CPU data for a VAT baked outside the current runtime. The matrix payload uses the same layout as
 *  {@link VatBakeResult.texture}: `frameCount` rows of `boneCount * 4` RGBA32F texels. */

@JsPlainObject
external interface PreparedVatBakeResult {
    val boneCount: Double
    val frameCount: Double
    val `data`: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val clips: js.objects.Record<JsString, VatClip>
    val boneOrigins: (js.objects.Record<JsNumber, js.typedarrays.Float32Array<js.buffer.ArrayBuffer>>)?
    val boneMatrices: (js.objects.Record<JsNumber, js.typedarrays.Float32Array<js.buffer.ArrayBuffer>>)?
}
