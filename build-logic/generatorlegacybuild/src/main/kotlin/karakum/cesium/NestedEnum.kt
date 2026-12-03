package karakum.cesium

internal class NestedEnum(
    override val source: Definition,
) : Member() {
    override val name: String =
        source.defaultName

    override val docName: String =
        ".$name"

    override val static: Boolean = true

    override fun toCode(): String =
        Enum(source)
            .toCode(
                top = false,
                link = DocLink(parent, this),
            )
}
