package org.mathieu.cleanrmapi.managers.extensions
import android.content.Context
import android.os.Build
import android.os.Vibrator
import android.os.VibratorManager

/**
 * default vibrator of the device from Android SDK 28 and higher
 * @receiver Any context; the application context is enough.
 */
val Context.defaultVibrator: Vibrator
    get() = getSystemService(Vibrator::class.java)