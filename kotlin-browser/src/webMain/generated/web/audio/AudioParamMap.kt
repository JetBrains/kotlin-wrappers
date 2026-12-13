// Automatically generated - do not modify!

package web.audio

import js.array.Tuple2
import js.collections.ReadonlyMap
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

/**
 * The **`AudioParamMap`** interface of the Web Audio API represents an iterable and read-only set of multiple audio parameters.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/AudioParamMap)
 */
open external class AudioParamMap
private constructor() :
    ReadonlyMap<AudioParamName, AudioParam> {

    /* `ReadonlyMap` overrides */

    override val size: Int
    override fun entries(): JsIterator<Tuple2<AudioParamName, AudioParam>>
    override fun forEach(action: (value: AudioParam, key: AudioParamName) -> Unit)
    override fun get(key: AudioParamName): AudioParam?
    override fun has(key: AudioParamName): Boolean
    override fun keys(): JsIterator<AudioParamName>
    override fun values(): JsIterator<AudioParam>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<AudioParamName, AudioParam>>
}
