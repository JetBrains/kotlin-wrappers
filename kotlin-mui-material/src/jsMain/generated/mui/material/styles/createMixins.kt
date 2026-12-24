// Automatically generated - do not modify!

@file:JsModule("@mui/material/styles")

package mui.material.styles

import kotlinx.js.JsPlainObject
import mui.system.Breakpoints

@JsPlainObject
external interface BaseCSSProperties : react.CSSProperties {
    @JsName("@font-face")
    var fontFace: Any? /* Fontface | Fontface[] */
}

@JsPlainObject
external interface CSSProperties : BaseCSSProperties {
// Allow pseudo selectors and media queries
// `unknown` is used since TS does not allow assigning an interface without
// an index signature to one with an index signature. This is to allow type safe
// module augmentation.
// Technically we want any key not typed in `BaseCSSProperties` to be of type
// `CSSProperties` but this doesn't work. The index signature needs to cover
// BaseCSSProperties as well. Usually you would use `BaseCSSProperties[keyof BaseCSSProperties]`
// but this would not allow assigning React.CSSProperties to CSSProperties
// [k: string]: unknown | CSSProperties
}

@JsPlainObject
external interface Mixins : mui.system.Mixins {
    val toolbar: CSSProperties
}

@JsPlainObject
external interface MixinsOptions : Mixins {
// ... use interface declaration merging to add custom mixin options
}

@JsName("private_createMixins")
external fun createMixins(
    breakpoints: Breakpoints,
    mixins: MixinsOptions,
): Mixins
