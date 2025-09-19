package dev.igordesouza.estanteapp.uievent.di

import dev.igordesouza.estanteapp.uievent.SnackBarDispatcher
import dev.igordesouza.estanteapp.uievent.SnackBarDispatcherImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val uiEventModule = module {
    singleOf(::SnackBarDispatcherImpl) bind SnackBarDispatcher::class
}
