package org.mathieu.cleanrmapi.managers

import android.content.Context
import android.os.VibrationEffect
import org.mathieu.cleanrmapi.managers.extensions.defaultVibrator

/**
 * Makes the device vibrate, so the screens never touch the vibrator.
 *
 * @param context The application context, used to get the vibrator.
 */
class VibrationManager(context: Context) {

    private val vibrator = context.defaultVibrator

    /** Vibrates the device for 50 milliseconds. */
    fun vibrate() {
        vibrator.vibrate(VibrationEffect.createOneShot(50, VibrationEffect.DEFAULT_AMPLITUDE))
    }
}
