// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Returns the borrowed depth-array texture wrapper used by a custom CSM receiver.
 *
 * The wrapper shares the generator's texture and comparison sampler, is cached per
 * generator, and remains valid for the generator's lifetime. Callers must not dispose
 * or release it independently.
 *
 * @param sg - A cascaded-shadow generator from {@link createCsmDirectionalShadowGenerator}.
 * @returns A stable `Texture2D` with a 2d-array depth view.
 */

external fun getCsmReceiverTexture(sg: ShadowGenerator): Texture2D
