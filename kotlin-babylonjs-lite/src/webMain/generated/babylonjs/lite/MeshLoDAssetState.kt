// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface MeshLoDAssetState

inline val MeshLoDAssetState.Companion.loading: MeshLoDAssetState
    get() = unsafeCast("loading")

inline val MeshLoDAssetState.Companion.ready: MeshLoDAssetState
    get() = unsafeCast("ready")

inline val MeshLoDAssetState.Companion.recovering: MeshLoDAssetState
    get() = unsafeCast("recovering")

inline val MeshLoDAssetState.Companion.failed: MeshLoDAssetState
    get() = unsafeCast("failed")

inline val MeshLoDAssetState.Companion.disposed: MeshLoDAssetState
    get() = unsafeCast("disposed")

