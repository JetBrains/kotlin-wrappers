package react

sealed external interface ContextType<T> :
    Provider<T> {
    val Provider: Provider<T>
}
