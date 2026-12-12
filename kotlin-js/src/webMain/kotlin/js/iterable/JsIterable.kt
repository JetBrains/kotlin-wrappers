package js.iterable

import js.hacks.safeCall
import js.symbol.Symbol

/**
 * [MDN Reference](https://developer.mozilla.org/en-US/docs/Web/JavaScript/Reference/Iteration_protocols#the_iterable_protocol)
 */
external interface JsIterable<out T : JsAny?> :
    JsAny {

    @JsSymbol("iterator")
    fun `[@@iterator]`(): JsIterator<T>
}

internal fun <T : JsAny?> JsIterable<T>.jsIterator(): JsIterator<T> =
    safeCall(Symbol.iterator)

operator fun <T : JsAny?> JsIterable<T>.iterator(): Iterator<T> {
    val iterator = this.jsIterator()
    return generateSequence {
        val result = iterator.next()
        if (isYield(result)) result else null
    }.map { it.value }
        .iterator()
}
