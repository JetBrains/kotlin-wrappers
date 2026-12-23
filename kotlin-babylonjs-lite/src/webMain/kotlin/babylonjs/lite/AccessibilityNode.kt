// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** One object in an accessibility tree. Change it through {@link updateAccessibilityNode}. */

external interface AccessibilityNode {
    var tag: AccessibilityTag?
    var parent: AccessibilityNode?
    val children: js.array.ReadonlyArray<AccessibilityNode>
    var hidden: Boolean
    var disabled: Boolean
    var target: (JsAny /* object */)?
}
