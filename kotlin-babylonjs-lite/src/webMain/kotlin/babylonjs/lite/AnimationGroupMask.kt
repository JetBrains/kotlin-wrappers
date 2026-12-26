// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Filter applied to an {@link AnimationGroup} (via `group.mask`) that restricts which
 * targets the group animates, matched by target name.
 *
 * A target is identified by its name (the glTF node / bone name). The same mask can be
 * reused across animation groups whose targets are named the same way. Matching is exact
 * and case-sensitive. Masked-out targets are left untouched and therefore stay at their
 * bind/rest pose (matching Babylon.js, which pauses those targets).
 *
 * Pure state: create with {@link createAnimationGroupMask} and read membership with
 * {@link animationGroupMaskRetainsTarget}. To change an active mask, toggle `mode` or
 * `disabled`, or replace the `names` array (assign a new array, or push/pop): the
 * controller re-resolves whenever `mode`, `disabled`, the `names` array reference, or
 * its length changes. Editing `names` in place at the same length (e.g. `names[0] = …`
 * or reordering) is NOT detected — assign a new `names` array, or reassign `group.mask`,
 * to apply such a change.
 */

@JsPlainObject
external interface AnimationGroupMask {
    /** How `names` is interpreted (Include vs Exclude). */

    var mode: AnimationGroupMaskMode

    /** Target (node/bone) names listed by the mask. */

    var names: js.array.ReadonlyArray<JsString>

    /** When true the mask is ignored and every target animates (default false). */

    var disabled: Boolean
}
