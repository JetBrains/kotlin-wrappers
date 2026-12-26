// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** CSM static-cache refit gate.
 *
 *  Pure per-frame decision logic for the CSM static shadow cache: which casters are
 *  static vs dynamic, when a caster is promoted or demoted between those sets, and
 *  whether this frame must refit the cascades (recompute cascade matrices and re-render
 *  the static cache) or only redraw the dynamic overlay.
 *
 *  Deliberately free of GPU and engine types so consumers can unit-test the gate with
 *  plain objects. The GPU orchestration (task membership moves, texture copies, camera
 *  updates) lives in `csm-shadow-cache.ts`, which drives this gate through the
 *  promote/demote callbacks.
 *
 *  Correctness invariant owned by the caller, per cascade: a cascade's matrix, its receiver UBO slot and its
 *  shadow-camera version may change ONLY in a frame where that cascade's static layer is re-rendered and its
 *  dynamic overlay redrawn over it. The dynamic overlay is depth-tested against the cached static depth, so both
 *  halves must be rendered with the same camera or the shadows tear.
 *
 *  Which frames re-render a cascade: every cascade on a frame where `update()` returns `refit: true` (one per frame
 *  over the next frames when the refit is spread, `CsmStaticRefitScheduler`), and, with the opt-in camera-coverage
 *  refit (`cascadeCoveragePadding`, see `csm-shadow-cache.ts`), the cascades whose map stopped covering the camera,
 *  on frames where `update()` returned `refit: false`.
 * /
/ ** Minimal caster shape the gate reads. Matches the fields `casterVersionSum` uses. */

@JsPlainObject
external interface CsmRefitCaster {
    val worldMatrixVersion: Double
    val thinInstances: CsmRefitCaster_12?
}
