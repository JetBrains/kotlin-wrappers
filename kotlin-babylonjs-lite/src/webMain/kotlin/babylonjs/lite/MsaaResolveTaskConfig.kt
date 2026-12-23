// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Configuration for `createMsaaResolveTask`. */

external interface MsaaResolveTaskConfig {
    var name: String?

    /** Multisampled colour render target to resolve. */

    var sourceTexture: RenderTarget

    /** Also resolve the source's depth attachment (sample 0) into `depthTexture`. Default false. */

    var depth: Boolean?
}
