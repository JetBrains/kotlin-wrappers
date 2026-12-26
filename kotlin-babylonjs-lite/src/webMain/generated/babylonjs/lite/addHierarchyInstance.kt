// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Add one logical hierarchy instance and return its slot index.
 *
 * The same root matrix is expanded into each descendant mesh's thin-instance
 * buffer so child offsets, rotations, and scales are preserved. It composes with
 * the template hierarchy rather than replacing the root world matrix, so the
 * identity matrix draws the template where it already is.
 *
 * @param pool - Pool created by {@link createHierarchyInstancePool}.
 * @param matrix - World-space transform applied on top of the template hierarchy.
 */

external fun addHierarchyInstance(pool: HierarchyInstancePool, matrix: Mat4): Double
