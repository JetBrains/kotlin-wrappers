// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a Havok physics world and register per-frame stepping on the scene.
 *
 * The caller is responsible for loading the WASM binary externally:
 * ```ts
 *   import HavokPhysics from "@babylonjs/havok";
 *   const hknp = await HavokPhysics({ locateFile: () => "/HavokPhysics.wasm" });
 *   const world = createHavokWorld(scene, hknp);
 * ```
 *
 * For Large World Rendering, call {@link enableHavokFloatingOrigin} on the returned world (before
 * creating any bodies) to opt into multi-region floating-origin simulation.
 */

external fun createHavokWorld(scene: SceneContext, hknp: JsAny?, gravity: Vec3? = definedExternally): PhysicsWorld
