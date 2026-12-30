package react

internal fun createElementOrNull(
    block: context(ChildrenBuilder) () -> Unit,
): ReactElement<*>? {
    val children = ChildrenBuilder()
        .apply(block)
        .build()
        ?: return null

    return Fragment.create {
        this.children = children
    }
}
