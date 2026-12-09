package js.resource

import kotlin.use as kotlinUse

class Resource<T>(
    val value: T,
    private val closeAction: () -> Unit,
) : AutoCloseable {
    override fun close() {
        closeAction()
    }

    inline fun <R> use(
        block: (T) -> R,
    ): R =
        kotlinUse { block(value) }
}
