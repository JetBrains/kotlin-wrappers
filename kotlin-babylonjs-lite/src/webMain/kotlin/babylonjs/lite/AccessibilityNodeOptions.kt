// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Options used to register or update one logical object. */

external interface AccessibilityNodeOptions {
    var tag: AccessibilityTag?
    var parent: AccessibilityNode?

    /** Insert before a sibling; null appends. Omit to preserve the current position. */

    var before: AccessibilityNode?
    var hidden: Boolean?
    var disabled: Boolean?

    /** Application object represented by this node. Accessibility never disposes it. */

    var target: (JsAny /* object */)?
}
