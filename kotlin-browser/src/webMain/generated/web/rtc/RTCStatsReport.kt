// Automatically generated - do not modify!

package web.rtc

import js.array.Tuple2
import js.collections.ReadonlyMap
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

/**
 * The **`RTCStatsReport`** interface of the WebRTC API provides a statistics report for a RTCPeerConnection, RTCRtpSender, or RTCRtpReceiver.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/RTCStatsReport)
 */
open external class RTCStatsReport
private constructor() :
    ReadonlyMap<JsString, JsAny?> {

    /* `ReadonlyMap` overrides */

    override val size: Int
    override fun entries(): JsIterator<Tuple2<JsString, JsAny?>>
    override fun forEach(action: (value: JsAny?, key: JsString) -> Unit)
    override fun get(key: JsString): JsAny?
    override fun has(key: JsString): Boolean
    override fun keys(): JsIterator<JsString>
    override fun values(): JsIterator<JsAny?>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<JsString, JsAny?>>
}
