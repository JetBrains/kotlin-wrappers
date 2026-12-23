// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Remove one logical hierarchy instance with O(1) swap-remove semantics.
 *
 * If `index` is not the last active slot, the last logical instance moves into
 * `index` in every descendant mesh buffer.
 *
 * @param pool - Pool created by {@link createHierarchyInstancePool}.
 * @param index - Active logical instance index to remove.
 */

external fun removeHierarchyInstance(pool: HierarchyInstancePool, index: Double)
