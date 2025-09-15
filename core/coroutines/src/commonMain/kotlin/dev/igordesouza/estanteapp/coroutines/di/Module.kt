package dev.igordesouza.estanteapp.coroutines.di

import dev.igordesouza.estanteapp.coroutines.AppCoroutineScope
import dev.igordesouza.estanteapp.coroutines.CoroutineDebouncer
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val coroutinesModule = module {
    singleOf(::AppCoroutineScope)
    singleOf(::CoroutineDebouncer)
}
