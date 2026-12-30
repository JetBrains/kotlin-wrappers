// Automatically generated - do not modify!

package web.gamepad

import js.promise.await

/**
 * The **`playEffect()`** method of the GamepadHapticActuator interface causes the hardware to play a specific vibration effect.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GamepadHapticActuator/playEffect)
 */
suspend inline fun GamepadHapticActuator.playEffect(
    type: GamepadHapticEffectType,
): GamepadHapticsResult {
    return playEffectAsync(
        type = type,
    ).await()
}

/**
 * The **`playEffect()`** method of the GamepadHapticActuator interface causes the hardware to play a specific vibration effect.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GamepadHapticActuator/playEffect)
 */
suspend inline fun GamepadHapticActuator.playEffect(
    type: GamepadHapticEffectType,
    params: GamepadEffectParameters,
): GamepadHapticsResult {
    return playEffectAsync(
        type = type,
        params = params,
    ).await()
}

/**
 * The **`reset()`** method of the GamepadHapticActuator interface stops the hardware from playing an active vibration effect.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GamepadHapticActuator/reset)
 */
suspend inline fun GamepadHapticActuator.reset(): GamepadHapticsResult {
    return resetAsync().await()
}
