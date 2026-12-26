// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Override a bone's local translation + rotation together **without** re-baking.
 *  For per-frame drivers that pose many bones each frame (e.g. WebXR hand tracking):
 *  call this for every bone, then {@link bakeSkeleton} once to recompute + upload the
 *  skin a single time, instead of paying a full bake per {@link setBonePosition} /
 *  {@link setBoneRotationQuaternion} call. Like those setters, each masked component is
 *  overwritten every frame by a clip that animates the same bone. */

external fun setBonePoseDeferred(
    skeleton: Skeleton,
    bone: Bone,
    px: Double,
    py: Double,
    pz: Double,
    rx: Double,
    ry: Double,
    rz: Double,
    rw: Double,
)
