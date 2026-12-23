// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Set the active logical hierarchy instance count without reallocating buffers.
 *
 * This mirrors {@link setThinInstanceCount}: it only changes how many existing
 * slots draw. Newly exposed slots are not initialized here; use
 * {@link addHierarchyInstance} when growing with a new matrix, or immediately
 * call {@link setHierarchyInstanceMatrix} before the next frame.
 *
 * @param pool - Pool created by {@link createHierarchyInstancePool}.
 * @param count - New active logical instance count, from 0 to `pool.capacity`.
 */

external fun setHierarchyInstanceCount(pool: HierarchyInstancePool, count: Double)
