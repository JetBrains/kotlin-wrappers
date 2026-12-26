// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * `EffectRenderer` — a fullscreen-effect `RenderingContext` that draws
 * directly to the swapchain without a `SceneContext` or frame-graph task.
 * Use `registerEffectRenderer` / `unregisterEffectRenderer` to attach it to
 * an engine, then call `startEngine` as usual.
 *
 * For offscreen render-to-texture workflows (effect result consumed by a
 * scene material) continue to use `createEffectRenderTask` inside a scene
 * frame graph.
 */

@JsPlainObject
external interface EffectRenderer : RenderingContext_2 {
    val name: String
}
