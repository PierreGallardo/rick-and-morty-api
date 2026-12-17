package org.mathieu.cleanrmapi.di

import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import org.mathieu.cleanrmapi.managers.VibrationManager

/** Koin module providing the hardware managers of the app. */
val managerModule = module {
    single { VibrationManager(androidContext()) }
}
