// Automatically generated - do not modify!

package electron.core

@kotlinx.js.JsPlainObject
external interface Privileges {
    /**
     * Default false.
     */
    var standard: Boolean?

    /**
     * Default false.
     */
    var secure: Boolean?

    /**
     * Default false.
     */
    var bypassCSP: Boolean?

    /**
     * Default false.
     */
    var allowServiceWorkers: Boolean?

    /**
     * Default false.
     */
    var supportFetchAPI: Boolean?

    /**
     * Whether the scheme can be loaded across origins. When true, contents served over
     * the scheme are readable from any origin, so only enable it for schemes whose
     * contents are safe to expose. When false, the scheme can not be loaded across
     * origins. Default false.
     */
    var corsEnabled: Boolean?

    /**
     * Default false.
     */
    var stream: Boolean?

    /**
     * Enable V8 code cache for the scheme, only works when `standard` is also set to
     * true. Default false.
     */
    var codeCache: Boolean?

    /**
     * Allow Chrome extensions to be used on pages served over this protocol. Default
     * false.
     */
    var allowExtensions: Boolean?
}
