// Automatically generated - do not modify!

package web.cssom

/**
 * The **`CSSPageDescriptors`** interface represents a CSS declaration block for an @page at-rule.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSPageDescriptors)
 */
open external class CSSPageDescriptors
private constructor() :
    CSSStyleDeclarationBase {
    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSPageDescriptors#margin)
     */
    open var margin: Margin

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSPageDescriptors#margin-bottom)
     */
    open var `margin-bottom`: MarginBottom

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSPageDescriptors#margin-left)
     */
    open var `margin-left`: MarginLeft

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSPageDescriptors#margin-right)
     */
    open var `margin-right`: MarginRight

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSPageDescriptors#margin-top)
     */
    open var `margin-top`: MarginTop

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSPageDescriptors#marginbottom)
     */
    open var marginBottom: MarginBottom

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSPageDescriptors#marginleft)
     */
    open var marginLeft: MarginLeft

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSPageDescriptors#marginright)
     */
    open var marginRight: MarginRight

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSPageDescriptors#margintop)
     */
    open var marginTop: MarginTop

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSPageDescriptors#size)
     */
    open var size: Size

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
