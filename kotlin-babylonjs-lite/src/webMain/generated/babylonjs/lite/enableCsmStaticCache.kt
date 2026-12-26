// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Enables the opt-in static/dynamic caster cache for a CSM generator.
 *
 * Call and await this before registering the scene or requesting the generator's
 * receiver texture. The cache implementation is dynamically imported, so CSM scenes
 * that do not call this function fetch none of its code.
 */

external fun enableCsmStaticCache(
    engine: EngineContext,
    sg: ShadowGenerator,
    options: CsmStaticCacheOptions,
): js.promise.Promise<js.void.Void>
