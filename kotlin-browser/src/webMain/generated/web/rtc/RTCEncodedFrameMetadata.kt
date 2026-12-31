// Automatically generated - do not modify!

package web.rtc

import js.array.ReadonlyArray
import js.numbers.JsUInt
import kotlinx.js.JsPlainObject
import web.mime.MimeType

@JsPlainObject
external interface RTCEncodedFrameMetadata {
    var contributingSources: ReadonlyArray<JsUInt>?
    var mimeType: MimeType?
    var payloadType: Short /* unsigned byte */?
    var rtpTimestamp: Int?
    var synchronizationSource: Int?
}
