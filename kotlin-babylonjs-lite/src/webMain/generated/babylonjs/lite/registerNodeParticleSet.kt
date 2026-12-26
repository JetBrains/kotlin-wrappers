// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Register a built node particle set with the scene: each system is rendered as a camera-facing billboard
 * system and advanced once per frame (scaled by the real frame delta). Like Babylon.js, a system draws nothing while it
 * is not started: before its start, and after it ends. A system leaves the scene once it is disposed: a dispose-on-stop
 * system when it ends, or any system whose `_disposed` flag its owner sets. A disposed system draws nothing from its next
 * frame on, and its registration is released after that frame. An already-disposed system is not registered. A system
 * without a texture neither animates nor draws until it has one, like a Babylon.js system that is not ready, and a set
 * whose scene is disposed while it registers stops registering.
 * Use this for live/interactive scenes. Deterministic parity scenes drive the simulation manually instead
 * (seed RNG → step N → sync → freeze).
 */

external fun registerNodeParticleSet(
    scene: SceneContext,
    `set`: NodeParticleSet,
    options: RegisterNodeParticleOptions? = definedExternally,
)
