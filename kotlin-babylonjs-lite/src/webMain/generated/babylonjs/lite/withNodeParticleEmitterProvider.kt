// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Return a provider-backed copy of options while preserving builder-specific option fields.
 * Samples and validates the provider once before returning. The provider takes precedence over any `emitter` or `emitterWorldMatrix` in `options`; provider errors and invalid matrices throw synchronously.
 */

external fun <T : JsAny /* object */> withNodeParticleEmitterProvider(
    provider: NodeParticleEmitterProvider,
    options: (T /* T & BuildNodeParticleOptions */)? = definedExternally,
): T /* T & BuildNodeParticleOptions */
