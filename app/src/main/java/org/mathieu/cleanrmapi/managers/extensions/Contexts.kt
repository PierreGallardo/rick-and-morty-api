package org.mathieu.cleanrmapi.managers.extensions

import android.content.Context
import android.os.Vibrator

/**
 * Default vibrator of the device (Android SDK 28 and higher).
 *
 * @receiver Any context, the application context is enough.
 */
val Context.defaultVibrator: Vibrator
    get() = getSystemService(Vibrator::class.java)
