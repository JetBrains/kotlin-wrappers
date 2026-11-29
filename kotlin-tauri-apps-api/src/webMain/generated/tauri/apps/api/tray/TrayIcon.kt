// Automatically generated - do not modify!

@file:JsModule("@tauri-apps/api/tray")

package tauri.apps.api.tray

import tauri.apps.api.core.Resource
import tauri.apps.api.image.JsImage
import tauri.apps.api.menu.Menu
import tauri.apps.api.menu.NativeIcon
import tauri.apps.api.menu.Submenu

/**
 * Tray icon class and associated methods. This type constructor is private,
 * instead, you should use the static method {@linkcode TrayIcon.new}.
 *
 * #### Warning
 *
 * Unlike Rust, JavaScript does not have any way to run cleanup code
 * when an object is being removed by garbage collection, but this tray icon
 * will be cleaned up when the tauri app exists, however if you want to cleanup
 * and remove the tray early, you need to call {@linkcode TrayIcon.close}.
 *
 * @example
 * ```ts
 * import { TrayIcon } from '@tauri-apps/api/tray';
 * const tray = await TrayIcon.new({ tooltip: 'awesome tray tooltip' });
 * await tray.setTooltip('new tooltip');
 * ```
 */
external class TrayIcon : Resource {
    /** The id associated with this tray icon.   */
    var id: String

    /**
     *  Sets a new tray icon. If `null` is provided, it will remove the icon.
     *
     * Note that you may need the `image-ico` or `image-png` Cargo features to use this API.
     * To enable it, change your Cargo.toml file:
     * ```toml
     * [dependencies]
     * tauri = { version = "...", features = ["...", "image-png"] }
     * ```
     *
     * @example
     * ```typescript
     * import { Image } from '@tauri-apps/api/image';
     * await tray.setIcon(await Image.fromPath('icons/active.png'));
     * // remove the icon
     * await tray.setIcon(null);
     * ```
     */
    fun setIcon(icon: JsImage?): js.promise.Promise<js.void.Void>

    /**
     * Sets a new tray icon from a platform-native icon, or removes it if `null` is
     * provided.
     *
     * Note that this overrides any icon set with {@linkcode TrayIcon.setIcon}.
     *
     * #### Platform-specific:
     *
     * - **Linux:** Known variants map to freedesktop icon names, so the icon is
     * resolved by the desktop icon theme and follows its light and dark variants.
     * - **macOS:** Known variants map to AppKit image names.
     * - **Windows:** Known variants map to stock shell icons where an equivalent
     * exists, and an error is thrown otherwise.
     *
     * @example
     * ```typescript
     * import { NativeIcon } from '@tauri-apps/api/menu';
     * await tray.setNativeIcon(NativeIcon.StatusAvailable);
     * // remove the icon
     * await tray.setNativeIcon(null);
     * ```
     *
     * @since 2.13.0
     */
    fun setNativeIcon(icon: NativeIcon?): js.promise.Promise<js.void.Void>

    /**
     * Sets a new tray menu.
     *
     * #### Platform-specific:
     *
     * - **Linux**: once a menu is set it cannot be removed so `null` has no effect
     *
     * @example
     * ```typescript
     * import { Menu } from '@tauri-apps/api/menu';
     * await using menu = await Menu.new({ items: [{ id: 'quit', text: 'Quit' }] });
     * await tray.setMenu(menu);
     * ```
     */
    fun setMenu(menu: Menu?): js.promise.Promise<js.void.Void>

    /**
     * Sets a new tray menu.
     *
     * #### Platform-specific:
     *
     * - **Linux**: once a menu is set it cannot be removed so `null` has no effect
     *
     * @example
     * ```typescript
     * import { Menu } from '@tauri-apps/api/menu';
     * await using menu = await Menu.new({ items: [{ id: 'quit', text: 'Quit' }] });
     * await tray.setMenu(menu);
     * ```
     */
    fun setMenu(menu: Submenu?): js.promise.Promise<js.void.Void>

    /**
     * Sets the tooltip for this tray icon, shown when the cursor hovers it.
     *
     * #### Platform-specific:
     *
     * - **Linux:** Unsupported
     *
     * @example
     * ```typescript
     * await tray.setTooltip('3 unread messages');
     * ```
     */
    fun setTooltip(tooltip: String?): js.promise.Promise<js.void.Void>

    /**
     * Sets the title shown next to this tray icon.
     *
     * @example
     * ```typescript
     * await tray.setTitle('42');
     * ```
     *
     * #### Platform-specific:
     *
     * - **Linux:** The title will not be shown unless there is an icon
     * as well.  The title is useful for numerical and other frequently
     * updated information.  In general, it shouldn't be shown unless a
     * user requests it as it can take up a significant amount of space
     * on the user's panel.  This may not be shown in all visualizations.
     * - **Windows:** Unsupported
     */
    fun setTitle(title: String?): js.promise.Promise<js.void.Void>

    /**
     * Show or hide this tray icon.
     *
     * @example
     * ```typescript
     * await tray.setVisible(false);
     * ```
     */
    fun setVisible(visible: Boolean): js.promise.Promise<js.void.Void>

    /**
     * Sets the tray icon temp dir path. **Linux only**.
     *
     * On Linux, we need to write the icon to the disk and usually it will
     * be `$XDG_RUNTIME_DIR/tray-icon` or `$TEMP/tray-icon`.
     *
     * @example
     * ```typescript
     * import { appCacheDir } from '@tauri-apps/api/path';
     * await tray.setTempDirPath(await appCacheDir());
     * ```
     */
    fun setTempDirPath(path: String?): js.promise.Promise<js.void.Void>

    /**
     * Sets a new tray icon, or removes it, and draws it as a [template](https://developer.apple.com/documentation/appkit/nsimage/1520017-template?language=objc).
     *
     * A template image is drawn using only its alpha channel, so the system recolors it to match
     * the menu bar in light and dark mode. {@linkcode TrayIcon.setIcon} draws the icon as-is instead.
     *
     * Note that you may need the `image-ico` or `image-png` Cargo features to use this API.
     * To enable it, change your Cargo.toml file:
     * ```toml
     * [dependencies]
     * tauri = { version = "...", features = ["...", "image-png"] }
     * ```
     *
     * #### Platform-specific:
     *
     * - **Linux / Windows**: Same as {@linkcode TrayIcon.setIcon}, as only macOS has template images.
     *
     * @example
     * ```typescript
     * import { Image } from '@tauri-apps/api/image';
     * await tray.setIconTemplated(await Image.fromPath('icons/active.png'));
     * // remove the icon
     * await tray.setIconTemplated(null);
     * ```
     *
     * @since 2.13.0
     */
    fun setIconTemplated(icon: JsImage?): js.promise.Promise<js.void.Void>

    /**
     *  Disable or enable showing the tray menu on left click.
     *
     * #### Platform-specific:
     *
     * - **Linux**: Unsupported.
     *
     * Disable it to handle left clicks yourself through the
     * {@linkcode TrayIconOptions.action} handler while still showing the menu on
     * right click.
     *
     * @example
     * ```typescript
     * await tray.setShowMenuOnLeftClick(false);
     * ```
     *
     * @since 2.2.0
     */
    fun setShowMenuOnLeftClick(onLeft: Boolean): js.promise.Promise<js.void.Void>

    /**
     *  Disable or enable showing the tray menu on right click.
     *
     * #### Platform-specific:
     *
     * - **Linux**: Unsupported.
     *
     * @example
     * ```typescript
     * await tray.setShowMenuOnRightClick(false);
     * ```
     *
     * @since 2.13.0
     */
    fun setShowMenuOnRightClick(onRight: Boolean): js.promise.Promise<js.void.Void>

    /**
     * Show the tray menu at the current cursor position.
     *
     * Useful with {@linkcode TrayIconOptions.showMenuOnLeftClick} and
     * {@linkcode TrayIconOptions.showMenuOnRightClick} disabled, to control when
     * the menu shows up, for instance after updating its items.
     *
     * #### Platform-specific:
     *
     * - **Linux**: Unsupported.
     *
     * @example
     * ```typescript
     * await tray.showMenu();
     * ```
     *
     * @since 2.13.0
     */
    fun showMenu(): js.promise.Promise<js.void.Void>

    companion object {
        /**
         * Gets a tray icon using the provided id.
         *
         * Use it to get a handle from the frontend to a tray icon that was created on
         * the Rust side with an explicit id.
         *
         * @example
         * ```typescript
         * import { TrayIcon } from '@tauri-apps/api/tray';
         * const tray = await TrayIcon.getById('main-tray');
         * await tray?.setTooltip('still here');
         * ```
         *
         * @returns The tray icon, or `null` if no tray icon with that id exists.
         */
        fun getById(id: String): js.promise.Promise<TrayIcon?>

        /**
         * Removes a tray icon using the provided id from tauri's internal state.
         *
         * Note that this may cause the tray icon to disappear
         * if it wasn't cloned somewhere else or referenced by JS.
         *
         * @example
         * ```typescript
         * import { TrayIcon } from '@tauri-apps/api/tray';
         * await TrayIcon.removeById('main-tray');
         * ```
         */
        fun removeById(id: String): js.promise.Promise<js.void.Void>

        /**
         * Creates a new {@linkcode TrayIcon}
         *
         * #### Platform-specific:
         *
         * - **Linux:** Sometimes the icon won't be visible unless a menu is set.
         * Setting an empty {@linkcode Menu} is enough.
         *
         * @example
         * ```typescript
         * import { TrayIcon } from '@tauri-apps/api/tray';
         * import { Menu } from '@tauri-apps/api/menu';
         * import { defaultWindowIcon } from '@tauri-apps/api/app';
         *
         * await using menu = await Menu.new({
         *   items: [{ id: 'quit', text: 'Quit', action: () => console.log('quit') }]
         * });
         *
         * const tray = await TrayIcon.new({
         *   id: 'main-tray',
         *   icon: (await defaultWindowIcon()) ?? undefined,
         *   menu,
         *   tooltip: 'My app',
         *   action: (event) => {
         *     if (event.type === 'Click') {
         *       console.log('tray clicked with', event.button);
         *     }
         *   }
         * });
         * ```
         */
        fun new(options: TrayIconOptions = definedExternally): js.promise.Promise<TrayIcon>
    }
}
