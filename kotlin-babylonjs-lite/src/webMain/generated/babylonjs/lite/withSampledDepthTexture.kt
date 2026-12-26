// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Opt in to a sampled depth facade by passing this helper to an RTT factory.
 *  Requires a single-sample depth attachment. The target keeps attachment ownership;
 *  materials acquire their own sampling references. */

external fun withSampledDepthTexture(engine: EngineContext, target: RenderTarget): Texture2D
