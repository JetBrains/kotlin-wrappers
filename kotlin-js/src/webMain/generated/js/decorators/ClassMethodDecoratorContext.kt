// Automatically generated - do not modify!

package js.decorators

import js.function.JsFunction
import js.objects.PropertyKey

/**
 * Context provided to a class method decorator.
 * @template This The type on which the class element will be defined. For a static class element, this will be
 * the type of the constructor. For a non-static class element, this will be the type of the instance.
 * @template Value The type of the decorated class method.
 */
external interface ClassMethodDecoratorContext<This : JsAny, Value : JsFunction<*, *> /* generic function */> {
    /** The kind of class element that was decorated. */
    val kind: DecoratorContextKind.method

    /** The name of the decorated class element. */
    val name: PropertyKey

    /** A value indicating whether the class element is a static (`true`) or instance (`false`) element. */
    val static: Boolean

    /** A value indicating whether the class element has a private name. */
    val private: Boolean

    /** An object that can be used to access the current value of the class element at runtime. */
    val access: Access<This, Value>

    interface Access<This : JsAny, Value : JsFunction<*, *> /* generic function */> {
        /**
         * Determines whether an object has a property with the same name as the decorated element.
         */
        fun has(o: This): Boolean

        /**
         * Gets the current value of the method from the provided object.
         *
         * @example
         * let fn = context.access.get(instance);
         */
        fun get(o: This): Value
    }

    /**
     * Adds a callback to be invoked either after static methods are defined but before
     * static initializers are run (when decorating a `static` element), or before instance
     * initializers are run (when decorating a non-`static` element).
     *
     * @example
     * ```ts
     * function bound<This, Value extends (...args: any) => any>(
     *   value: Value,
     *   context: ClassMethodDecoratorContext<This, Value>,
     * ) {
     *   if (context.private) throw new TypeError("Not supported on private methods.");
     *   context.addInitializer(function (this: This) {
     *     const self = this as Record<PropertyKey, any>;
     *     self[context.name] = self[context.name].bind(this);
     *   });
     * }
     *
     * class C {
     *   message = "Hello";
     *
     *   @bound
     *   m() {
     *     console.log(this.message);
     *   }
     * }
     * ```
     */
    fun addInitializer(initializer: (/* this: This */) -> Unit)

    val metadata: DecoratorMetadata
}
