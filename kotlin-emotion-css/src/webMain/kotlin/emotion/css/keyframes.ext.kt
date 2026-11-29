package emotion.css

import emotion.serialize.CSSProperties
import js.objects.Record
import js.objects.recordOf
import js.objects.unsafeJso
import web.cssom.AnimationName
import web.cssom.CssDsl
import web.cssom.Percentage
import web.cssom.pct

typealias Keyframes = Record<Percentage, CSSProperties>

private val FROM_PERCENTAGE = 0.pct
private val TO_PERCENTAGE = 100.pct

@CssDsl
class KeyframesBuilder {
    private val keyframes: Keyframes = recordOf()

    operator fun Percentage.invoke(
        block: CSSProperties.() -> Unit,
    ) {
        keyframes[this] = unsafeJso(block)
    }

    fun from(
        block: CSSProperties.() -> Unit,
    ) {
        FROM_PERCENTAGE(block)
    }

    fun to(
        block: CSSProperties.() -> Unit,
    ) {
        TO_PERCENTAGE(block)
    }

    fun build(): Keyframes = keyframes
}

inline fun keyframes(
    block: KeyframesBuilder.() -> Unit,
): AnimationName =
    keyframes(
        KeyframesBuilder()
            .apply(block)
            .build(),
    )
