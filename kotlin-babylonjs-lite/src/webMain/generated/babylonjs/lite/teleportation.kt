// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Controller teleportation as an opt-in {@link XrFeatureSpec} (Babylon.js
 * `TELEPORTATION`). Pass it to `enterXr({ features: [teleportation({ floorMeshes })] })`:
 * push a thumbstick forward to aim a parabolic arc + floor reticle, lean sideways to pick
 * a heading, release to teleport there facing that way; push sideways (centred) to
 * snap-turn. The session drives + disposes it and adopts the offset reference space each
 * frame — no manual wiring.
 *
 * Requires input tracking (do not pass `input: false` to {@link enterXr}); it needs no
 * native WebXR session feature.
 *
 * @param options - Floor selection + appearance (see {@link XrTeleportationOptions}).
 */

external fun teleportation(options: XrTeleportationOptions? = definedExternally): XrFeatureSpec
