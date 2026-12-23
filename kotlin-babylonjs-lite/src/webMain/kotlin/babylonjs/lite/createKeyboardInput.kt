// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Observe keys on a focusable element or a window, independently of camera controls.
 * Does not focus the target, prevent defaults, or install frame callbacks.
 * @param target - The element or window receiving keyboard input.
 * @returns Application-owned held-key state; release with disposeKeyboardInput.
 */

external fun createKeyboardInput(target: JsAny /* HTMLElement | Window */): KeyboardInput
