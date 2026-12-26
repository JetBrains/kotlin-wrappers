// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface RebuildMaterialOptions {
    /** Rebuild views created from the same source material. Defaults to true. */

    var rebuildViews: Boolean?

    /** Rebuild the frame graph after material renderables are refreshed. Defaults to false so callers can batch updates. */

    var rebuildFrameGraph: Boolean?
}
