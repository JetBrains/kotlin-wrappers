package emotion.react

import csstype.RuleBuilder
import emotion.serialize.CSSObject
import js.objects.unsafeJso

inline fun GlobalProps.styles(
    crossinline block: RuleBuilder<CSSObject>.() -> Unit,
) {
    styles = unsafeJso(block)
}
