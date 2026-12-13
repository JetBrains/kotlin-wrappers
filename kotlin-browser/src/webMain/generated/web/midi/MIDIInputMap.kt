// Automatically generated - do not modify!

package web.midi

import js.array.Tuple2
import js.collections.ReadonlyMap
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

/**
 * The **`MIDIInputMap`** read-only interface of the Web MIDI API provides the set of MIDI input ports that are currently available.
 * Available only in secure contexts.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MIDIInputMap)
 */
open external class MIDIInputMap
private constructor() :
    ReadonlyMap<JsString, MIDIInput> {

    /* `ReadonlyMap` overrides */

    override val size: Int
    override fun entries(): JsIterator<Tuple2<JsString, MIDIInput>>
    override fun forEach(action: (value: MIDIInput, key: JsString) -> Unit)
    override fun get(key: JsString): MIDIInput?
    override fun has(key: JsString): Boolean
    override fun keys(): JsIterator<JsString>
    override fun values(): JsIterator<MIDIInput>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<JsString, MIDIInput>>
}
