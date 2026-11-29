// Automatically generated - do not modify!

@file:JsModule("@tauri-apps/api/dpi")

package tauri.apps.api.dpi

/**
 * A size represented in logical pixels.
 * Logical pixels are scaled according to the window's DPI scale.
 * Most browser APIs (i.e. `MouseEvent`'s `clientX`) will return logical pixels.
 *
 * For logical-pixel-based position, see {@linkcode LogicalPosition}.
 *
 * @since 2.0.0
 */
external class LogicalSize {
    constructor (width: Double, height: Double)
    constructor(`object`: LogicalSizeObjectTemp)
    constructor (`object`: LogicalSizeObject)

    val type: Any? /* type isn't declared */
    var width: Double
    var height: Double

    /**
     * Converts the logical size to a physical one.
     *
     * The result can have fractional pixels, see {@linkcode PhysicalSize.round}.
     * @example
     * ```typescript
     * import { LogicalSize } from '@tauri-apps/api/dpi';
     * import { getCurrentWindow } from '@tauri-apps/api/window';
     *
     * const appWindow = getCurrentWindow();
     * const factor = await appWindow.scaleFactor();
     * const size = new LogicalSize(400, 500);
     * const physical = size.toPhysical(factor);
     * ```
     *
     * @since 2.0.0
     */
    fun toPhysical(scaleFactor: Double): PhysicalSize

    /**
     * Rounds the width and height to whole pixels, rounding halves away from zero
     * like Rust's `LogicalSize::cast::<u32>()`.
     *
     * Returns a new {@linkcode LogicalSize} and leaves this one unchanged.
     * @example
     * ```typescript
     * import { getCurrentWindow } from '@tauri-apps/api/window';
     *
     * const appWindow = getCurrentWindow();
     * const factor = await appWindow.scaleFactor();
     * const size = await appWindow.innerSize(); // PhysicalSize
     * const logical = size.toLogical(factor).round();
     * ```
     *
     * @since 2.13.0
     */
    fun round(): LogicalSize

    fun toJSON(): LogicalSizeToJSONResult
}
