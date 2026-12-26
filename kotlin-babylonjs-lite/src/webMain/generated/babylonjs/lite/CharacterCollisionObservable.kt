// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Minimal single-event observable used by {@link PhysicsCharacterController} for collision
 * callbacks. Kept local to the physics module (no dependency on gizmo/observable code) so the
 * character-controller graph stays self-contained and tree-shakeable.
 */

open external class CharacterCollisionObservable {
    /**
     * Subscribe to collision events.
     * @param cb - Callback invoked for each dynamic-body contact during a step.
     * @returns A disposer that removes the subscription when called.
     */

    fun add(cb: (event: CharacterCollisionEvent) -> Unit): () -> Unit

    /**
     * Notify all subscribers of a collision event.
     * @param event - The collision event payload.
     */

    fun notify(event: CharacterCollisionEvent)
}
