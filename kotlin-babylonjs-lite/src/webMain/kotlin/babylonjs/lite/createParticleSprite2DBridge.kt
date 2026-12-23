// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a pure-2D render bridge for `system`.
 *
 * The NPE graph's texture loads asynchronously; call this only after graph build
 * promises have settled and `system.texture` is available.
 */

external fun createParticleSprite2DBridge(
    system: ParticleSystem,
    options: ParticleSprite2DBridgeOptions? = definedExternally,
): ParticleSprite2DBridge
