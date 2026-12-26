// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A skinned model's skeleton — one per glTF skin, surfaced on
 *  `AssetContainer.skeletons` once {@link enableBoneControl} is called. Reach its
 *  bones via `skeleton.bones` / {@link getBoneByName}, and drive them via the
 *  `setBone*` functions. */

@JsPlainObject
external interface Skeleton {
    /** Bones in glTF joint order (matches the skin's `joints` array). */

    val bones: js.array.ReadonlyArray<Bone>
}
