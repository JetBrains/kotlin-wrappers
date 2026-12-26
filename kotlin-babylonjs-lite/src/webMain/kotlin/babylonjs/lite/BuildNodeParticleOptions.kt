// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for building a node-particle set. */

@JsPlainObject
external interface BuildNodeParticleOptions {
    /** Emitter world position (translation-only emitter). Ignored when {@link BuildNodeParticleOptions.emitterWorldMatrix} is set. */

    var emitter: Vec3?

    /** Emitter world matrix (translation + rotation + scale). Takes precedence over {@link BuildNodeParticleOptions.emitter}. */

    var emitterWorldMatrix: Mat4?

    /** Base URL used to resolve relative texture URLs in the graph (mirrors BJS texture-base resolution). */

    var textureBaseUrl: String?
}
