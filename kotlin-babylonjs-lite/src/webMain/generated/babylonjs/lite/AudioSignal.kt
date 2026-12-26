// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Lightweight event signal — Babylon Lite's tree-shakable replacement for the
 * core `Observable`. Pure state + standalone-ish callback set. No module-level
 * side effects: the callback set is created lazily on first `add`.
 *
 * Behavioural parity with the subset of `Observable` the audio engine uses:
 * `add`, `addOnce`, `removeCallback`, `notifyObservers`, `clear`, `hasObservers`.
 * /
/ ** Public read surface of a signal — consumers can only subscribe. */

external interface AudioSignal<T : JsAny?> {
    /** Subscribe. Returns an unsubscribe function. */

    fun add(callback: (value: T) -> Unit): () -> Unit

    /** Subscribe for a single notification. Returns an unsubscribe function. */

    fun addOnce(callback: (value: T) -> Unit): () -> Unit
}
