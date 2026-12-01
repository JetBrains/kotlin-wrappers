// Automatically generated - do not modify!

@file:JsModule("@mui/material/styles")

package mui.material.styles

import js.array.ReadonlyArray
import kotlinx.js.JsPlainObject
import mui.system.Breakpoint
import mui.system.Breakpoints

@JsPlainObject
external interface ResponsiveFontSizesOptions {
    val breakpoints: ReadonlyArray<Breakpoint>?

    val disableAlign: Boolean?

    val factor: Double?

    val variants: ReadonlyArray<TypographyVariant>?
}

@JsPlainObject
external interface ResponsiveFontSizesTheme {
    val typography: TypographyVariants

    val breakpoints: Breakpoints
}

external fun <T : ResponsiveFontSizesTheme> responsiveFontSizes(
    theme: T,
    options: ResponsiveFontSizesOptions = definedExternally,
): T
