package dev.igordesouza.estanteapp.shared

import androidx.compose.runtime.Composable


@Composable
fun App() {
//    val navController = rememberNavController()
//    val appNavigator = koinInject<AppNavigator>()
//    val appGraph = koinInject<AppGraph>()
//    val snackBarDispatcher = koinInject<SnackBarDispatcher>()
//    val isDarkTheme = rememberAppDarkMode()
//    val snackBarHostState = remember { SnackbarHostState() }
//
//    LaunchedEffect(Unit) {
//        appNavigator.destination.collect { route ->
//            when (route) {
//                AppRoute.PopBackStack -> navController.popBackStack()
//                else -> navController.navigate(route) {
//                    launchSingleTop = true
//                }
//            }
//        }
//    }
//
//    LaunchedEffect(Unit) {
//        snackBarDispatcher.messages.collect { snackBar ->
//            snackBarHostState.showSnackbar(
//                message = snackBar.message,
//            )
//        }
//    }
//
//    DLLTheme(
//        isDarkTheme = isDarkTheme,
//    ) {
//        Scaffold(
//            snackbarHost = {
//                SnackbarHost(snackBarHostState)
//            },
//        ) {
//            NavHost(
//                modifier = Modifier.fillMaxSize().imePadding(),
//                navController = navController,
//                startDestination = HomeRoute.Home,
//                enterTransition = { scaleInEnterTransition() },
//                popEnterTransition = { scaleInPopEnterTransition() },
//                exitTransition = { scaleOutExitTransition() },
//                popExitTransition = { scaleOutPopExitTransition() },
//            ) {
//                appGraph.appGraphBuilder(this)
//            }
//        }
//    }
}

//@Composable
//private fun rememberAppDarkMode(
//    preferencesDataSource: PreferencesDataSource = koinInject(),
//): Boolean {
//    val isSystemDarkTheme = isSystemInDarkTheme()
//
//    val preferences by remember(preferencesDataSource) {
//        preferencesDataSource.preferencesStream
//    }.collectAsStateWithLifecycle(preferencesDataSource.preferences)
//
//    return when (preferences.appTheme) {
//        AppTheme.LIGHT -> false
//        AppTheme.DARK -> true
//        AppTheme.AUTO -> isSystemDarkTheme
//    }
//}
