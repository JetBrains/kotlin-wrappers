// Automatically generated - do not modify!

package mui.material.transitions

import kotlinx.js.JsPlainObject
import react.Props
import web.html.HTMLElement

typealias EnterHandler = (node: HTMLElement, isAppearing: Boolean) -> Unit

typealias ExitHandler = (node: HTMLElement) -> Unit

/**
 * The object arm of [TransitionProps.timeout] — a per-phase duration in milliseconds.
 */
@JsPlainObject
external interface TransitionTimeout {
    val appear: Double?
    val enter: Double?
    val exit: Double?
}

/**
 * The object arm of [TransitionProps.easing] — a per-phase CSS transition timing function.
 */
@JsPlainObject
external interface TransitionEasing {
    val enter: String?
    val exit: String?
}

external interface TransitionProps : Props {
    /**
     * Perform the enter transition when it first mounts if `in` is also `true`.
     */
    var appear: Boolean?

    /**
     * Enable or disable enter transitions.
     */
    var enter: Boolean?

    /**
     * Enable or disable exit transitions.
     */
    var exit: Boolean?

    /**
     * If `true`, the component will transition in.
     */
    var `in`: Boolean?

    /**
     * By default the child is mounted immediately along with the transition component.
     * Set to `true` to defer mounting until the first `in = true`.
     */
    var mountOnEnter: Boolean?

    /**
     * By default the child stays mounted after it reaches the exited state.
     * Set to `true` to unmount it once it finishes exiting.
     */
    var unmountOnExit: Boolean?

    /**
     * The duration for the transition, in milliseconds.
     * You may specify a single timeout for all transitions, or individually with an object.
     */
    var timeout: Any? /* Number | TransitionTimeout */

    /**
     * The transition timing function.
     * You may specify a single easing or an object containing enter and exit values.
     */
    var easing: Any? /* String | TransitionEasing */

    /**
     * Add a custom transition end trigger.
     * Use it when you need custom logic to decide when the transition has ended.
     * Note: Timeouts are still used as a fallback if provided.
     */
    var addEndListener: ((node: HTMLElement, done: () -> Unit) -> Unit)?

    /**
     * If `true`, the transition ignores `theme.motion.reducedMotion` and keeps its normal timing.
     * @default false
     */
    var disablePrefersReducedMotion: Boolean?

    /**
     * Callback fired before the "entering" status is applied.
     */
    var onEnter: EnterHandler?

    /**
     * Callback fired after the "entering" status is applied.
     */
    var onEntering: EnterHandler?

    /**
     * Callback fired after the "entered" status is applied.
     */
    var onEntered: EnterHandler?

    /**
     * Callback fired before the "exiting" status is applied.
     */
    var onExit: ExitHandler?

    /**
     * Callback fired after the "exiting" status is applied.
     */
    var onExiting: ExitHandler?

    /**
     * Callback fired after the "exited" status is applied.
     */
    var onExited: ExitHandler?
}
