// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Enable lazily loaded Havok rigid bodies for meshes with thin-instance matrices.
 * Call before creating those bodies; without this explicit opt-in, a thin-instance mesh creates one ordinary body.
 * Concurrent async calls share initialization using the first caller's options. Failed initialization can be retried.
 * @param world - The physics world to enable thin-instance bodies on.
 * @param options - `teleport` defaults to `true`. Pass `{ teleport: false }` to skip loading explicit thin-body
 * teleport support; {@link setPhysicsBodyTransform} then throws on thin bodies. Prestep and ordinary-body teleports are unchanged.
 */

external fun enableHavokThinInstancePhysics(
    world: PhysicsWorld,
    options: HavokThinInstancePhysicsOptions? = definedExternally,
): js.promise.Promise<js.void.Void>
