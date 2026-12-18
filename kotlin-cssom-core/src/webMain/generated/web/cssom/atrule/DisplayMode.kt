// Automatically generated - do not modify!

package web.cssom.atrule

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface DisplayMode

inline val DisplayMode.Companion.fullscreen: DisplayMode
    get() = unsafeCast("fullscreen")

inline val DisplayMode.Companion.standalone: DisplayMode
    get() = unsafeCast("standalone")

inline val DisplayMode.Companion.minimalUi: DisplayMode
    get() = unsafeCast("minimal-ui")

inline val DisplayMode.Companion.browser: DisplayMode
    get() = unsafeCast("browser")

inline val DisplayMode.Companion.windowControlsOverlay: DisplayMode
    get() = unsafeCast("window-controls-overlay")
