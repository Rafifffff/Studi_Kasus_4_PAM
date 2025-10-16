package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.filkom.mycv2.data.UserRepository
import com.filkom.mycv2.screen.*
import com.filkom.mycv2.ui.theme.MyCV2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        UserRepository.init(applicationContext)

        enableEdgeToEdge()
        setContent {
            MyCV2Theme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = "daftar") {

                        composable("daftar") {
                            Daftar(
                                onSimpan = { nim, nama, email, alamat ->
                                    navController.navigate("detail/$nim/$nama/$email/$alamat")
                                }
                            )
                        }

                        composable(
                            "detail/{nim}/{nama}/{email}/{alamat}",
                            arguments = listOf(
                                navArgument("nim") { type = NavType.StringType },
                                navArgument("nama") { type = NavType.StringType },
                                navArgument("email") { type = NavType.StringType },
                                navArgument("alamat") { type = NavType.StringType }
                            )
                        ) { backStackEntry ->
                            val nim = backStackEntry.arguments?.getString("nim") ?: ""
                            val nama = backStackEntry.arguments?.getString("nama") ?: ""
                            val email = backStackEntry.arguments?.getString("email") ?: ""
                            val alamat = backStackEntry.arguments?.getString("alamat") ?: ""

                            DetailScreen(
                                nim = nim,
                                nama = nama,
                                email = email,
                                alamat = alamat,
                                onDaftar = { navController.navigate("login") }
                            )
                        }

                        composable("login") {
                            Login(
                                onLoginSuccess = { user ->
                                    navController.navigate(
                                        "detail/${user["nim"]}/${user["nama"]}/${user["email"]}/${user["alamat"]}"
                                    )
                                },
                                onDaftar = { navController.navigate("daftar") }
                            )
                        }
                    }
                }
            }
        }
    }
}
