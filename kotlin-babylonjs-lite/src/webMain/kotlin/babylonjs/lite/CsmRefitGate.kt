// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Per-frame refit/partition gate for the CSM static shadow cache. */

external interface CsmRefitGate<M : CsmRefitCaster> {
    /** Adopt a (possibly re-supplied) caster array. Identity-checked, so calling every frame
     *  is O(1) while the array is unchanged. New casters start dynamic; departed casters are
     *  forgotten; any membership change forces a refit on the next `update()` (a removed static
     *  caster's shadow would otherwise linger in the cache). Reordering or re-supplying the same
     *  members does not invalidate the cache. */

    fun syncCasters(casters: js.array.ReadonlyArray<M>)

    /** Force a known caster into the dynamic set (bookkeeping only; the caller owns task
     *  membership). The engine's static cache no longer calls it (a re-capped caster, or one
     *  requeued for a material change, keeps its class); it is kept for external users of the gate. */

    fun markDynamic(caster: M)

    /** Current classification, for callers that build task membership from a carried gate. */

    fun isDynamic(caster: M): Boolean

    /** One walk over the synced casters: computes the static/dynamic version sums, promotes
     *  churning static casters (via `onPromote`, immediately), counts quiet frames, and decides
     *  refit/overlay. Pending demotions are applied (via `onDemote`) only inside a refit; they
     *  ride refits caused by something else, except that in a world with no other refit cause
     *  they may trigger one themselves once overdue by the quiet threshold (see `update`).
     *  No allocation while nothing changes. */

    fun update(
        lightDirX: Double,
        lightDirY: Double,
        lightDirZ: Double,
        nowMs: Double,
        cameraChanged: Boolean,
        force: Boolean,
        onPromote: (caster: M) -> Unit,
        onDemote: (caster: M) -> Unit,
    ): CsmRefitDecision
}
