// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * A fixed-capacity thin-instance pool for a transform-node hierarchy.
 *
 * The source meshes become the render carriers for the pool: each descendant
 * mesh receives its own thin-instance matrix buffer, and one logical hierarchy
 * instance updates the matching slot in every buffer.
 *
 * An instance matrix composes with the template's own world matrices, exactly
 * like adding a parent transform node above the hierarchy root: the identity
 * matrix reproduces the template unchanged.
 */

@JsPlainObject
external interface HierarchyInstancePool {
    /** Template hierarchy root used to build the pool. */

    val root: SceneNode

    /** Maximum number of logical hierarchy instances that can be active. */

    val capacity: Double

    /** Descendant meshes driven by this pool. */

    val meshes: js.array.ReadonlyArray<Mesh>

    /**
     * Current active logical hierarchy instance count.
     * Prefer {@link addHierarchyInstance}, {@link removeHierarchyInstance}, and
     * {@link setHierarchyInstanceCount} over mutating this field directly.
     */

    var count: Double
}
