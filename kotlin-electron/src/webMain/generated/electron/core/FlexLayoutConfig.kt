// Automatically generated - do not modify!

package electron.core

@kotlinx.js.JsPlainObject
external interface FlexLayoutConfig {
// Docs: https://electronjs.org/docs/api/structures/flex-layout-config
    /**
     * Whether adjacent view margins should be collapsed. Defaults to `false`.
     */
    var collapseMargins: Boolean?

    /**
     * Cross-axis alignment type. Defaults to `stretch`. One of the following:
     */
    var crossAxisAlignment: (FlexLayoutConfigCrossAxisAlignment)?

    /**
     * Order in which the host's child views receive their flex allocation. Setting to
     * reverse is useful when, for example, you want views to drop out left-to-right
     * when there's insufficient space to display them all instead of right-to-left.
     * Defaults to `normal`. One of the following:
     */
    var flexAllocationOrder: (FlexLayoutConfigFlexAllocationOrder)?

    /**
     * Whether host `interiorMargin` overrides default child margins at the leading and
     * trailing edge of the host view. Defaults to `false`.
     */
    var ignoreDefaultMainAxisMargins: Boolean

    /**
     * Whether to include host insets in the layout. Use when e.g. the host has an
     * empty border and you want to treat that empty space as part of the interior
     * margin of the host view. Most useful in conjunction with `collapseMargins` so
     * child margins can overlap with the host's insets. Defaults to `false`.
     */
    var includeHostInsetsInLayout: Boolean?

    /**
     * Spacing between child views and host view border. Defaults to `0` margin.
     */
    var interiorMargin: InteriorMargin?

    /**
     * The alignment of children in the main axis. Defaults to `start`. One of the
     * following:
     */
    var mainAxisAlignment: (FlexLayoutConfigMainAxisAlignment)?

    /**
     * The minimum cross axis size for the layout. Defaults to `0`.
     */
    var minimumCrossAxisSize: Double?

    /**
     * How the layout is oriented. Defaults to `horizontal`. One of the following:
     */
    var orientation: (FlexLayoutConfigOrientation)?
}
