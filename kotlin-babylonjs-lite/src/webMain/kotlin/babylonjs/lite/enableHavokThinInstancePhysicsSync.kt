// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Enable Havok rigid bodies for meshes with thin-instance matrices synchronously.
 *
 * Use this variant when an adapter must preserve a synchronous setup contract.
 * Enables explicit thin-body teleports unless `options.teleport` is `false`.
 * Native Lite applications should normally prefer {@link enableHavokThinInstancePhysics},
 * which loads the implementation on demand.
 */

external fun enableHavokThinInstancePhysicsSync(
    world: PhysicsWorld,
    options: HavokThinInstancePhysicsOptions? = definedExternally,
)
