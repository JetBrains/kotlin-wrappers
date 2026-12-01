// Automatically generated - do not modify!

package electron.core

@kotlinx.js.JsPlainObject
external interface Extension {
// Docs: https://electronjs.org/docs/api/structures/extension
    /**
     * A per-load identifier Chromium generates for the extension, used in place of
     * `id` in the `chrome-extension://` URLs of web accessible resources declared with
     * `use_dynamic_url`. It changes every time the extension is loaded.
     */
    var dynamicId: String
    var id: String

    /**
     * Copy of the extension's manifest data.
     */
    var manifest: Any?
    var name: String

    /**
     * The extension's file path.
     */
    var path: String

    /**
     * The extension's `chrome-extension://` URL.
     */
    var url: String
    var version: String
}
