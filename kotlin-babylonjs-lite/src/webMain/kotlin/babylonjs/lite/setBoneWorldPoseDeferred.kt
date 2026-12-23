// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Override a glTF bone from an absolute Lite world-space position and rotation
 *  without re-baking. The loader's handedness reflection is applied internally.
 *  Use this for world-space pose drivers such as physics ragdolls: update every
 *  driven bone, then call {@link bakeSkeleton} once for the complete batch.
 *  @param skeleton - Skeleton containing the bone.
 *  @param bone - Bone to override.
 *  @param px - World-space X position.
 *  @param py - World-space Y position.
 *  @param pz - World-space Z position.
 *  @param rx - World-space quaternion X component.
 *  @param ry - World-space quaternion Y component.
 *  @param rz - World-space quaternion Z component.
 *  @param rw - World-space quaternion W component.
 *  @public */

external fun setBoneWorldPoseDeferred(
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
