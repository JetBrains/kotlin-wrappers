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
    ReadonlyMap.Mixin<AudioParamName, AudioParam> {

    /* `ReadonlyMap` overrides */

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<AudioParamName, AudioParam>>
}
