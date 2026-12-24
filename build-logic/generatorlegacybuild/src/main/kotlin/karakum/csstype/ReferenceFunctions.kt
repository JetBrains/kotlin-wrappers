package karakum.csstype

import karakum.common.ConversionResult

internal fun referenceFunctions(): Sequence<ConversionResult> =
    sequenceOf(
        function(
            name = "attr",
            returnType = "Content",
            parameters = arrayOf(
                "name" to "String",
            ),
        ),
        function(
            name = "env",
            returnType = "T",
            parameters = arrayOf(
                "id" to IDENT,
            ),
        ),
        function(
            name = "env",
            returnType = "T",
            parameters = arrayOf(
                "id" to IDENT,
                "fallback" to "T",
            ),
        ),
        function(
            name = "url",
            returnType = URL,
            parameters = arrayOf(
                "value" to "String",
            ),
        ),
        function(
            name = "var",
            returnType = "T",
            parameters = arrayOf(
                "name" to "$PROPERTY_NAME<T>",
            ),
        ),
        function(
            name = "var",
            returnType = "T",
            parameters = arrayOf(
                "name" to "$PROPERTY_NAME<T>",
                "fallback" to "T",
            ),
        ),
    ).mergeFunctions()
