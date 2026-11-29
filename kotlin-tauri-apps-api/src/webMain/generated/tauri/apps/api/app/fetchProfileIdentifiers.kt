// Automatically generated - do not modify!

@file:JsModule("@tauri-apps/api/app")

package tauri.apps.api.app

/**
 * Fetches the identifiers of the app's browsing data profiles, see the `profileIdentifier` webview option.
 *
 * #### Platform-specific:
 *
 * - **macOS / iOS**: Lists the identifiers of the app's [`WKWebsiteDataStore`](https://developer.apple.com/documentation/webkit/wkwebsitedatastore)s.
 *   Available on macOS >= 14 and iOS >= 17.
 * - **Windows**: Lists the WebView2 profiles stored in the app local data directory, which is the default data directory,
 *   and in the data directories of the webviews created since the app started.
 * - **Linux / Android**: Unsupported, always returns an empty list.
 *
 * @example
 * ```typescript
 * import { fetchProfileIdentifiers } from '@tauri-apps/api/app';
 * const ids = await fetchProfileIdentifiers();
 * ```
 *
 * @remarks Requires the `core:app:allow-fetch-profile-identifiers` permission
 * (not included in `core:app:default`).
 *
 * @since 2.13.0
 */
external fun fetchProfileIdentifiers(): js.promise.Promise<js.array.ReadonlyArray<ProfileIdentifier>>
