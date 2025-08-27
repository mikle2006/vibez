package com.michael.navigation



import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.michael.data.UserDatabase
import com.michael.vibez.repository.UserRepository
import com.michael.vibez.ui.Screens.about.AboutScreen
import com.michael.vibez.ui.Screens.auth.LoginScreen
import com.michael.vibez.ui.Screens.home.HomeScreen
import com.michael.vibez.ui.Screens.home.TicketsScreen
import com.michael.vibez.ui.Screens.profile.ProfileScreen
import com.michael.vibez.ui.Screens.settings.SettingScreen
import com.michael.vibez.ui.Screens.splash.SplashScreen
import com.michael.vibez.ui.Screens.auth.RegisterScreen
import com.michael.viewmodel.AuthViewModel


@SuppressLint("ComposableDestinationInComposeScope")
@RequiresApi(Build.VERSION_CODES.Q)
@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUT_SPLASH,
    
) {
    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUT_HOME) {
            HomeScreen(navController)
        }
        composable(ROUT_ABOUT) {
            AboutScreen(navController)
        }

        composable(ROUT_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUT_PROFILE) {
            ProfileScreen(navController)
        }
        composable(ROUT_TICKETS) {
            TicketsScreen(navController)
        }
        composable(ROUT_SETTINGS) {
            SettingScreen(navController)
        }








        //AUTHENTICATION

        // Initialize Room Database and Repository for Authentication
        val appDatabase = UserDatabase.getDatabase(context)
        val authRepository = UserRepository(appDatabase.userDao())
        val authViewModel: AuthViewModel = AuthViewModel(authRepository)
        composable(ROUT_REGISTER) {
            RegisterScreen(authViewModel, navController) {
                navController.navigate(ROUT_LOGIN) {
                    popUpTo(ROUT_REGISTER) { inclusive = true }
                }
            }


        composable(ROUT_LOGIN) {
            LoginScreen(authViewModel, navController) {
                navController.navigate(ROUT_HOME) {
                    popUpTo(ROUT_LOGIN) { inclusive = true }
                }
            }
        }

        //End









    }
    }
}

