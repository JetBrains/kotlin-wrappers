// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Handle to a render task's scene-color grab, returned by `enableRenderTaskTransmission`. */

@JsPlainObject
external interface SceneColorGrab {
    /** The live opaque-scene-color texture sampled by transmissive surfaces, or null before the
     *  frame graph has built the task at least once. Its identity changes when the task rebuilds
     *  (e.g. on resize), so consumers that bind it to a custom material should re-bind when it
     *  changes. */

    val texture: Texture2D?

    /** The live opaque-scene DEPTH grab (`grabDepth: true`): the task's depth attachment as of the moment
     *  the first transmissive surface draws, resolved to a single-sample `r32float` (raw NDC depth as
     *  stored; a cleared texel means no geometry). Null before the target builds or when `grabDepth` is
     *  off. Identity changes when the task rebuilds (e.g. on resize) — re-bind on change. */

    val depthTexture: Texture2D?
}
