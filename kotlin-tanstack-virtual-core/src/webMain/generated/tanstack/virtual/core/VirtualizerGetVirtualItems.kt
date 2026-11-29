// Automatically generated - do not modify!

package tanstack.virtual.core

external interface VirtualizerGetVirtualItems {
    operator fun invoke(): js.array.ReadonlyArray<VirtualItem>

    fun updateDeps(
        newDeps: js.array.Tuple3<js.array.ReadonlyArray<Int>, js.array.ReadonlyArray<VirtualItem>, Int>,
    )
}
