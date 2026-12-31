// Automatically generated - do not modify!

package web.mediacapabilities

import js.numbers.UInt53
import kotlinx.js.JsPlainObject
import web.mime.MimeType

@JsPlainObject
external interface VideoConfiguration {
    var bitrate: UInt53
    var colorGamut: ColorGamut?
    var contentType: MimeType
    var framerate: Double
    var hasAlphaChannel: Boolean?
    var hdrMetadataType: HdrMetadataType?
    var height: Int
    var scalabilityMode: String?
    var transferFunction: TransferFunction?
    var width: Int
}
