// Automatically generated - do not modify!

@file:JsModule("@cesium/engine")

package cesium.engine

/**
 * Default settings for accessing the iTwin platform.
 * @see <a href="https://cesium.com/docs/cesiumjs-ref-doc/ITwinPlatform.html">Online Documentation</a>
 */
external object ITwinPlatform {
    /**
     * Status states for a mesh-export export.
     * Valid values are: `NotStarted`, `InProgress`, `Complete`, `Invalid`
     * @see <a href="https://cesium.com/docs/cesiumjs-ref-doc/ITwinPlatform.html#.ExportStatus">Online Documentation</a>
     */
    /* enum */
    class ExportStatus
    private constructor()

    /**
     * Types of mesh-export exports. CesiumJS only supports loading `3DTILES` type exports.
     * Valid values are: `IMODEL`, `CESIUM`, `3DTILES`
     * @see <a href="https://cesium.com/docs/cesiumjs-ref-doc/ITwinPlatform.html#.ExportType">Online Documentation</a>
     */
    /* enum */
    class ExportType
    private constructor()

    /**
     * Types of Reality data. This is a partial list of types we know we can support
     * @see <a href="https://cesium.com/docs/cesiumjs-ref-doc/ITwinPlatform.html#.RealityDataType">Online Documentation</a>
     */
    /* enum */
    class RealityDataType
    private constructor()

    /**
     * Gets or sets the default iTwin access token. This token should have the `itwin-platform` scope.
     *
     * This value will be ignored if [ITwinPlatform.defaultShareKey] is defined.
     * @see <a href="https://cesium.com/docs/cesiumjs-ref-doc/ITwinPlatform.html#.defaultAccessToken">Online Documentation</a>
     */
    var defaultAccessToken: String?

    /**
     * Gets or sets the default iTwin share key. If this value is provided it will override [ITwinPlatform.defaultAccessToken] in all requests.
     *
     * Share keys can be generated using the iTwin Shares api
     * https://developer.bentley.com/apis/access-control-v2/operations/create-itwin-share/
     * @see <a href="https://cesium.com/docs/cesiumjs-ref-doc/ITwinPlatform.html#.defaultShareKey">Online Documentation</a>
     */
    var defaultShareKey: String?

    /**
     * Gets or sets the default iTwin API endpoint.
     * @see <a href="https://cesium.com/docs/cesiumjs-ref-doc/ITwinPlatform.html#.apiEndpoint">Online Documentation</a>
     */
    var apiEndpoint: Resource
}
