// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Enable mid-pass scene-color grabs for a single render task and return the live texture handle. The task is wrapped so transmissive draw calls can sample the opaque color rendered earlier in the same pass. */

external fun enableRenderTaskTransmission(
    task: RenderTask,
    engine: EngineContext,
    options: TransmissionOptions? = definedExternally,
): SceneColorGrab
