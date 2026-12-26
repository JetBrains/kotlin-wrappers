// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Synchronous query callbacks receive borrowed views; copy retained values and do not reenter navigation. */

@JsPlainObject
external interface NavcatFilter {
    var includeFlags: Double?
    var excludeFlags: Double?
    var pass: ((node: NavcatNode) -> Boolean)?

    /** Vector and node views are valid only during this call. Must return a finite nonnegative cost. Costs below distance inherit the SDK heuristic's limitations. */

    var cost: ((from: Vec3, to: Vec3, current: NavcatNode, previous: NavcatNode, next: NavcatNode) -> Double)?
}
