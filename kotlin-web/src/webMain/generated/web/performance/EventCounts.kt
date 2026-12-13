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
    ReadonlyMap<EventType<*>, JsInt> {

    /* `ReadonlyMap` overrides */

    override val size: Int
    override fun entries(): JsIterator<Tuple2<EventType<*>, JsInt>>
    override fun forEach(action: (value: JsInt, key: EventType<*>) -> Unit)
    override fun get(key: EventType<*>): JsInt?
    override fun has(key: EventType<*>): Boolean
    override fun keys(): JsIterator<EventType<*>>
    override fun values(): JsIterator<JsInt>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<EventType<*>, JsInt>>
}
