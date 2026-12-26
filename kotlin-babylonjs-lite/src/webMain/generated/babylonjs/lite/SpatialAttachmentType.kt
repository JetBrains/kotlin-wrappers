// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Which components of a target's world transform drive the spatial node. */

@JsUnion
sealed /* union */
external interface SpatialAttachmentType

inline val SpatialAttachmentType.Companion.position: SpatialAttachmentType
    get() = unsafeCast("position")

inline val SpatialAttachmentType.Companion.rotation: SpatialAttachmentType
    get() = unsafeCast("rotation")

inline val SpatialAttachmentType.Companion.positionAndRotation: SpatialAttachmentType
    get() = unsafeCast("positionAndRotation")

