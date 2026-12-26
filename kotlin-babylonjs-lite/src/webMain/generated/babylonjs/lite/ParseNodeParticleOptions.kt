// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link parseNodeParticleSetFromSnippet}. */

@JsPlainObject
external interface ParseNodeParticleOptions : BuildNodeParticleOptions {
    /** Inline graph JSON (string or parsed object); bypasses the network. */

    var json: (JsAny /* string | object */)?

    /** Override the snippet server origin. */

    var snippetServer: String?
}
