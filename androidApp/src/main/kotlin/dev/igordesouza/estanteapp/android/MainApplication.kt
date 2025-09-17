package dev.igordesouza.estanteapp.android

import android.app.Application
import android.content.Context
import dev.igordesouza.estanteapp.shared.AppInitializer
import org.koin.dsl.module

class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        AppInitializer.init(
            appModule = module {
                single<Context> { this@MainApplication }
            },
        )
    }
}
