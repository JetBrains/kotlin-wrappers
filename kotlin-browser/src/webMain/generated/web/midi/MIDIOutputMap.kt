// Automatically generated - do not modify!

package web.midi

import js.array.Tuple2
import js.collections.ReadonlyMap
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

/**
 * The **`MIDIOutputMap`** read-only interface of the Web MIDI API provides the set of MIDI output ports that are currently available.
 * Available only in secure contexts.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MIDIOutputMap)
 */
open external class MIDIOutputMap
private constructor() :
    ReadonlyMap<JsString, MIDIOutput> {

    /* `ReadonlyMap` overrides */

    override val size: Int
    override fun entries(): JsIterator<Tuple2<JsString, MIDIOutput>>
    override fun forEach(action: (value: MIDIOutput, key: JsString) -> Unit)
    override fun get(key: JsString): MIDIOutput?
    override fun has(key: JsString): Boolean
    override fun keys(): JsIterator<JsString>
    override fun values(): JsIterator<MIDIOutput>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<JsString, MIDIOutput>>
}
