package karakum.csstype

import karakum.common.ConversionResult

internal fun getConstants(): Sequence<ConversionResult> =
    sequenceOf(
        Auto,
        None,
        Normal,
        Round,
        Slash,
        At,
    ).map { it.constant() }
