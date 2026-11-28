// Automatically generated - do not modify!

package web.cssom

import js.array.ArrayLike
import js.internal.InternalApi
import web.errors.DOMExceptionType.NoModificationAllowedError
import web.errors.JsThrows

/**
 * The **`CSSStyleDeclaration`** interface is the base class for objects that represent CSS declaration blocks with different supported sets of CSS style information:
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSStyleDeclaration)
 */
/* mixin */
@SubclassOptInRequired(InternalApi::class)
external interface CSSStyleDeclarationBase :
    ArrayLike<JsString> {
    /**
     * The **`cssText`** property of the CSSStyleDeclaration interface returns or sets the text of the element's inline style declaration only.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSStyleDeclaration/cssText)
     */
    var cssText: String

    /**
     * The read-only property returns an integer that represents the number of style declarations in this CSS declaration block.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSStyleDeclaration/length)
     */
    override val length: Int

    /**
     * The **`CSSStyleDeclaration.parentRule`** read-only property returns a CSSRule that is the parent of this style block, e.g., a CSSStyleRule representing the style for a CSS selector.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSStyleDeclaration/parentRule)
     */
    val parentRule: CSSRule?

    /**
     * The **`CSSStyleDeclaration.getPropertyPriority()`** method interface returns a string that provides all explicitly set priorities on the CSS property.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSStyleDeclaration/getPropertyPriority)
     */
    fun getPropertyPriority(property: PropertyName<*>): String
    fun getPropertyPriority(property: String): String

    /**
     * The **`CSSStyleDeclaration.getPropertyValue()`** method interface returns a string containing the value of a specified CSS property.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSStyleDeclaration/getPropertyValue)
     */
    fun <T : JsAny> getPropertyValue(property: PropertyName<T>): T
    fun getPropertyValue(property: String): String

    /**
     * The **`CSSStyleDeclaration.item()`** method interface returns a CSS property name from a CSSStyleDeclaration by index.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSStyleDeclaration/item)
     */
    fun item(index: Int): String

    /**
     * The **`CSSStyleDeclaration.removeProperty()`** method interface removes a property from a CSS style declaration object.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSStyleDeclaration/removeProperty)
     */
    @JsThrows(NoModificationAllowedError::class)
    fun <T : JsAny> removeProperty(property: PropertyName<T>): T

    @JsThrows(NoModificationAllowedError::class)
    fun removeProperty(property: String): String

    /**
     * The **`CSSStyleDeclaration.setProperty()`** method interface sets a new value for a property on a CSS style declaration object.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSStyleDeclaration/setProperty)
     */
    @JsThrows(NoModificationAllowedError::class)
    fun <T : JsAny> setProperty(
        property: PropertyName<T>,
        value: T?,
        priority: String = definedExternally,
    )

    @JsThrows(NoModificationAllowedError::class)
    fun setProperty(
        property: String,
        value: String?,
        priority: String = definedExternally,
    )
}
