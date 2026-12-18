package karakum.csstype

import karakum.common.ConversionResult

internal fun getConstants(): Sequence<ConversionResult> =
    sequenceOf(
        Auto,
        None,
        Normal,
        Round,
        Slash,
    ).map { it.constant() }
