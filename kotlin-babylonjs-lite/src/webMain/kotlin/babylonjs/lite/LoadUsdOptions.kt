// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for {@link loadUsd}. Paths in `files` share a virtual filesystem with `rootFileName`. */

@JsPlainObject
external interface LoadUsdOptions {
    /** Relative virtual path of the root layer. Inferred from the URL or File when omitted. */

    var rootFileName: String?

    /** Referenced layers, payloads and textures. Preserve their authored relative paths and case. */

    var files: (js.objects.Record<JsString, UsdBinaryInput>)?

    /** Allow conservative filename fallback for unresolved references. Default true. */

    var resolveByFileName: Boolean?

    /** Directory containing the shared protocol-v5 worker, glue, WASM and data files. Defaults to the Babylon.js CDN. */

    var runtimeBaseUrl: String?

    /** Cancels fetching, extraction and materialization, releasing partial resources. */

    var signal: (web.abort.AbortSignal)?

    /** Reports loading phases. Exceptions thrown by this callback reject the import. */

    var onProgress: ((progress: UsdProgress) -> Unit)?

    /** Receives native OpenUSD diagnostics. */

    var onLog: ((level: String /* "info" | "warning" | "error" */, message: String) -> Unit)?
}
