// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a physics aggregate: body + shape + material wired together.
 * `mass === 0` → STATIC, `mass > 0` → DYNAMIC.
 * Primitive shape geometry is auto-sized from the mesh bounding box when not specified.
 */

external fun createPhysicsAggregate(
    world: PhysicsWorld,
    node: Mesh,
    type: PhysicsShapeType,
    options: PhysicsAggregateOptions,
): PhysicsAggregate
