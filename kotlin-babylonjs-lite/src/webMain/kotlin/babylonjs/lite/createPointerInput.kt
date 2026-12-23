// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Observe primary mouse, pen, or touch input without capturing or canceling events.
 * Release outside the element and iframe ownership are handled by its own window.
 * @param element - The input surface; the application owns focus and touch-action.
 * @returns Application-owned state; release with disposePointerInput.
 */

external fun createPointerInput(element: web.html.HTMLElement): PointerInput
