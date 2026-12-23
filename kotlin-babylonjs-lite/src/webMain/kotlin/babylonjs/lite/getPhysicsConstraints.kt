// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Constraints created in this world and not released, in creation order.
 * Live readonly array; copy for a snapshot. Empty after disposePhysics.
 * Removing a body does not delist its constraints: hide visuals if either body is unlisted.
 * Thin bodies bind instance 0 only; constraints spanning floating-origin regions are unsupported.
 */

external fun getPhysicsConstraints(world: PhysicsWorld): js.array.ReadonlyArray<PhysicsConstraint>
