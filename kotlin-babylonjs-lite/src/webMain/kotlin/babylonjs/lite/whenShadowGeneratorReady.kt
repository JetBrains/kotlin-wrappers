// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Resolves once {@link isShadowGeneratorReady} is `true`. A caster set supplied while waiting
 * supersedes the awaited one, and the promise then follows the newer set. Rejects with the import
 * error when the preparation of the latest set fails; the generator then stays skipped.
 *
 * Does not replace awaiting `registerSceneWithShadowSupport()`, and is not a GPU recovery signal
 * (see {@link isShadowGeneratorReady}).
 */

external fun whenShadowGeneratorReady(shadowGenerator: ShadowGenerator): js.promise.Promise<js.void.Void>
