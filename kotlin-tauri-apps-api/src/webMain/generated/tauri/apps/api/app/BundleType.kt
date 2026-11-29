// Automatically generated - do not modify!

@file:JsModule("@tauri-apps/api/app")

package tauri.apps.api.app

/**
 * Bundle type of the current application.
 *
 * @see {@linkcode getBundleType}
 *
 * @since 2.7.0
 */
/* enum */
external class BundleType
private constructor() {
    companion object {
        /** Windows NSIS */
        val Nsis: BundleType

        /** Windows MSI */
        val Msi: BundleType

        /** Linux Debian package */
        val Deb: BundleType

        /** Linux RPM */
        val Rpm: BundleType

        /** Linux AppImage */
        val AppImage: BundleType

        /** Linux Pacman package */
        val Pacman: BundleType

        /** macOS app bundle */
        val App: BundleType
    }
}
