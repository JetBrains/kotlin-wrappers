// Automatically generated - do not modify!

package tanstack.virtual.core

external interface VirtualizerGetVirtualIndexes {
    operator fun invoke(): js.array.ReadonlyArray<Int>

    fun updateDeps(
        newDeps: js.array.Tuple6<(range: Range) -> js.array.ReadonlyArray<Int>, Int, Int, Int?, Int?, Int>,
    )
}
