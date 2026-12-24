// Automatically generated - do not modify!

package web.cssom

/**
 * The **`CSSFontFaceDescriptors`** interface represents a CSS declaration block for an @font-face at-rule.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSFontFaceDescriptors)
 */
open external class CSSFontFaceDescriptors
private constructor() :
    CSSStyleDeclarationBase {
    open var `font-display`: FontDisplay
    open var `font-family`: FontFamily
    open var `font-feature-settings`: FontFeatureSettings
    open var `font-stretch`: FontStretch
    open var `font-style`: FontStyle
    open var `font-weight`: FontWeight
    open var `font-width`: FontWidth
    open var fontDisplay: FontDisplay
    open var fontFamily: FontFamily
    open var fontFeatureSettings: FontFeatureSettings
    open var fontStretch: FontStretch
    open var fontStyle: FontStyle
    open var fontWeight: FontWeight
    open var fontWidth: FontWidth
    open var `size-adjust`: SizeAdjust
    open var sizeAdjust: SizeAdjust
    open var src: String
    open var `unicode-range`: String
    open var unicodeRange: String

    /* `CSSStyleDeclarationBase` overrides */

    override var cssText: String
    override val length: Int
    override val parentRule: CSSRule?
    override fun getPropertyPriority(property: PropertyName<*>): String
    override fun getPropertyPriority(property: String): String
    override fun <T : JsAny> getPropertyValue(property: PropertyName<T>): T
    override fun getPropertyValue(property: String): String
    override fun item(index: Int): String
    override fun <T : JsAny> removeProperty(property: PropertyName<T>): T
    override fun removeProperty(property: String): String
    override fun <T : JsAny> setProperty(
        property: PropertyName<T>,
        value: T?,
        priority: String,
    )

    override fun setProperty(
        property: String,
        value: String?,
        priority: String,
    )
}
