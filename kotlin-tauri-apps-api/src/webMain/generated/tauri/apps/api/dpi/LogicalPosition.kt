// Automatically generated - do not modify!

@file:JsModule("@tauri-apps/api/dpi")

package tauri.apps.api.dpi

/**
 * A position represented in logical pixels.
 * For an explanation of what logical pixels are, see description of {@linkcode LogicalSize}.
 *
 * @since 2.0.0
 */
external class LogicalPosition {
    constructor (x: Double, y: Double)
    constructor(`object`: LogicalPositionObjectTemp)
    constructor (`object`: LogicalPositionObject)

    val type: Any? /* type isn't declared */
    var x: Double
    var y: Double

    /**
     * Converts the logical position to a physical one.
     *
     * The result can have fractional pixels, see {@linkcode PhysicalPosition.round}.
     * @example
     * ```typescript
     * import { LogicalPosition } from '@tauri-apps/api/dpi';
     * import { getCurrentWindow } from '@tauri-apps/api/window';
     *
     * const appWindow = getCurrentWindow();
     * const factor = await appWindow.scaleFactor();
     * const position = new LogicalPosition(400, 500);
     * const physical = position.toPhysical(factor);
     * ```
     *
     * @since 2.0.0
     */
    fun toPhysical(scaleFactor: Double): PhysicalPosition

    /**
     * Rounds the coordinates to whole pixels, rounding halves away from zero
     * like Rust's `LogicalPosition::cast::<i32>()`.
     *
     * Returns a new {@linkcode LogicalPosition} and leaves this one unchanged.
     * @example
     * ```typescript
     * import { getCurrentWindow } from '@tauri-apps/api/window';
     *
     * const appWindow = getCurrentWindow();
     * const factor = await appWindow.scaleFactor();
     * const position = await appWindow.innerPosition(); // PhysicalPosition
     * const logical = position.toLogical(factor).round();
     * ```
     *
     * @since 2.13.0
     */
    fun round(): LogicalPosition

    fun toJSON(): LogicalPositionToJSONResult
}
