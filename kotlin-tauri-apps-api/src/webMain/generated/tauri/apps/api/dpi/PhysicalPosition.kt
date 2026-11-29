// Automatically generated - do not modify!

@file:JsModule("@tauri-apps/api/dpi")

package tauri.apps.api.dpi

/**
 * A position represented in physical pixels.
 *
 * For an explanation of what physical pixels are, see description of {@linkcode PhysicalSize}.
 *
 * @since 2.0.0
 */
external class PhysicalPosition {
    constructor (x: Double, y: Double)
    constructor(`object`: PhysicalPositionObjectTemp)
    constructor (`object`: PhysicalPositionObject)

    val type: Any? /* type isn't declared */
    var x: Double
    var y: Double

    /**
     * Converts the physical position to a logical one.
     * @example
     * ```typescript
     * import { PhysicalPosition } from '@tauri-apps/api/dpi';
     * import { getCurrentWindow } from '@tauri-apps/api/window';
     *
     * const appWindow = getCurrentWindow();
     * const factor = await appWindow.scaleFactor();
     * const position = new PhysicalPosition(400, 500);
     * const logical = position.toLogical(factor);
     * ```
     *
     * @since 2.0.0
     */
    fun toLogical(scaleFactor: Double): LogicalPosition

    /**
     * Rounds the coordinates to whole pixels, rounding halves away from zero
     * like Rust's `PhysicalPosition::cast::<i32>()`.
     *
     * Returns a new {@linkcode PhysicalPosition} and leaves this one unchanged.
     *
     * APIs that take a physical position, such as `Window.setPosition`, only accept whole pixels.
     * @example
     * ```typescript
     * import { LogicalPosition } from '@tauri-apps/api/dpi';
     * import { getCurrentWindow } from '@tauri-apps/api/window';
     *
     * const appWindow = getCurrentWindow();
     * const factor = await appWindow.scaleFactor();
     * const physical = new LogicalPosition(-101, 84.17).toPhysical(factor).round();
     * await appWindow.setPosition(physical);
     * ```
     *
     * @since 2.13.0
     */
    fun round(): PhysicalPosition

    fun toJSON(): PhysicalPositionToJSONResult
}
