package dev.igordesouza.estanteapp.shared

import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.module

object AppInitializer {

    fun init() {
        init(appModule = module { })
    }

    fun init(appModule: Module) {
        startKoin {
            modules(
                appModule,
//                deepLinkModule,
//                preferencesModule,
//                purchaseModule,
//                dataTransferModule,
//                homeModule,
//                navigationModule,
//                settingsModule,
//                fileModule,
//                databaseModule,
//                platformModule,
//                coroutinesModule,
//                uiEventModule,
            )
        }
    }
}
