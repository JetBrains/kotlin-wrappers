// Automatically generated - do not modify!

package tauri.apps.api.tray

import tauri.apps.api.image.JsImage
import tauri.apps.api.menu.NativeIcon

/** {@link TrayIcon.new|`TrayIcon`} creation options */
external interface TrayIconOptions {
    /** The tray icon id. If undefined, a random one will be assigned */
    var id: String?

    /** The tray icon menu */
    var menu: (Any /* Menu | Submenu */)?

    /**
     * The tray icon which could be icon bytes or path to the icon file.
     *
     * Note that you may need the `image-ico` or `image-png` Cargo features to use this API.
     * To enable it, change your Cargo.toml file:
     * ```toml
     * [dependencies]
     * tauri = { version = "...", features = ["...", "image-png"] }
     * ```
     */
    var icon: JsImage?

    /**
     * The tray icon from a platform-native icon, ignored when
     * {@linkcode TrayIconOptions.icon} is set.
     *
     * See {@linkcode TrayIcon.setNativeIcon} for the platform-specific behavior.
     *
     * @since 2.13.0
     */
    var nativeIcon: NativeIcon?

    /** The tray icon tooltip */
    var tooltip: String?

    /**
     * The tray title
     *
     * #### Platform-specific
     *
     * - **Linux:** The title will not be shown unless there is an icon
     * as well.  The title is useful for numerical and other frequently
     * updated information.  In general, it shouldn't be shown unless a
     * user requests it as it can take up a significant amount of space
     * on the user's panel.  This may not be shown in all visualizations.
     * - **Windows:** Unsupported.
     */
    var title: String?

    /**
     * The tray icon temp dir path. **Linux only**.
     *
     * On Linux, we need to write the icon to the disk and usually it will
     * be `$XDG_RUNTIME_DIR/tray-icon` or `$TEMP/tray-icon`.
     */
    var tempDirPath: String?

    /**
     * A stable key for this tray icon's saved position in the menu bar. **macOS only**.
     *
     * macOS restores where the user <kbd>Cmd</kbd>+dragged a tray icon on the next launch
     * either way, keyed by the order in which the app created its tray icons (`Item-0`,
     * `Item-1`, and so on) when no name is given. Set one when that numbering isn't stable
     * from launch to launch, as in an app that creates several tray icons or creates one
     * conditionally, so that two icons don't come back holding each other's positions.
     *
     * Use one fixed string per tray icon, typically a reverse-DNS identifier such as
     * `"com.example.app.tray"`. The position is saved under that name, so changing it
     * abandons the position saved under the old one.
     *
     * @since 2.13.0
     */
    var autosaveName: String?

    /**
     * Draw the icon as a [template](https://developer.apple.com/documentation/appkit/nsimage/1520017-template?language=objc). **macOS only**.
     *
     * A template image is drawn using only its alpha channel, so the system recolors it to match
     * the menu bar in light and dark mode.
     *
     * @since 2.13.0
     */
    var iconIsTemplate: Boolean?

    /**
     * Whether to show the tray menu on left click or not, default is `true`.
     *
     * #### Platform-specific:
     *
     * - **Linux**: Unsupported.
     *
     * @since 2.2.0
     */
    var showMenuOnLeftClick: Boolean?

    /**
     * Whether to show the tray menu on right click or not, default is `true`.
     *
     * #### Platform-specific:
     *
     * - **Linux**: Unsupported.
     *
     * @since 2.13.0
     */
    var showMenuOnRightClick: Boolean?

    /** A handler for an event on the tray icon. */
    var action: ((event: TrayIconEvent) -> Unit)?
}
