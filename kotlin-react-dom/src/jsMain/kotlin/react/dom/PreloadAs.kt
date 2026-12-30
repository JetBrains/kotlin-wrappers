package react.dom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface PreloadAs

inline val PreloadAs.Companion.audio: PreloadAs
    get() = unsafeCast("audio")

inline val PreloadAs.Companion.document: PreloadAs
    get() = unsafeCast("document")

inline val PreloadAs.Companion.embed: PreloadAs
    get() = unsafeCast("embed")

inline val PreloadAs.Companion.fetch: PreloadAs
    get() = unsafeCast("fetch")

inline val PreloadAs.Companion.font: PreloadAs
    get() = unsafeCast("font")

inline val PreloadAs.Companion.image: PreloadAs
    get() = unsafeCast("image")

inline val PreloadAs.Companion.`object`: PreloadAs
    get() = unsafeCast("object")

inline val PreloadAs.Companion.track: PreloadAs
    get() = unsafeCast("track")

inline val PreloadAs.Companion.script: PreloadAs
    get() = unsafeCast("script")

inline val PreloadAs.Companion.style: PreloadAs
    get() = unsafeCast("style")

inline val PreloadAs.Companion.video: PreloadAs
    get() = unsafeCast("video")

inline val PreloadAs.Companion.worker: PreloadAs
    get() = unsafeCast("worker")
