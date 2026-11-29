// Automatically generated - do not modify!

@file:JsModule("@tauri-apps/api/app")

package tauri.apps.api.app

/**
 * Removes the browsing data profile with the given identifier, see the `profileIdentifier` webview option.
 *
 * Every webview using this profile must be closed before calling this function.
 *
 * #### Platform-specific:
 *
 * - **macOS / iOS**: Removes the app's [`WKWebsiteDataStore`](https://developer.apple.com/documentation/webkit/wkwebsitedatastore) with this identifier.
 *   Available on macOS >= 14 and iOS >= 17.
 * - **Windows**: Removes the WebView2 profile from the same data directories {@linkcode fetchProfileIdentifiers} looks in.
 *   Rejects if a webview still uses the profile. Closing a webview is asynchronous and WebView2 releases
 *   the profile files shortly after, so the removal can fail right after closing the last webview using it,
 *   in which case the profile is left untouched and the removal can be retried later.
 * - **Linux / Android**: Unsupported, does nothing.
 *
 * @example
 * ```typescript
 * import { fetchProfileIdentifiers, removeProfile } from '@tauri-apps/api/app';
 * for (const id of (await fetchProfileIdentifiers())) {
 *   await removeProfile(id);
 * }
 * ```
 *
 * @remarks Requires the `core:app:allow-remove-profile` permission (not included
 * in `core:app:default`).
 *
 * @since 2.13.0
 */
external fun removeProfile(profileIdentifier: ProfileIdentifier): js.promise.Promise<js.void.Void>
