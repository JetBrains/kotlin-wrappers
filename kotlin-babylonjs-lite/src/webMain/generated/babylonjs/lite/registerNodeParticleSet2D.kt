// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Register a built NPE set with a pure-2D SpriteRenderer. Each system gets one
 * bridge-owned layer, starts by default, and advances/syncs in the renderer's own
 * update hook. Disposing the renderer automatically detaches the binding.
 */

external fun registerNodeParticleSet2D(
    renderer: SpriteRenderer,
    `set`: NodeParticleSet,
    options: RegisterNodeParticleSet2DOptions? = definedExternally,
): NodeParticleSet2DBinding
