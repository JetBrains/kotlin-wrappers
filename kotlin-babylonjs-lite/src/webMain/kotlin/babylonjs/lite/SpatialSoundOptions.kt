// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Spatial (3D) options for a sound or bus. All fields optional; defaults match Babylon.js. */

@JsPlainObject
external interface SpatialSoundOptions {
    /** World position of the source. Defaults to `(0, 0, 0)`. */

    var position: Vec3?

    /** Facing direction of the source. Defaults to `(1, 0, 0)`. */

    var orientation: Vec3?

    /** Source rotation as a quaternion. When set, drives {@link orientation}. */

    var rotationQuaternion: Quat?

    /** Pan between left/right channels. Defaults to `true`. */

    var panningEnabled: Boolean?

    /** Panning algorithm. Defaults to `"equalpower"`. */

    var panningModel: (web.audio.PanningModelType)?

    /** Distance attenuation model. Defaults to `"linear"`. */

    var distanceModel: (web.audio.DistanceModelType)?

    /** Reference distance for attenuation. Defaults to `1`. */

    var minDistance: Double?

    /** Max distance (linear model). Defaults to `10000`. */

    var maxDistance: Double?

    /** Attenuation roll-off factor. Defaults to `1`. */

    var rolloffFactor: Double?

    /** Cone inner angle, in radians. Defaults to `2π`. */

    var coneInnerAngle: Double?

    /** Cone outer angle, in radians. Defaults to `2π`. */

    var coneOuterAngle: Double?

    /** Volume outside the cone outer angle. Defaults to `0`. */

    var coneOuterVolume: Double?

    /** Follow a world transform's position and/or rotation. */

    var attachedTo: SpatialTarget?

    /** Which transform components to follow. Defaults to `"positionAndRotation"`. */

    var attachmentType: SpatialAttachmentType?
}
