// Automatically generated - do not modify!

package web.performance

import js.array.Tuple2
import js.collections.ReadonlyMap
import js.iterable.JsIterator
import js.numbers.JsInt
import js.symbol.NoSymbolSupportOnWasm
import web.events.EventType

open external class EventCounts
private constructor() :
    ReadonlyMap.Mixin<EventType<*>, JsInt> {

    /* `ReadonlyMap` overrides */

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<EventType<*>, JsInt>>
}
