// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Add one or more render-target dependencies to the pass. Idempotent
 *  (Set semantics). Mirrors BJS `FrameGraphRenderPass.addDependencies`,
 *  promoted onto the base `Pass` because every future pass type
 *  (compute / copy / object-list) needs the same surface. */

external fun addPassDependencies(pass: Pass, deps: JsAny /* RenderTarget | ReadonlyKeyword RenderTarget[] */)
